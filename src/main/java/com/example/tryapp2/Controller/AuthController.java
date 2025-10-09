package com.example.tryapp2.Controller;

import com.example.tryapp2.Security.SupabaseAuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController
@Slf4j
@RequestMapping("/auth")
public class AuthController {
    private final SupabaseAuthService authService;
    public AuthController(SupabaseAuthService authService) {
        this.authService = authService;
    }


    @PostMapping("/signup")
    public ResponseEntity<String> signUp(@RequestBody Map<String, String> body) {


        log.info("✅ Received signup request for: {}", body.get("email"));
        return authService.signUp(body.get("email"), body.get("password"),"user");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> body) {
        return authService.signIn(body.get("email"), body.get("password"));
    }
    @GetMapping("/ping")
    public String ping (){
        log.info("Pinged");
        return "pong";
    }
    @PutMapping ("/update-email")
    public ResponseEntity<String>  updateEmail(@RequestParam String email, @RequestParam String newEmail){
        return authService.updateUserEmail (email,newEmail);
    }
    @DeleteMapping("/delete-account/{id}")
    public ResponseEntity<String> deleteAccount(

            @PathVariable("id") String UserId){
                   return   authService.deleteUser(UserId);}
//    public ResponseEntity<String> logout(@RequestBody Map<String, String> body) {}
}
