package com.gaston.springboot.jpa.springboot_jpa_relationship.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.gaston.springboot.jpa.springboot_jpa_relationship.entities.Student;

public interface StudentRepository extends CrudRepository<Student,Long>{
    
    //se usa esta query para que traiga las relaciones de student que seria courses en este caso
    //si solo se usara el findById no traeria las relaciones ya que es de lazy loading
    //por eso se usa el fetch para que traiga las relaciones
    @Query("select s from Student s left join fetch s.courses where s.id = ?1")
    Optional<Student> findOneWithCourses(Long id);

}
