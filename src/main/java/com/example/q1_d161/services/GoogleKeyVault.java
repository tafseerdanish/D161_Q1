package com.example.q1_d161.services;

import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
public class GoogleKeyVault implements IKeyVault {

    HashMap<String,String> secrets = new HashMap<>();

    @Override
    public void saveSecret(String secretName, String secretValue) {
        secrets.put(secretName,secretValue);
    }

    @Override
    public String retrieveSecret(String secretName) {
        return secrets.get(secretName);
    }
}
