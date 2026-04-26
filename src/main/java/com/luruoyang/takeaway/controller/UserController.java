package com.luruoyang.takeaway.controller;

import com.luruoyang.takeaway.domain.dto.UserListDto;
import com.luruoyang.takeaway.domain.entity.User;
import com.luruoyang.takeaway.service.UserService;
import com.luruoyang.takeaway.utils.R;
import jakarta.annotation.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    @GetMapping("/{id}")
    public R<User> findById(@PathVariable("id") Long id) {
        User user = userService.findById(id);
        return R.ok(user);
    }

    @GetMapping("/{ids}")
    public R<List<User>> findListByIds(@PathVariable("ids") Collection<Long> ids) {
        List<User> userList = userService.findListByIds(ids);
        return R.ok(userList);
    }

    @DeleteMapping("/{id}")
    public R<Boolean> removeById(@PathVariable("id") Long id) {
        return R.ok(userService.removeById(id));
    }

    @DeleteMapping("/{ids}")
    public R<Boolean> removeByIds(@PathVariable("ids") Collection<Long> ids) {
        return R.ok(userService.removeListByIds(ids));
    }

    @PostMapping
    public R<Boolean> save(@RequestBody User user) {
        return R.ok(userService.save(user));
    }

    @PostMapping
    public R<Boolean> saveBatch(@RequestBody UserListDto dto) {
        return R.ok(userService.saveBatch(dto));
    }

    @PutMapping
    public R<Boolean> update(@RequestBody User user) {
        return R.ok(userService.update(user));
    }

    @PutMapping
    public R<Boolean> updateBatch(@RequestBody UserListDto dto) {
        return R.ok(userService.updateBatch(dto));
    }
}
