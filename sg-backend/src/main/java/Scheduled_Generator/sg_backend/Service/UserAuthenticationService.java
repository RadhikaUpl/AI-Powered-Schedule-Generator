package Scheduled_Generator.sg_backend.Service;

import Scheduled_Generator.sg_backend.DTO.UserAuthenticationDto;
import Scheduled_Generator.sg_backend.Entity.UserDetails;
import Scheduled_Generator.sg_backend.Repo.UserDetailsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.Optional;

@Service
public class UserAuthenticationService
{

    @Autowired
    UserDetailsRepo userDetailsRepo;

    //SignUp Method
    public ResponseEntity<?> registerUser(UserAuthenticationDto userAuthenticationDto)
    {
        String userName= userAuthenticationDto.getUserName();
        String password=userAuthenticationDto.getPassword();

        Optional<UserDetails> byUserName = userDetailsRepo.findByUserName(userName);
        if(byUserName.isPresent()) return ResponseEntity.status(HttpStatus.CONFLICT).body("UserName already taken..");

        if(userName.length()<10) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Username must be at least 10 Characters long");
        if(password.length()<8) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Password must be at least 8 Characters long");


        UserDetails userDetails=new UserDetails();
        userDetails.setUserName(userName);
        userDetails.setPassword(password);

        this.userDetailsRepo.save(userDetails);

        return ResponseEntity.ok("User Successfully Registered");

    }

    //Login Method
    public ResponseEntity<?> loginUser(UserAuthenticationDto userAuthenticationDto)
    {
        String userName=userAuthenticationDto.getUserName();
        String password=userAuthenticationDto.getPassword();

        Optional<UserDetails> byUserName = userDetailsRepo.findByUserName(userName);
        if(byUserName.isEmpty()) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("isLogin",false));
        else
        {
            UserDetails userDetails = byUserName.get();
            String dbUserName=userDetails.getUserName();
            String dbPassword = userDetails.getPassword();
            int userId=userDetails.getId();

            if(!dbPassword.equals(password) || !dbUserName.equals(userName)) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("isLogin",false));
            else return ResponseEntity.ok(Map.of("isLogin",true,"username",userName,"userId",userId));
        }
    }
}
