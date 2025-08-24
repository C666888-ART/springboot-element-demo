package com.example.springbootelementdemo.web;

import com.example.springbootelementdemo.entity.User;
import com.example.springbootelementdemo.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin
public class UserController {

    private final UserRepo repo;

    /* 分页 + 模糊查询 */
    @GetMapping
    public Map<String, Object> list(@RequestParam(defaultValue = "") String username,
                                    @RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "10") int size) {
        Page<User> p = repo.findByUsernameContaining(username, PageRequest.of(page, size));
        return Map.of(
                "content",       p.getContent(),      // 当前页数据
                "totalElements", p.getTotalElements() // 总条数
        );
    }

    /* 新增 / 修改 */
    @PostMapping
    public User save(@RequestBody User user) {
        return repo.save(user);
    }

    /* 单条删除
    *  @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
    *
    * */

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return Map.of("success", true, "message", "删除成功");
    }

    /* 批量删除
    *   @DeleteMapping("/batch/{ids}")
    public void batch(@PathVariable String ids) {
        for (String id : ids.split(",")) repo.deleteById(Long.valueOf(id));
    }
    * */

    @DeleteMapping("/batch/{ids}")
    public Map<String, Object> batch(@PathVariable String ids) {
        for (String id : ids.split(",")) repo.deleteById(Long.valueOf(id));
        return Map.of("success", true, "message", "批量删除成功");
    }

    /* 导出占位 */
    @GetMapping("/export")
    public String export() {
        return "downloaded";
    }
}



