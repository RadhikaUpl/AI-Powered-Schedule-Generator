package Scheduled_Generator.sg_backend.Controller;

import Scheduled_Generator.sg_backend.DTO.UserAuthenticationDto;
import Scheduled_Generator.sg_backend.Service.UserAuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/auth")
public class UserAuthenticationController
{
    @Autowired
    UserAuthenticationService userAuthenticationService;


    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@RequestBody UserAuthenticationDto userAuthenticationDto)
    {
        return this.userAuthenticationService.registerUser(userAuthenticationDto);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody UserAuthenticationDto userAuthenticationDto)
    {
        return this.userAuthenticationService.loginUser(userAuthenticationDto);
    }
}
