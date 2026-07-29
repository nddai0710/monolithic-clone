package vn.daijava.controller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryCreationRequest {
    @NotBlank(message = "Category name must not be blank")
    private String name;

    private String description;
}
