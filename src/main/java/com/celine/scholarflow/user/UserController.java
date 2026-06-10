package com.celine.scholarflow.user;

import com.celine.scholarflow.user.dto.CreateUserRequest;
import com.celine.scholarflow.user.dto.UserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public UserResponse create(
            @RequestBody @Valid CreateUserRequest request
    ) {
        return userService.create(request);
    }

    @GetMapping("/me")
    public String me(Authentication authentication) {

        return "Usuário logado: " + authentication.getName();
    }
}