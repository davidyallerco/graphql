package net.yallerco.graphql.persistence.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import net.yallerco.graphql.persistence.entity.Pais;


public interface PaisRepository extends JpaRepository<Pais, Long>{

}
