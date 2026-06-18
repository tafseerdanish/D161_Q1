package com.example.q1_d161.services;

public interface IKeyVault {
    void saveSecret(String secretName, String secretValue);

    String retrieveSecret(String secretName);

}
