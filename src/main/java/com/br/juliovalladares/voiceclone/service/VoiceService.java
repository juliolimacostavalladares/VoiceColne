package com.br.juliovalladares.voiceclone.service;

import com.br.juliovalladares.voiceclone.entities.voice.Language;
import com.br.juliovalladares.voiceclone.entities.voice.Tone;
import com.br.juliovalladares.voiceclone.entities.voice.Voice;
import com.br.juliovalladares.voiceclone.repository.VoiceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class VoiceService {
    private final VoiceRepository repository;

    public VoiceService(VoiceRepository repository) {
        this.repository = repository;
    }
    @Transactional
    public void create(String name, Tone tone, Language language) {
        Voice voice = new Voice(name, tone, language);
        repository.save(voice);
    }

    @Transactional
    public Voice get(UUID voiceId) {
        return repository.findById(voiceId).orElseThrow(() -> new RuntimeException("Voice not found for: " + voiceId));
    }

    @Transactional
    public List<Voice> list() {
        return repository.findAll();
    }
}
