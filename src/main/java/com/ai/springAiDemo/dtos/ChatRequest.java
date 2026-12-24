package com.ai.springAiDemo.dtos;

import com.ai.springAiDemo.enums.AiRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChatRequest(
      @NotBlank String message,
       @NotNull AiRole aiRole
) {
}
