package com.gaston.springboot.jpa.springboot_jpa;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

import com.gaston.springboot.jpa.springboot_jpa.dto.PersonDto;
import com.gaston.springboot.jpa.springboot_jpa.entities.Person;
import com.gaston.springboot.jpa.springboot_jpa.repositories.PersonRepository;

@SpringBootApplication
public class SpringbootJpaApplication implements CommandLineRunner{

	@Autowired
	private PersonRepository repository;

	public static void main(String[] args) {
		SpringApplication.run(SpringbootJpaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// list();
		// findOne();
		// create(); 
		update(); 
		// delete2();
		// personalizedQueries();
		// personalizedQueries2();
		// personalizedQueriesDistinc();
		// personalizedQueriesConcatUpperAndLowerCase();
		// personalizedQueriesBetween();
		// quriesFunctionAggregation();
		// subQueries();
		// whereIn();
	}
	@Transactional(readOnly = true)
	public void whereIn(){
		System.out.println("=======  Consulta where in ======= ");
		List<Long> ids = List.of(1L, 2L, 5L); // Replace with the desired IDs
		// List<Person> persons = repository.getPersonsByIds(Arrays.asList(1L, 2L, 5L));
		List<Person> persons = repository.getPersonsByIds(ids);
		persons.forEach(System.out::println);
	}

	@Transactional(readOnly = true)
	public void subQueries(){

		System.out.println("======= consulta por el nombre mas corto y su largo ======= ");
		List<Object[]> register = repository.getShorterName();
		register.forEach(reg ->{
			String name = (String) reg[0];
			Integer length = (Integer) reg[1];
			System.out.println("name = "+ name + " , length = "+ length);
		});
		
		System.out.println("======= consulta por el nombre mas corto y su largo ======= ");
		Optional<Person> optionaPerson = repository.getLastRegistration();
		optionaPerson.ifPresent(System.out::println);
	}


	@Transactional(readOnly = true)
	public void quriesFunctionAggregation(){
		System.out.println("=======  total de registro======= ");
		System.out.println(repository.totalPerson());

		System.out.println("=======  valor minimo de id ======= ");
		System.out.println(repository.minId());

		System.out.println("=======  valor maximo de id ======= ");
		System.out.println(repository.maxId());
		
		System.out.println("=======  consulta con el nombre y su largo ======= ");
		List<Object[]> namesWithLength = repository.getPersonNameLength();
		namesWithLength.forEach(arr -> System.out.println("Name: " + arr[0] + ", Length: " + arr[1]));
		
		System.out.println("=======  consulta con el nombre mas corto ======= ");
		System.out.println(repository.getMinLengthName());

		System.out.println("=======  consulta con el nombre mas largo ======= ");
		System.out.println(repository.getMaxLengthName());
		
		System.out.println("=======  consulta resumen de funciones de agregacion min , max, sum, avg, count ======= ");
		Object[] resumeReg = (Object[]) repository.getResumeAggregationFunction();
		System.out.println(
			"min = "+ resumeReg[0]+
			" , max = "+ resumeReg[1]+
			" , sum = "+ resumeReg[2]+
			" , avg = "+ resumeReg[3]+
			" , count = "+ resumeReg[4]);
	}	

	@Transactional(readOnly = true)
	public void personalizedQueriesBetween(){
		System.out.println("=======  consulta por rangos de id JPQL======= ");
		List<Person> persons = repository.findAllBetweenId(2,5);
		persons.forEach(System.out::println);
		
		System.out.println("=======  consulta por rangos de Nombre JPQL======= ");
		persons = repository.findAllBetweenName("J","Q");
		persons.forEach(System.out::println);
		
		System.out.println("=======  consulta por rangos de id nomenclatura jpa ======= ");
		persons = repository.findByIdBetweenOrderByIdDesc(2L,5L);
		persons.forEach(System.out::println);
		
		System.out.println("=======  consulta por rangos de Nombre con nomenclatura jpa ======= ");
		persons = repository.findByNameBetweenOrderByNameDescLastnameAsc("J","Q");
		persons.forEach(System.out::println);
		
		System.out.println("=======  consulta total ordenada ======= ");
		persons = repository.findAllByOrderByNameAscLastnameDesc();
		persons.forEach(System.out::println);
	}

	@Transactional(readOnly = true)
	public void personalizedQueriesConcatUpperAndLowerCase(){
		System.out.println("=======  consulta todos  nombres de persona ======= ");
		List<String> names = repository.findAllFullNameConcat();
		names.forEach(System.out::println);
		
		System.out.println("=======  consulta todos  nombres de persona mayuscula ======= ");
		names = repository.findAllFullNameConcatUpper();
		names.forEach(System.out::println);

		System.out.println("=======  consulta todos  nombres de persona minuscula ======= ");
		names = repository.findAllFullNameConcatLower();
		names.forEach(System.out::println);
		
		System.out.println("=======  consulta todos  nombres de persona upper y lower ======= ");
		List<Object[]> regs = repository.findAllPersonDataListCase();
		// repoNames.forEach(System.out::println);
		regs.forEach(reg -> System.out.println("id ="+ reg[0]+" ,mombre= "+reg[1]+" ,apellido= "+reg[2]+" ,lenguaje= "+reg[3]));

	}

	@Transactional(readOnly = true)
	public void personalizedQueriesDistinc(){
		System.out.println("=======  consulta con nombres de persona ======= ");
		List<String> names = repository.findAllNames();
		names.forEach(System.out::println);
	
		System.out.println("=======  consulta con nombres unicos de persona ======= ");
		names = repository.findAllNamesDistinct();
		names.forEach(System.out::println);

		System.out.println("=======  consulta con nombres unicos de Lenguajes ======= ");
		names = repository.findAllLanguageDistinct();
		names.forEach(System.out::println);
		
		System.out.println("=======  numeros unicos de Lenguajes ======= ");
		Long count = repository.findAllLanguageDistinctCount();
		System.out.println(count);

	}

	@Transactional(readOnly = true)
	public void personalizedQueries2(){
		System.out.println("======= mostrando el lenguaje , mas el obj persona ============");
		
		List<Object[]> personReg = repository.findAllMixPerson();
		personReg.forEach(per ->{
			System.out.println("lenguaje "+per[1]+ " persona "+per[0]);
		});

		System.out.println("======= mostrando datos de la instancia de la clase Person ============");
		
		List<Person> personList = repository.findObjectPersonPersonalized();
		personList.forEach(System.out::println);
		
		System.out.println("======= mostrando datos de la instancia de la clase Person ============");
		List<PersonDto> personDto = repository.findAllPersonDto();
		personDto.forEach(System.out::println);
	}

	@Transactional
	public void personalizedQueries(){
		String name = repository.getNameById(1L);
		System.out.println("======= mostrando el nombre por id ============");
		System.out.println(name);
		System.out.println("======= mostrando el nombre completo con concat por id ============");
		System.out.println(repository.getFullNameById(1L));
		System.out.println("======= mostrando el id por id ============");
		System.out.println(repository.getIdById(1L));
	
		System.out.println("======= mostrando campos personalizados por id ============");
		Optional<Object> optionalReg= repository.obtenerPersonDataById(1L);
		if (optionalReg.isPresent()) {
			Object[] personReg = (Object[]) optionalReg.orElseThrow();
			System.out.println("id ="+ personReg[0]+" ,mombre= "+personReg[1]+" ,apellido= "+personReg[2]+" ,lenguaje= "+personReg[3]);
		}

		System.out.println("======= mostrando campos personalizados lista ============");
		List<Object[]> regs = repository.obtenerPersonDataList();
		regs.forEach(reg -> System.out.println("id ="+ reg[0]+" ,mombre= "+reg[1]+" ,apellido= "+reg[2]+" ,lenguaje= "+reg[3]));
	}

	@Transactional
	public void delete(){
		repository.findAll().forEach(System.out::println);

		Scanner scanner = new Scanner(System.in);
		System.out.println("Ingrese la id para delete");
		Long id = scanner.nextLong();

		repository.deleteById(id);

		repository.findAll().forEach(System.out::println);
		scanner.close();
	}

	@Transactional
	public void delete2(){
		repository.findAll().forEach(System.out::println);

		Scanner scanner = new Scanner(System.in);
		System.out.println("Ingrese la id para delete");
		Long id = scanner.nextLong();

		Optional<Person> optionalPerson = repository.findById(id);

		optionalPerson.ifPresentOrElse(
			// p -> repository.delete(p) , las 2 formas de hacerlo 
			repository::delete ,
		 () -> System.out.println("persona no encontrada"));

		repository.findAll().forEach(System.out::println);
		scanner.close();
	}

	@Transactional
	public void update(){
		Scanner scanner =  new Scanner(System.in);
		System.out.println("ingrese el id");
		Long id = scanner.nextLong();

		Optional<Person> optionalPerson = repository.findById(id);

		optionalPerson.ifPresent(person ->{
			System.out.println(person);
			System.out.println("ingrese el nuevo lenguaje");
			String programmingLanguage = scanner.next();
			person.setProgrammingLanguage(programmingLanguage);
			repository.save(person);
			System.out.println(person);
		});
		scanner.close();
	}

	@Transactional
	public void create(){
		Scanner scanner = new Scanner(System.in);
		String name = scanner.next();
		String lastname = scanner.next();
		String programmingLanguage = scanner.next();
		scanner.close();

		Person person = new Person(null, name, lastname, programmingLanguage);
		Person personNew = repository.save(person);

		System.out.println(personNew);

		repository.findById(personNew.getId()).ifPresent(System.out::println);
	}

	@Transactional(readOnly = true)
	public void findOne(){
		// Person person = null;
		// Optional<Person> optionalPerson = repository.findById(3L);
		// // if(!optionalPerson.isEmpty()){
		// if(optionalPerson.isPresent()){ 
		// 	person = optionalPerson.get();
		// }
		// System.out.println(person);
		repository.findByNameContaining("an").ifPresent(System.out::println);
	}

	@Transactional(readOnly = true)
	public void list(){
		// List<Person> persons = (List<Person>) repository.findAll();
		// List<Person> persons = (List<Person>) repository.findByProgrammingLanguage("Java");
		// List<Person> persons = (List<Person>) repository.buscarByProgrammingLanguage("Java","Andres");

		List<Person> persons =repository.findByProgrammingLanguageAndName("Java","Andres");

		persons.stream().forEach(person -> System.out.println(person));

		List<Object[]> personsValues = repository.obtenerPersonData();
		personsValues.stream().forEach(person -> System.out.println(person[0] + " en "+person[1]));

	}
}
