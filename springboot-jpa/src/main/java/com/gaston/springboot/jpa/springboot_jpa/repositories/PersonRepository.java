package com.gaston.springboot.jpa.springboot_jpa.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.gaston.springboot.jpa.springboot_jpa.dto.PersonDto;
import com.gaston.springboot.jpa.springboot_jpa.entities.Person;

public interface PersonRepository extends CrudRepository<Person,Long> {
 
    //in es para buscar por una lista de ids , osea si quiero buscar por 1 id o varios ids
    //en este caso se busca por el id de la persona y se devuelve una lista de personas
    //not in es para buscar por una lista de ids pero que no esten en esa lista
    //en este caso se busca por el id de la persona y se devuelve una lista de personas que no esten en esa lista
    @Query("select p from Person p where p.id in ?1")
    List<Person> getPersonsByIds(List<Long> ids);

    @Query("select p.name , length(p.name) from Person p where length(p.name) =(select min(length(p.name)) from Person p)")
    List<Object[]> getShorterName();

    @Query("select p from Person p where p.id=(select max(p.id) from Person p)")
    public Optional<Person> getLastRegistration();

    @Query("select min(p.id) , max(p.id), sum(p.id), avg(length(p.name)) ,count(p.id) from Person p")
    Object getResumeAggregationFunction();

    @Query("select min(length(p.name)) From Person p")
    public Integer getMinLengthName();
    
    @Query("select max(length(p.name)) From Person p")
    public Integer getMaxLengthName();

    @Query("select p.name, length(p.name) From Person p")
    public List<Object[]> getPersonNameLength();

    @Query("select count(p) from Person p")
    Long totalPerson();

    @Query("select min(p.id) from Person p")
    Long minId();
    
    @Query("select max(p.id) from Person p")
    Long maxId();
    
    List<Person> findAllByOrderByNameAscLastnameDesc();

    //cuando se ordena por mas de 2 o mas parametros y se pone solo asc o desc al final aplica para todos los params
    //se puede especificar cada uno si se quiere 
    @Query("select p from Person p order by p.name , p.lastname desc")
    List<Person> getAllOrdered();

    List<Person> findByIdBetweenOrderByIdDesc(Long id1 ,Long id2);

    List<Person> findByNameBetweenOrderByNameDescLastnameAsc(String name1,String name2);
    
    // asc es por defecto en el order by osea de menor a mayor A a Z , 1 a N
    // desc seria lo contrario de mayor a menor Z a A , N a 1 
    @Query("select p from Person p where p.id between ?1 and ?2 order by p.name desc")
    List<Person> findAllBetweenId(Integer id1 , Integer id2);

    //la ultima letra no esta incluida , osea 1 - que la p 
    @Query("select p from Person p where p.name between ?1 and ?2  order by p.name asc , p.lastname desc")
    List<Person> findAllBetweenName(String c1 , String c2);

    @Query("select p.id, upper(p.name), lower(p.lastname), upper(p.programmingLanguage)from Person p")
    List<Object[]> findAllPersonDataListCase();
    
    @Query("select upper(p.name || ' ' || p.lastname) from Person p")
    List<String> findAllFullNameConcatUpper();

    @Query("select lower(concat(p.name,' ',p.lastname)) from Person p")
    List<String> findAllFullNameConcatLower();

    // @Query("select concat(p.name,' ',p.lastname)from Person p") con || tambien sirva para concatenar
    @Query("select p.name || ' ' || p.lastname from Person p")
    List<String> findAllFullNameConcat();

    //cuenta todos los lenguajes que hay sin repetirlos 
    @Query("select count(distinct(p.programmingLanguage)) from Person p")
    Long findAllLanguageDistinctCount();

    @Query("select distinct(p.programmingLanguage) from Person p")
    List<String> findAllLanguageDistinct();
    
    @Query("select p.name from Person p")
    List<String> findAllNames();

    @Query("select distinct(p.name) from Person p")
    List<String> findAllNamesDistinct();

    //necesita poner todo el paquete completo , ya que no pertenece al contexto de jpa 
    @Query("select new com.gaston.springboot.jpa.springboot_jpa.dto.PersonDto(p.lastname , p.name) from Person p")
    List<PersonDto> findAllPersonDto();

    //no hace falta poner todo el paquete de la clase porque es una clase entity 
    //y esta en el contexto de jpa enonces la puede encontrar sin problema
    // se selecciona una instancia de la clase Person, y se pasa los argumento del constructor con dos parametros 
    @Query("select new Person(p.name , p.lastname) from Person p")
    List<Person> findObjectPersonPersonalized();

    @Query("select p.name from Person p where p.id=?1")
    String getNameById(Long id);

    @Query("select p.id from Person p where p.id=?1")
    String getIdById(Long id);

    @Query("select concat(p.name,' ',p.lastname)as fullname from Person p where p.id=?1")
    String getFullNameById(Long id);


    
    @Query("select p from Person p where p.id=?1")
    Optional<Person> findOne(Long id);

    @Query("select p from Person p where p.name=?1")
    Optional<Person> findOneName(String name);

    @Query("select p from Person p where p.name like %?1%")
    Optional<Person> findOneLikeName(String name);
    
    Optional<Person> findByNameContaining(String name);



    List<Person> findByProgrammingLanguage(String programmingLanguage);
    
    @Query("select p from Person p where p.programmingLanguage =?1 and p.name=?2")
    List<Person> buscarByProgrammingLanguage(String programmingLanguage,String name);
    
    List<Person> findByProgrammingLanguageAndName(String programmingLanguage,String name);



    @Query("select p ,  p.programmingLanguage from Person p")
    List<Object[]> findAllMixPerson();

    @Query("select p.id, p.name,p.lastname , p.programmingLanguage from Person p")
    List<Object[]> obtenerPersonDataList();

    @Query("select p.id, p.name,p.lastname , p.programmingLanguage from Person p where p.id=?1")
    Optional<Object> obtenerPersonDataById(Long id);

    @Query("select p.name , p.programmingLanguage from Person p")
    List<Object[]> obtenerPersonData();

    @Query("select p.name , p.programmingLanguage from Person p where p.name=?1")
    List<Object[]> obtenerPersonData(String name);

    @Query("select p.name , p.programmingLanguage from Person p where p.name =?1 and p.programmingLanguage=?2")
    List<Object[]> obtenerPersonData(String name , String programmingLenguage);
} 