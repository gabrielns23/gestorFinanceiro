package com.example.gestao_financeira.mappers;

import org.springframework.stereotype.Component;

import com.example.gestao_financeira.dtos.user.UserRequestDTO;
import com.example.gestao_financeira.dtos.user.UserResponseDTO;
import com.example.gestao_financeira.models.user.User;

@Component
public class UserMapper {
    
    
    public User convertToEntity(UserRequestDTO userDTO){
        User user = new User();
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setPassword(userDTO.getPassword());
        return user;
    }

    public UserResponseDTO convertToResponseDTO(User user){
        return new UserResponseDTO(
            user.getId(),
            user.getName(),
            user.getEmail()
        );
    }

}
