package com.gaston.springboot.jpa.springboot_jpa_relationship;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

import com.gaston.springboot.jpa.springboot_jpa_relationship.entities.Address;
import com.gaston.springboot.jpa.springboot_jpa_relationship.entities.Client;
import com.gaston.springboot.jpa.springboot_jpa_relationship.entities.ClientDetails;
import com.gaston.springboot.jpa.springboot_jpa_relationship.entities.Course;
import com.gaston.springboot.jpa.springboot_jpa_relationship.entities.Invoice;
import com.gaston.springboot.jpa.springboot_jpa_relationship.entities.Student;
import com.gaston.springboot.jpa.springboot_jpa_relationship.repositories.ClientDetailsRepository;
import com.gaston.springboot.jpa.springboot_jpa_relationship.repositories.ClientRepository;
import com.gaston.springboot.jpa.springboot_jpa_relationship.repositories.CourseRepository;
import com.gaston.springboot.jpa.springboot_jpa_relationship.repositories.InvoiceRepository;
import com.gaston.springboot.jpa.springboot_jpa_relationship.repositories.StudentRepository;

@SpringBootApplication
public class SpringbootJpaRelationshipApplication implements CommandLineRunner {

	@Autowired
	private ClientRepository clientRepository;

	@Autowired
	private InvoiceRepository invoiceRepository;

	@Autowired
	private ClientDetailsRepository clientDetailsRepository;

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private CourseRepository courseRepository;

