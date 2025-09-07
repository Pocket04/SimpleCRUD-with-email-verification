package app.simplecrud.web.mappers;

import app.simplecrud.entities.User;
import app.simplecrud.web.dtos.responseDtos.CreateUserResponse;
import app.simplecrud.web.dtos.responseDtos.UpdateUserResponse;
import org.springframework.stereotype.Component;

@Component
public class DtoMapper {

    public CreateUserResponse mapUserToCreateUserResponse(User user){
        CreateUserResponse dto = new CreateUserResponse();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        return dto;
    }

    public UpdateUserResponse mapUserToUpdateUserResponse(User user){
        UpdateUserResponse dto = new UpdateUserResponse();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        return dto;
    }
}
