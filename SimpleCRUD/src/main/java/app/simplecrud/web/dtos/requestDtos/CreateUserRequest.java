package app.simplecrud.web.dtos.requestDtos;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateUserRequest {

    @Email(message = "Must be a valid email address.")
    @NotBlank
    private String email;


    @NotBlank
    @Size(min=6, max=64, message="Sorry, password must be between 6 and 64 characters.")
    private String password;
}
