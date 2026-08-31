package com.example.board_service.client;

import com.example.board_service.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="user-service")
public interface UserClient { // 구현체 bean으로 갖고 있다가 자동 생성
    @GetMapping("/api/users/{id}")
    UserDto getUser(@PathVariable("id") Long id);
}
