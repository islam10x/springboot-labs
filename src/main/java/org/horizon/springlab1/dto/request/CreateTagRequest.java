package org.horizon.springlab1.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateTagRequest {

    @NotBlank(message = "Name cannot be blank")
    private String name;
}
