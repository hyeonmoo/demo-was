package com.hyeonmu.demo.support.dto;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Sort;

public record SortOption(
  @NotBlank String target,
  Sort.Direction direction
) {
}
