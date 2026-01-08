package br.com.alura.screenmatch_frases.service;

import br.com.alura.screenmatch_frases.dto.FilmeDTO;
import br.com.alura.screenmatch_frases.model.Filme;
import br.com.alura.screenmatch_frases.repository.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class FilmeService {
    @Autowired
    private FilmeRepository filmeRepository;

    public FilmeDTO obterFraseAleatoria(){
         Random random = new Random();
         Long aleatorio = random.nextLong(10);
         Filme filme = filmeRepository.findById((long) aleatorio).get();
        //Filme filme = filmeRepository.buscaFraseAleatoria();
        return new FilmeDTO(filme.getTitulo(), filme.getPersonagem(),
                filme.getFrase(), filme.getPoster());
    }
}
