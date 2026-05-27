package nttdata.userservice.controller;

import lombok.RequiredArgsConstructor;
import nttdata.userservice.dto.UserDto;
import nttdata.userservice.service.UserServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
    private final UserServiceImpl userService;

    @PostMapping("/register")
    public ResponseEntity<String> createUser(@RequestBody UserDto userDto){
        String username = userService.save(userDto);
        String responseMessage = String.format("User %s created successfully!", username);
        return ResponseEntity.ok(responseMessage);
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserDto>> getAllUsers(){
        return ResponseEntity.ok(userService.getAll());
    }

     @GetMapping("/user/{username}")
    public ResponseEntity<UserDto> getUserByUsername(@PathVariable String username) {
         return ResponseEntity.ok(userService.findByUsername(username));
     }

        @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        System.out.println("Received request for user with ID: " + id);
            return ResponseEntity.ok(userService.findById(id));
        }

        @GetMapping("/exists/{id}")
        public ResponseEntity<Boolean> checkUserExists(@PathVariable Long id) {
            try {
                userService.findById(id);
                return ResponseEntity.ok(true);
            } catch (RuntimeException e) {
                return ResponseEntity.ok(false);
            }
        }
}
