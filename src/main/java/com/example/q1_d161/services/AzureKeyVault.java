package com.example.q1_d161.services;

import org.springframework.stereotype.Service;

import java.util.TreeMap;

@Service
public class AzureKeyVault implements IKeyVault {

    TreeMap<String, String> confidential  = new TreeMap<>();


    @Override
    public void saveSecret(String secretName, String secretValue) {
        confidential.put(secretName, secretValue);
    }

    @Override
    public String retrieveSecret(String secretName) {
        return confidential.get(secretName);
    }

}
