package com.example.gestao_financeira.services.user;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.gestao_financeira.dtos.user.UserRequestDTO;
import com.example.gestao_financeira.dtos.user.UserResponseDTO;
import com.example.gestao_financeira.mappers.UserMapper;
import com.example.gestao_financeira.models.user.User;
import com.example.gestao_financeira.repositories.user.UserRepository;

@Service
@Transactional
public class UserService {
    
    private final UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserResponseDTO createUser(UserRequestDTO userRequestDTO){
        User user = userMapper.convertToEntity(userRequestDTO);
        User savedUser = userRepository.save(user);
        return userMapper.convertToResponseDTO(savedUser);    
    }

    public UserResponseDTO findUserById(Long id){
        User user = userRepository.findById(id).orElseThrow(
            () -> new IllegalArgumentException("Usuário não econtrado com o id:" + id)
        );

        return userMapper.convertToResponseDTO(user);
    }

    public UserResponseDTO updateUser(Long id, UserRequestDTO userRequestDTO){
        User existingUser = userRepository.findById(id)
        .orElseThrow(
            () -> new IllegalArgumentException("Usuário não encontrado com o id:" + id)
        );

        existingUser.setName(userRequestDTO.getName());
        existingUser.setEmail(userRequestDTO.getEmail());
        existingUser.setPassword(userRequestDTO.getPassword());

        User updatedUser = userRepository.save(existingUser);
        return userMapper.convertToResponseDTO(updatedUser);
    }

    public UserResponseDTO updateUserFields(Long id, UserRequestDTO userRequestDTO){
        User existingUser = userRepository.findById(id)
                            .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
        
        if(!userRequestDTO.getEmail().isEmpty()){
            existingUser.setEmail(userRequestDTO.getEmail());
        }
        if(!userRequestDTO.getName().isEmpty()){
            existingUser.setName(userRequestDTO.getName());
        }
        
        userRepository.save(existingUser);
        
        return userMapper.convertToResponseDTO(existingUser); 
    }

    public UserResponseDTO deleteUser(Long id){
        User existingUser = userRepository.findById(id).orElseThrow(
            () -> new IllegalArgumentException("Usuário não encontrado com o id" + id)
        );

        userRepository.delete(existingUser);
        return userMapper.convertToResponseDTO(existingUser);
    }

    @Transactional(readOnly = true)
    public List<UserResponseDTO> findAll(){
        return userRepository.findAll()
                .stream()
                .map(UserResponseDTO::new)
                .collect(Collectors.toList());
    }
    
    
}
