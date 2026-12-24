package ecom_application.dto;

import ecom_application.model.UserRole;
import lombok.Data;

@Data
public class UserRequest {
    private String FirstName;
    private String LastName;
    private String email;
    private String phoneNumber;
    private AddressDTO address;
}
