package com.hyeonmu.demo.support.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record PageRequest (
  @NotNull Integer page,
  @NotNull Integer size,
  List<@Valid SortOption> sort
) {
}
