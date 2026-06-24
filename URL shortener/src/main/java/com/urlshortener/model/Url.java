package com.urlshortener.model;

import lombok.Data;

@Data
public class Url {
    private String originalUrl;
    private String shortCode;
    private long clickCount;
}
