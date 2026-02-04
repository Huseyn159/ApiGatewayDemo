package az.huseyn.userservicedemo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequestDto {

    @NotBlank(message = "Enter firstname")
    @Size(min = 2,max = 20,message = "Too short,minimum 2 character required")
    @Size(max = 30,message = "Too long,maximum 30 characters allowed")
    private String firstName;

    @NotBlank(message = "Enter lastname")
    @Size(min = 2,max = 20,message = "Too short,minimum 2 character required")
    @Size(max = 30,message = "Too long,maximum 30 characters allowed")
    private String lastName;

    @Email(message = "Please enter valid email adress")
    private String email;

    @NotBlank(message = "Please enter address")
    @Size(max = 150,message = "Too long,maximum 150 characters allowed")
    private String address;

    @NotBlank(message = "Enter password")
    private String password;

}
