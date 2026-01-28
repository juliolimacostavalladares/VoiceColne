package com.br.juliovalladares.voiceclone.entities.voice;

public enum Language {
    PT_BR("pt-BR"),
    EN_US("en-US");

    private final String code;
    Language(String code) { this.code = code; }
    public String code() { return code; }
}
