package az.huseyn.userservicedemo.service;

import az.huseyn.userservicedemo.dto.UserRequestDto;
import az.huseyn.userservicedemo.dto.UserResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {

    UserResponseDto createUser(UserRequestDto userRequestDto);
    UserResponseDto updateUser(String id,UserRequestDto userRequestDto);
    void deleteUser(String id);
    UserResponseDto getUser(String id);
    Page<UserResponseDto> getUsers(Pageable pageable);

}
