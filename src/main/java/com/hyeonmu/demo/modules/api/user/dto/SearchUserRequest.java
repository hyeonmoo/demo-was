package com.hyeonmu.demo.modules.api.user.dto;

import com.hyeonmu.demo.support.dto.PageRequest;

public record SearchUserRequest(
  String keyword,
  PageRequest pageRequest
) {
}
