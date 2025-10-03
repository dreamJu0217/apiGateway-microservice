package com.dream.julian.order_service.exception;

public class InvalidOrderRequestException extends RuntimeException{
    public InvalidOrderRequestException(String message){
        super(message);
    }
}
