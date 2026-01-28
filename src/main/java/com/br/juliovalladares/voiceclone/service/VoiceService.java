package com.br.juliovalladares.voiceclone.service;

import com.br.juliovalladares.voiceclone.entities.voice.Language;
import com.br.juliovalladares.voiceclone.entities.voice.Tone;
import com.br.juliovalladares.voiceclone.entities.voice.Voice;
import com.br.juliovalladares.voiceclone.repository.VoiceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class VoiceService {
    private final VoiceRepository repository;

    public VoiceService(VoiceRepository repository) {
        this.repository = repository;
    }
    @Transactional
    public Voice create(String name, Tone tone, Language language) {
        Voice voice = new Voice(name, tone, language);
        return repository.save(voice);
    }

    @Transactional
    public Optional<Voice> get(UUID voiceId) {
        return repository.findById(voiceId);
    }

    @Transactional
    public List<Voice> list(List<Voice> voices) {
        return repository.findAll();
    }

}
