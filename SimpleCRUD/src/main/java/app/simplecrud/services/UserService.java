package app.simplecrud.services;

import app.simplecrud.entities.User;
import app.simplecrud.repositories.UserRepository;
import app.simplecrud.web.dtos.requestDtos.CreateUserRequest;
import app.simplecrud.web.dtos.requestDtos.UpdateUserRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;


@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final MailSender mailSender;


    @Autowired
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, MailSender mailSender) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.mailSender = mailSender;
    }

    public User createUser(@Valid CreateUserRequest dto){
        User user = User.builder()
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .verified(false)
                .build();
        if (userRepository.getUserByEmail(dto.getEmail()).isPresent()){
            throw new RuntimeException("User with this email already exists.");
        }
        userRepository.save(user);
        sentVerificationEmail(user);
        return user;
    }

    public User getUserWithId(UUID id){
        Optional<User> user = userRepository.findById(id);

        if (user.isEmpty()){
            throw new RuntimeException("User could not be found.");
        }

        return user.get();
    }

    public User updateUser(UUID id, UpdateUserRequest dto){
        Optional<User> optUser = userRepository.findById(id);
        if (optUser.isEmpty()){
            throw new RuntimeException("User could not be found.");
        }
        User user = optUser.get();
        user.setEmail(dto.getEmail());
        user.setUserName(dto.getUserName());
        return userRepository.save(user);
    }

    public void sentVerificationEmail(User user){
        SimpleMailMessage message = new SimpleMailMessage();

        message.setSubject("Pocket Verification");
        message.setText("Hello, please verify your account with Pocket Teams :) " + "http://localhost:8080/users/" + user.getId() + "/verify");
        message.setTo(user.getEmail());

        try {
            mailSender.send(message);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
    public void verify(UUID id){
       User user =  getUserWithId(id);
        user.setVerified(true);
        userRepository.save(user);
    }


}
