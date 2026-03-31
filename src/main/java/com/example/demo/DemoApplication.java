package com.example.demo;

import com.example.demo.models.Diretor;
import com.example.demo.models.Filme;
import com.example.demo.repository.DiretorRepository;
import com.example.demo.repository.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner init(
			@Autowired FilmeRepository filmeRepository,
			@Autowired DiretorRepository diretorRepository) {
		return args -> {

			System.out.println("INSERINDO DIRETORES");
			Diretor d1 = new Diretor(null, "João Paulo");
			Diretor d2 = new Diretor(null, "Paulo João");

			d1 = diretorRepository.save(d1);
			d2 = diretorRepository.save(d2);

			System.out.println("INSERINDO FILMES");
			Filme f1 = new Filme(null, "Filme1", 160, d1);
			Filme f2 = new Filme(null, "Filme2", 60, d1);
			Filme f3 = new Filme(null, "AFilme3", 200, d2);

			filmeRepository.save(f1);
			filmeRepository.save(f2);
			filmeRepository.save(f3);

			System.out.println("\n FILMES COM DURAÇÃO MAIOR QUE 160");
			List<Filme> lista1 = filmeRepository.findByDuracaoGreaterThan(160);
			lista1.forEach(System.out::println);

			System.out.println("\n FILMES COM DURAÇÃO MENOR OU IGUAL A 60");
			List<Filme> lista2 = filmeRepository.findByDuracaoLessThanEqual(60);
			lista2.forEach(System.out::println);

			System.out.println("\n FILMES COM TÍTULO COMEÇANDO COM 'F'");
			List<Filme> lista3 = filmeRepository.findByTituloStartingWith("F");
			lista3.forEach(System.out::println);

			System.out.println("\n DIRETORES COM NOME COMEÇANDO COM 'A'");
			List<Diretor> lista4 = diretorRepository.findByNomeStartingWith("A");
			lista4.forEach(System.out::println);

			System.out.println("\n DIRETOR BUSCADO COM FILMES");
			Diretor diretorCompleto = diretorRepository.findDiretorFetchFilmes(d1.getId());
			System.out.println(diretorCompleto.getNome());
			diretorCompleto.getFilmes().forEach(System.out::println);
		};
	}
}