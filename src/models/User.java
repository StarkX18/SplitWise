package models;

import java.util.UUID;

public record User(String name, String email, UUID id ){}