package com.example.FirstSpringApp.exceptions;

public class EventNotFoundException extends RuntimeException {

    public EventNotFoundException(){super("Evento não encontrado");}
}
