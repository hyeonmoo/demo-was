package com.hyeonmu.demo.modules.api.user;

import com.hyeonmu.demo.modules.api.user.dto.SearchUserRequest;
import com.hyeonmu.demo.modules.api.user.dto.UserDetailResponse;
import com.hyeonmu.demo.modules.api.user.dto.UserListResponse;
import com.hyeonmu.demo.modules.domain.user.User;
import com.hyeonmu.demo.modules.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserApi {
  
  private final UserService userService;
  
  @GetMapping("/{uid}")
  public ResponseEntity<UserDetailResponse> getUser(@PathVariable String uid) {
    User user = userService.findByUid(uid);
    UserDetailResponse responseDto = new UserDetailResponse(user);
    return ResponseEntity.ok(responseDto);
  }
  
  @GetMapping
  public ResponseEntity<List<UserListResponse>> getUsers(@ModelAttribute SearchUserRequest searchUserRequest) {
    return null;
  }
  
}
