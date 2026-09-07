package com.developer.nytimes.api.news.repository;

import com.developer.nytimes.api.news.entity.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//Creamos el repositorio que nos va a realizar la tarea CRUD
@Repository
public interface NewsRepository extends JpaRepository<Articulo, Long> {
    //Nuestra entidad a mapear es Artículo, tipo LONG ID
    List<Articulo> findByTituloContainsIgnoreCase(String tema);
}