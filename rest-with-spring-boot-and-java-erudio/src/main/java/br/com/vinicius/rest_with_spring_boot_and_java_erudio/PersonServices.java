package br.com.vinicius.rest_with_spring_boot_and_java_erudio;

import br.com.vinicius.rest_with_spring_boot_and_java_erudio.model.Person;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

@Service
public class PersonServices {

    private final AtomicLong counter = new AtomicLong();
    private Logger logger = Logger.getLogger(PersonServices.class.getName());

    public List<Person> findAll() {
        List<Person> persons = new ArrayList<Person>();
        for (int i = 0; i < 8; i++){
            Person person = mockPerson(i);
            persons.add(person);
        }
        return persons;
    }

    private Person mockPerson(int i) {
        Person person = new Person();
        person.setId(counter.incrementAndGet());
        person.setFirstName("FirstName " + i);
        person.setLastName("LastName " + i);
        person.setAddress("Address nº " + i);
        person.setGender("Male");

        return person;
    }

    public Person findById(String id){
        logger.info("Finding on Person");

        Person person = new Person();
        person.setId(counter.incrementAndGet());
        person.setFirstName("Vinicius");
        person.setLastName("Polo");
        person.setAddress("Avenida Paulista, 2000");
        person.setGender("Male");

        return person;
    }

    public Person create(Person person){
        logger.info("Create one Person");

        return person;
    }
    public Person update(Person person){
        logger.info("Update one Person");

        return person;
    }

    public void delete(String id){
        logger.info("Deleting one Person");

    }
}
