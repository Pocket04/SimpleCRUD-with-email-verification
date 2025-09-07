package app.simplecrud.web;

import app.simplecrud.entities.User;
import app.simplecrud.services.UserService;
import app.simplecrud.web.dtos.requestDtos.CreateUserRequest;
import app.simplecrud.web.dtos.requestDtos.UpdateUserRequest;
import app.simplecrud.web.dtos.responseDtos.CreateUserResponse;
import app.simplecrud.web.dtos.responseDtos.UpdateUserResponse;
import app.simplecrud.web.mappers.DtoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UsersRestController {

    private final UserService userService;
    private final DtoMapper dtoMapper;


    @Autowired
    public UsersRestController(UserService userService, DtoMapper dtoMapper) {
        this.userService = userService;
        this.dtoMapper = dtoMapper;
    }

    @PostMapping
    public ResponseEntity<CreateUserResponse> createUser(@RequestBody CreateUserRequest dto){
        User user = userService.createUser(dto);
        return ResponseEntity.ok(dtoMapper.mapUserToCreateUserResponse(user));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UpdateUserResponse> updateUser(@PathVariable UUID id, @RequestBody UpdateUserRequest dto){
        User user = userService.updateUser(id, dto);
        return ResponseEntity.ok(dtoMapper.mapUserToUpdateUserResponse(user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateUserResponse> getUser(@PathVariable UUID id){
        User user = userService.getUserWithId(id);
        return ResponseEntity.ok(dtoMapper.mapUserToCreateUserResponse(user));
    }

    @GetMapping("/{id}/verify")
    public ResponseEntity<String> verify(@PathVariable UUID id){
        userService.verify(id);
        return ResponseEntity.ok("Good Job :)");
    }
}
