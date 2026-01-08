package br.com.alura.screenmatch_frases.controller;

import br.com.alura.screenmatch_frases.dto.FilmeDTO;
import br.com.alura.screenmatch_frases.service.FilmeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    @Autowired
    private FilmeService filmeService;

    @GetMapping("/frases")
    public FilmeDTO obterFraseAleatoria(){
        return filmeService.obterFraseAleatoria();
    }
}
