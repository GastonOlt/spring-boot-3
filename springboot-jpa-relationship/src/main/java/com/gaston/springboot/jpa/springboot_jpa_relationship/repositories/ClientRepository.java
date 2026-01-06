package com.gaston.springboot.jpa.springboot_jpa_relationship.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.gaston.springboot.jpa.springboot_jpa_relationship.entities.Client;

public interface ClientRepository extends CrudRepository<Client, Long> {
    //esto seria para evitar la carga lazy y que devuela el cliente con las relaciones osea las direcciones
    @Query("select c from Client c left join fetch c.addresses where c.id = ?1")//no funciono error de lazy loading. video 165
    Optional<Client> findOneWithAddresses(Long id);

    @Query("select c from Client c left join fetch c.invoices where c.id =?1") 
    Optional<Client> findOneWithInvoices(Long id); 

    @Query("select c from Client c left join fetch c.invoices left join fetch c.addresses left join fetch c.clientDetails where c.id =?1") 
    Optional<Client> findOne(Long id); 
} 
 