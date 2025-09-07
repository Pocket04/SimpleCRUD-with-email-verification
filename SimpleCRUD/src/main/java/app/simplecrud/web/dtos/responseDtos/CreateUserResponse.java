package app.simplecrud.web.dtos.responseDtos;

import lombok.Data;

import java.util.UUID;

@Data
public class CreateUserResponse {

    private UUID id;

    private String email;


}
