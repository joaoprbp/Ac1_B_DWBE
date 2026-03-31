package com.example.demo.repository;

import com.example.demo.models.Diretor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DiretorRepository extends JpaRepository<Diretor, Long> {

    List<Diretor> findByNomeStartingWith(String nome);

    @Query("select d from Diretor d left join fetch d.filmes where d.id = ?1")
    Diretor findDiretorFetchFilmes(Long id);
}