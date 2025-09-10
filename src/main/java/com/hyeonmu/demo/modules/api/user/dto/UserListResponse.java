package com.hyeonmu.demo.modules.api.user.dto;

import java.time.Instant;

public record UserListResponse(
  String uid,
  String email,
  String nickname,
  Instant createdAt
) {
}
