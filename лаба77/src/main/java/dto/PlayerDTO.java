package dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PlayerDTO {
    private Integer id;

    @NotBlank(message = "Username is required")
    private String username;

    private String email;
}