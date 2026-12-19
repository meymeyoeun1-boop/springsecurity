package com.mentor.springsecurity1.orders.dto.request;


import com.mentor.springsecurity1.user.entity.Role;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MetadataRequest {
    private Long userId;
    private String email;
    private Role role;
    public MetadataRequest(Long userId, String email, Role role) {
        this.userId = userId;
        this.email = email;
        this.role = role;
    }

}
