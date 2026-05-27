package nttdata.userservice.dto;

import nttdata.userservice.model.Role;

public record UserDto(Long userId,
                      String username,
                      String password,
                      String role) {
}
