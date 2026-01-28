package com.br.juliovalladares.voiceclone.repository;

import com.br.juliovalladares.voiceclone.entities.voice.Voice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface VoiceRepository extends JpaRepository<Voice, UUID> { }
