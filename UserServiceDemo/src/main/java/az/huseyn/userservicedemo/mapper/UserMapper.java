package az.huseyn.userservicedemo.mapper;

import az.huseyn.userservicedemo.dto.UserRequestDto;
import az.huseyn.userservicedemo.dto.UserResponseDto;
import az.huseyn.userservicedemo.model.UserModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {


    UserResponseDto toDto(UserModel userModel);
    UserModel toModel(UserRequestDto userRequestDto);

    void updateFromDto(UserRequestDto dto, @MappingTarget UserModel model);
}
