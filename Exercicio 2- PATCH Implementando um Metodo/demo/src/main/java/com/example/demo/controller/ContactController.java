package com.example.demo.controller;

import com.example.demo.model.Contact;
import com.example.demo.repository.ContactRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    private final ContactRepository contactRepository;

    public ContactController(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @GetMapping("/search")
    public List<Contact> buscarPorNome(@RequestParam("name") String nome) {
        return contactRepository.findByNomeContainingIgnoreCase(nome);
    }

    @PostMapping
    public Contact criar(@RequestBody Contact contact) {
        return contactRepository.save(contact);
    }

    @PatchMapping("/{id}")
    public Contact atualizarParcialmente(@PathVariable Long id, @RequestBody Contact contatoAtualizado) {

        Contact contatoExistente = contactRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Contato não encontrado"));

        if (contatoAtualizado.getNome() != null) {
            contatoExistente.setNome(contatoAtualizado.getNome());
        }

        if (contatoAtualizado.getTelefone() != null) {
            contatoExistente.setTelefone(contatoAtualizado.getTelefone());
        }

        if (contatoAtualizado.getEmail() != null) {
            contatoExistente.setEmail(contatoAtualizado.getEmail());
        }

        return contactRepository.save(contatoExistente);
    }
}