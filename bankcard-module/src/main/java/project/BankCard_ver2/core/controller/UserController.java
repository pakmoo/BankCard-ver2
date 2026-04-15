package project.BankCard_ver2.core.controller;

import org.springframework.web.bind.annotation.*;
import project.BankCard_ver2.core.dto.UserDTO;
import project.BankCard_ver2.core.dto.UserRequest;
import project.BankCard_ver2.core.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserDTO saveUser(@RequestBody UserRequest userRequest){
        return userService.dtoToUser(userRequest);
    }

    @GetMapping("/{id}")
    public UserDTO findById(@RequestParam Long user_id){
        return userService.userToDTO(user_id);
    }

    @DeleteMapping
    public void deleteUser(@RequestParam Long user_id){
        userService.deleteUser(user_id);
    }

    @GetMapping
    public List<UserDTO> findAll(){
        return userService.findAll();
    }

}
