package com.br.juliovalladares.voiceclone.entities.voice;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "voices")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Voice {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank
    @Column(nullable = false, length = 120)
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Tone tone;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Language language;

    public Voice(String name, Tone tone, Language language) {
        this.name = name;
        this.tone = tone;
        this.language = language;
    }

    public void changeTone(Tone tone) {
        this.tone = tone;
    }

    public void changeLanguages(Language language) {
        this.language = language;
    }
}
