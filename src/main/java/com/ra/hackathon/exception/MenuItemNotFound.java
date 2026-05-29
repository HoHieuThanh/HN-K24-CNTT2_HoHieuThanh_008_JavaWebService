package com.ra.hackathon.exception;

public class MenuItemNotFound extends RuntimeException{
    public MenuItemNotFound(String message){
        super(message);
    }
}
