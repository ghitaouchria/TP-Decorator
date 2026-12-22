package com.example.decorator;

import java.util.Base64;
import java.nio.charset.StandardCharsets;

public class Base64Chiffreur implements Chiffreur {

    @Override
    public String chiffrer(String message) {

        return Base64.getEncoder()
                .encodeToString(
                        message.getBytes(StandardCharsets.UTF_8)
                );
    }
}
