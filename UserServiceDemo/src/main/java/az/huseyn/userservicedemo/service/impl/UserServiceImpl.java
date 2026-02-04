package az.huseyn.userservicedemo.service.impl;

import az.huseyn.userservicedemo.dto.UserRequestDto;
import az.huseyn.userservicedemo.dto.UserResponseDto;
import az.huseyn.userservicedemo.exception.UserNotFoundException;
import az.huseyn.userservicedemo.mapper.UserMapper;
import az.huseyn.userservicedemo.model.UserModel;
import az.huseyn.userservicedemo.repository.UserRepository;
import az.huseyn.userservicedemo.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service

public class UserServiceImpl implements UserService {
   private final UserRepository userRepository;
   private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }


    @Override
    public UserResponseDto createUser(UserRequestDto userRequestDto) {
        UserModel userModel = userMapper.toModel(userRequestDto);
        userRepository.save(userModel);
        return userMapper.toDto(userModel);

    }

    @Override
    public UserResponseDto getUser(String id) {
        UserModel user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        return userMapper.toDto(user);
    }


    @Override
    public Page<UserResponseDto> getUsers(Pageable pageable) {
        Page<UserModel> users = userRepository.findAll(pageable);
        Page<UserResponseDto> dtos = users.map(userMapper::toDto);
        return dtos;

    }

    @Override
    public UserResponseDto updateUser(String id, UserRequestDto userRequestDto) {
        UserModel user = userRepository.findById(id)
                .orElseThrow(()-> new UserNotFoundException("User not found"));

        userMapper.updateFromDto(userRequestDto, user);
        userRepository.save(user);
        return userMapper.toDto(user);

    }

    @Override
    public void deleteUser(String id) {
        userRepository.deleteById(id);

    }


}
