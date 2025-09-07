package app.simplecrud.web.dtos.requestDtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.UUID;

@Data
public class UpdateUserRequest {

    @Email
    private String email;

    private String userName;

}