	public static void main(String[] args) {
		SpringApplication.run(SpringbootJpaRelationshipApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		// manyToOneFindByIdClient();
		// oneToMany();
		// oneToManyFindById();
		// removeAddress();
		// removeAddressById();
		// oneToManyInvoiceBidireccional();
		// removeInvoiceBidireccionalFindById();
		// oneToOne();
		// oneToOneBidireccional();
		// oneToOneBidireccionalFindById();
		// manyToMany();
		// manyToManyFindById();
		// manyToManyRemoveFindById(); 
		// manyToManyRemove();
		// manyToManyBidireccional();	
		// manyToManyBidireccionalRemove();
		manyToManyBidireccionalFindById();
	}

	@Transactional
	public void manyToManyRemoveBidireccionalFindById(){
		Optional<Student> studentOptional1 = studentRepository.findOneWithCourses(1L); 
		Optional<Student> studentOptional2 = studentRepository.findOneWithCourses(2L); 

		Student student1 = studentOptional1.orElseThrow();
		Student student2 = studentOptional2.get();

		Course course1 = courseRepository.findOneWithStudents(1L).get();
		Course course2 = courseRepository.findOneWithStudents(2L).get();
		
		// student1.setCourses(Set.of(course1, course2));
		// student2.setCourses(Set.of(course2));

		student1.addCourse(course1);
		student1.addCourse(course2);
		student2.addCourse(course2);

		studentRepository.saveAll(List.of(student1, student2));
		
		System.out.println(student1);
		System.out.println(student2);

		Optional<Student> studentOptionalDb = studentRepository.findOneWithCourses(1L);
		if(studentOptionalDb.isPresent()){

			Student studentDb = studentOptionalDb.get();
			Optional<Course> courseOptionalDb = courseRepository.findOneWithStudents(1L);
			
			if(courseOptionalDb.isPresent()){
				Course courseDb = courseOptionalDb.get();
				
				studentDb.removeCourse(courseDb);
				studentRepository.save(studentDb);
				
				System.out.println("Student after removing course: " + studentDb);
			}
		}
	}

	@Transactional
	public void manyToManyBidireccionalFindById(){
		Optional<Student> studentOptional1 = studentRepository.findOneWithCourses(1L); 
		Optional<Student> studentOptional2 = studentRepository.findOneWithCourses(2L); 

		Student student1 = studentOptional1.orElseThrow();
		Student student2 = studentOptional2.get();

		Course course1 = courseRepository.findOneWithStudents(1L).get();
		Course course2 = courseRepository.findOneWithStudents(2L).get();
		
		// student1.setCourses(Set.of(course1, course2));
		// student2.setCourses(Set.of(course2));

		student1.addCourse(course1);
		student1.addCourse(course2);
		student2.addCourse(course2);

		studentRepository.saveAll(List.of(student1, student2));
		
		System.out.println(student1);
		System.out.println(student2);
	}

	@Transactional
	public void manyToManyBidireccionalRemove(){
		Student student1 = new Student("pepito", "Gonzalez");
		Student student2 = new Student("Juan", "Gonzalez");

		Course course1 = new Course("Java", "pepe Gonzalez");
		Course course2 = new Course("Spring", "pepe Gonzalez");
		
		// student1.setCourses(Set.of(course1, course2));
		// student2.setCourses(Set.of(course2));

		student1.addCourse(course1);
		student1.addCourse(course2);
		student2.addCourse(course2);

		studentRepository.saveAll(List.of(student1, student2));
		
		System.out.println(student1);
		System.out.println(student2);

		Optional<Student> studentOptionalDb = studentRepository.findOneWithCourses(3L);
		if(studentOptionalDb.isPresent()){

			Student studentDb = studentOptionalDb.get();
			Optional<Course> courseOptionalDb = courseRepository.findOneWithStudents(3L);
			
			if(courseOptionalDb.isPresent()){
				Course courseDb = courseOptionalDb.get();
				
				studentDb.removeCourse(courseDb);
				studentRepository.save(studentDb);
				
				System.out.println("Student after removing course: " + studentDb);
			}
		}
	}

	@Transactional
	public void manyToManyBidireccional(){
		Student student1 = new Student("pepito", "Gonzalez");
		Student student2 = new Student("Juan", "Gonzalez");

		Course course1 = new Course("Java", "pepe Gonzalez");
		Course course2 = new Course("Spring", "pepe Gonzalez");
		
		// student1.setCourses(Set.of(course1, course2));
		// student2.setCourses(Set.of(course2));

		student1.addCourse(course1);
		student1.addCourse(course2);
		student2.addCourse(course2);

		studentRepository.saveAll(List.of(student1, student2));
		
		System.out.println(student1);
		System.out.println(student2);
	}

	@Transactional
	public void manyToManyRemove(){
		Student student1 = new Student("pepito", "Gonzalez");
		Student student2 = new Student("Juan", "Gonzalez");

		Course course1 = new Course("Java", "pepe Gonzalez");
		Course course2 = new Course("Spring", "pepe Gonzalez");
		
		student1.setCourses(Set.of(course1, course2));
		student2.setCourses(Set.of(course2));

		studentRepository.saveAll(List.of(student1, student2));
		
		System.out.println(student1);
		System.out.println(student2);

		Optional<Student> studentOptionalDb = studentRepository.findOneWithCourses(3L);
		if(studentOptionalDb.isPresent()){

			Student studentDb = studentOptionalDb.get();
			Optional<Course> courseOptionalDb = courseRepository.findById(3L);
			
			if(courseOptionalDb.isPresent()){
				Course courseDb = courseOptionalDb.get();
				
				studentDb.getCourses().remove(courseDb);
				studentRepository.save(studentDb);
				
				System.out.println("Student after removing course: " + studentDb);
			}
		}
	}
	
	@Transactional
	public void manyToManyRemoveFindById(){
		Optional<Student> studentOptional1 = studentRepository.findById(1L); 
		Optional<Student> studentOptional2 = studentRepository.findById(2L); 

		Student student1 = studentOptional1.orElseThrow();
		Student student2 = studentOptional2.get();

		Course course1 = courseRepository.findById(1L).get();
		Course course2 = courseRepository.findById(2L).get();
		
		student1.setCourses(Set.of(course1, course2));
		student2.setCourses(Set.of(course2));

		studentRepository.saveAll(List.of(student1, student2));
		
		System.out.println(student1);
		System.out.println(student2);

		Optional<Student> studentOptionalDb = studentRepository.findOneWithCourses(1L);
		if(studentOptionalDb.isPresent()){

			Student studentDb = studentOptionalDb.get();
			Optional<Course> courseOptionalDb = courseRepository.findById(2L);
			
			if(courseOptionalDb.isPresent()){
				Course courseDb = courseOptionalDb.get();
				
				studentDb.getCourses().remove(courseDb);
				studentRepository.save(studentDb);
				
				System.out.println("Student after removing course: " + studentDb);
			}
		}
	}
	 
	@Transactional
	public void manyToManyFindById(){
		Optional<Student> studentOptional1 = studentRepository.findById(1L); 
		Optional<Student> studentOptional2 = studentRepository.findById(2L); 

		Student student1 = studentOptional1.orElseThrow();
		Student student2 = studentOptional2.get();

		Course course1 = courseRepository.findById(1L).get();
		Course course2 = courseRepository.findById(2L).get();
		
		student1.setCourses(Set.of(course1, course2));
		student2.setCourses(Set.of(course2));

		studentRepository.saveAll(List.of(student1, student2));
		
		System.out.println(student1);
		System.out.println(student2);
	}

	@Transactional
	public void manyToMany(){
		Student student1 = new Student("pepito", "Gonzalez");
		Student student2 = new Student("Juan", "Gonzalez");

		Course course1 = new Course("Java", "pepe Gonzalez");
		Course course2 = new Course("Spring", "pepe Gonzalez");
		
		student1.setCourses(Set.of(course1, course2));
		student2.setCourses(Set.of(course2));

		studentRepository.saveAll(List.of(student1, student2));
		
		System.out.println(student1);
		System.out.println(student2);
	}

	@Transactional
	public void oneToOneBidireccionalFindById() {
		Optional<Client> clientOptional = clientRepository.findById(2L);
		clientOptional.ifPresent(client -> {
			ClientDetails clientDetails = new ClientDetails(true, 100);

			client.setClientDetails(clientDetails);
			clientRepository.save(client);
			 
			// Recuperar el cliente actualizado desde la base de datos
			Client updatedClient = clientRepository.findById(client.getId()).orElseThrow();

			System.out.println("Saved Client: " + updatedClient);
		});
	}

	@Transactional
	public void oneToOneBidireccional() {
		Client client = new Client("Jhon", "Doe");

		ClientDetails clientDetails = new ClientDetails(true, 100);

		client.setClientDetails(clientDetails);
		clientRepository.save(client);

		System.out.println("Saved Client: " + client);

	}

	@Transactional
	public void oneToOneFindById() {
		ClientDetails clientDetails = new ClientDetails(true, 100);
		clientDetailsRepository.save(clientDetails);

		Optional<Client> clientOptional = clientRepository.findOne(2L);
		clientOptional.ifPresent(client -> {
			client.setClientDetails(clientDetails);
			clientRepository.save(client);

			System.out.println("Saved Client: " + client);
		});

	}

	@Transactional
	public void oneToOne() {
		ClientDetails clientDetails = new ClientDetails(true, 100);
		clientDetailsRepository.save(clientDetails);

		Client client = new Client("Jhon", "Doe");
		client.setClientDetails(clientDetails);
		clientRepository.save(client);

		System.out.println("Saved Client: " + client);

	}

	@Transactional
	public void removeInvoiceBidireccionalFindById() {
		// video 170 para crear el cliente de manera manual , y no buscarlo en la base
		// de datos como este caso
		Optional<Client> optionalClient = clientRepository.findOne(1L);
		optionalClient.ifPresent(client -> {
			Invoice invoice1 = new Invoice("compras de la casa", 5000L);
			Invoice invoice2 = new Invoice("compras de oficina", 8000L);

			Set<Invoice> invoices = new HashSet<>();
			invoices.add(invoice1);
			invoices.add(invoice2);

			client.setInvoices(invoices);

			invoice1.setClient(client);
			invoice2.setClient(client);

			clientRepository.save(client);
			System.out.println(client);
		});

		Optional<Client> optionalClient2 = clientRepository.findOne(1L);

		optionalClient2.ifPresent(client -> {
			Optional<Invoice> invoiceOptional = invoiceRepository.findById(2L);

			invoiceOptional.ifPresent(invoice -> {
				// VIDEO 170 PARA CREAR UN METODO EN CLIENTE QUE ELIMINE LA FACTURA
				client.getInvoices().remove(invoice);
				invoice.setClient(null); // Remove the reference to the client
				clientRepository.save(client);
				System.out.println(client);
			});

		});

	}

	@Transactional
	public void oneToManyInvoiceBidireccionalFindById() {

		Optional<Client> optionalClient = clientRepository.findOne(2L);
		optionalClient.ifPresent(client -> {
			Invoice invoice1 = new Invoice("compras de la casa", 5000L);
			Invoice invoice2 = new Invoice("compras de oficina", 8000L);

			Set<Invoice> invoices = new HashSet<>();
			invoices.add(invoice1);
			invoices.add(invoice2);

			client.setInvoices(invoices);

			invoice1.setClient(client);
			invoice2.setClient(client);

			clientRepository.save(client);
			System.out.println(client);

		});

	}

	@Transactional
	public void oneToManyInvoiceBidireccional() {
		// video 168 , otra forma de hacer la relacion bidireccional
		// desde la clase cliente se hace un metodo para guardar la factura
		// y desde esa mimo metodo se guarda el cliente
		Client client = new Client("Jhon", "Doe");

		Invoice invoice1 = new Invoice("compras de la casa", 5000L);
		Invoice invoice2 = new Invoice("compras de oficina", 8000L);

		Set<Invoice> invoices = new HashSet<>();
		invoices.add(invoice1);
		invoices.add(invoice2);

		client.setInvoices(invoices);

		invoice1.setClient(client);
		invoice2.setClient(client);

		clientRepository.save(client);
		System.out.println(client);
	}

	@Transactional
	public void removeAddressById() {

		Optional<Client> optionalClient = clientRepository.findById(2L);
		optionalClient.ifPresent(client -> {
			Address address1 = new Address("Calle 1", 123);
			Address address2 = new Address("Calle 2", 456);

			Set<Address> addresses = new HashSet<>();
			addresses.add(address1);
			addresses.add(address2);
			client.setAddresses(addresses); // Updated to use the Set<Address> directly
			clientRepository.save(client);

			Client clientDB = clientRepository.save(client);

			System.out.println(clientDB);

			Optional<Client> optionalClient2 = clientRepository.findOne(2L);
			optionalClient2.ifPresent(c -> {
				c.getAddresses().remove(address1);
				clientRepository.save(c);
				System.out.println("Updated Client: " + c);
			});

		});
	}

	@Transactional
	public void removeAddress() {
		Client client = new Client("Jhon", "Doe");

		Address address1 = new Address("Calle 1", 123);
		Address address2 = new Address("Calle 2", 456);

		client.getAddresses().add(address1);
		client.getAddresses().add(address2);

		clientRepository.save(client);
		System.out.println("Saved Client: " + client);

		Optional<Client> optionalClient = clientRepository.findById(3L);
		optionalClient.ifPresent(c -> {
			c.getAddresses().remove(address1);
			clientRepository.save(c);
			System.out.println("Updated Client: " + c);
		});

	}

	@Transactional
	public void oneToManyFindById() {

		Optional<Client> optionalClient = clientRepository.findById(2L);
		optionalClient.ifPresent(client -> {
			Address address1 = new Address("Calle 1", 123);
			Address address2 = new Address("Calle 2", 456);

			Set<Address> addresses = new HashSet<>();
			addresses.add(address1);
			addresses.add(address2);
			client.setAddresses(addresses);
			clientRepository.save(client);

			Client clientDB = clientRepository.save(client);

			System.out.println(clientDB);

		});

	}

	@Transactional
	public void oneToMany() {
		Client client = new Client("Jhon", "Doe");

		Address address1 = new Address("Calle 1", 123);
		Address address2 = new Address("Calle 2", 456);

		client.getAddresses().add(address1);
		client.getAddresses().add(address2);

		clientRepository.save(client);
		System.out.println("Saved Client: " + client);

	}

	@Transactional
	public void manyToOne() {
		Client client1 = new Client("Jhon", "Doe");
		clientRepository.save(client1);

		Invoice invoice1 = new Invoice("compras de oficina", 2000L);
		invoice1.setClient(client1);

		Invoice invoiceDB = invoiceRepository.save(invoice1);
		System.out.println("Saved Invoice: " + invoiceDB);
	}

	@Transactional
	public void manyToOneFindByIdClient() {

		Optional<Client> optionalClient = clientRepository.findById(1L);
		if (optionalClient.isPresent()) {
			Client client1 = optionalClient.get();

			Invoice invoice1 = new Invoice("compras de oficina", 2000L);
			invoice1.setClient(client1);

			Invoice invoiceDB = invoiceRepository.save(invoice1);
			System.out.println("Saved Invoice: " + invoiceDB);
		}

	}

}
