package com.example.q1_d161.controllers;

import com.example.q1_d161.dtos.SecretDto;
import com.example.q1_d161.services.IKeyVault;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/eval/api/google/secrets")
public class GoogleController {

    @Autowired
    @Qualifier("googleKeyVault")
     private IKeyVault  keyVault;


     @PostMapping
    public void  storeSecret(@RequestBody SecretDto secretDto) {
         keyVault.saveSecret(secretDto.getName(),  secretDto.getValue());
     }

     @GetMapping("/{name}")
    public String getSecret(@PathVariable("name") SecretDto secretDto) {
         return secretDto.getName();
     }
}
