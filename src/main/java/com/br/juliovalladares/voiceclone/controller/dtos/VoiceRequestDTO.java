package com.br.juliovalladares.voiceclone.controller.dtos;

import com.br.juliovalladares.voiceclone.entities.voice.Language;
import com.br.juliovalladares.voiceclone.entities.voice.Tone;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VoiceRequestDTO(
        @NotBlank
        String nome,

        @NotNull
        Tone tone,

        @NotNull
        Language language

) { }
