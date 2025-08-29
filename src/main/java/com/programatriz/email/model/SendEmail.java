package com.programatriz.email.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SendEmail(@NotNull @NotBlank String to,@NotNull @NotBlank String typeEmail) {
}
