package az.huseyn.userservicedemo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDto {


    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String address;
    private String password;
}
