package com.br.juliovalladares.voiceclone.controller;

import com.br.juliovalladares.voiceclone.controller.dtos.VoiceRequestDTO;
import com.br.juliovalladares.voiceclone.entities.voice.Voice;
import com.br.juliovalladares.voiceclone.service.VoiceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.parser.Entity;
import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/voice")
public class VoiceController {
    private final VoiceService service;

    public VoiceController(VoiceService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<Voice> create(@RequestBody @Valid VoiceRequestDTO request)  {
        service.create(request.nome(), request.tone(), request.language());
        return ResponseEntity.created(URI.create("/voices/")).build();
    }

    @GetMapping("/{id}")
    public Voice get(@PathVariable UUID id)  {
        return service.get(id);
    }

    @GetMapping("/list")
    public List<Voice> list()  {
        return service.list();
    }

}

