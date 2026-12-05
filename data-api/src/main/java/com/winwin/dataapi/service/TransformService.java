package com.winwin.dataapi.service;

import org.springframework.stereotype.Service;

@Service
public class TransformService {

    public String transform(String text) {
        if (text == null) {
            return "";
        }
        return text.toUpperCase() + " [PROCESSED]";
    }
}