package com.example.tryapp2.Security;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final SupabaseAdminClient supabaseAdminClient;
//    private  final EmailService emailService;

}
