
package com.akshita.paisalekha.dto.user;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {

    private Long userId;
    private String username;
    private String email;
    private String role;
    private LocalDateTime createdAt;
}
