package org.example.main;

import org.example.dao.PersonDao;
import org.example.dao.PersonDaoImpl;
import org.example.entity.Person;

import java.util.List;
import java.util.Scanner;

public class PersonMain {
    public static void main(String[] args) {
        PersonDao personDao = new PersonDaoImpl();
        Scanner sc = new Scanner(System.in);
        
        while(true) {
            System.out.println("\n1. Find All\n2. Add Person\n3. Find By Id\n4. Find By Name\n5. Sort By Name Desc\n6. Exists By Id\n7. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            
            switch(choice) {
                case 1:
                    List<Person> persons = personDao.findAll();
                    for(Person p : persons) {
                        System.out.println(p.getId() + " " + p.getFname() + " " + p.getLname());
                    }
                    break;
                case 2:
                    System.out.print("Enter fname: ");
                    String fname = sc.nextLine();
                    System.out.print("Enter lname: ");
                    String lname = sc.nextLine();
                    personDao.addPerson(new Person(fname, lname));
                    break;
                case 3:
                    System.out.print("Enter id: ");
                    int id = sc.nextInt();
                    Person p = personDao.findById(id);
                    break;
                case 4:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    Person person = personDao.findByNameContaining(name);
                    break;
                case 5:
                    List<Person> sorted = personDao.findFnameBySortDesc();
                    for(Person ps : sorted) {
                        System.out.println(ps.getId() + " " + ps.getFname() + " " + ps.getLname());
                    }
                    break;
                case 6:
                    System.out.print("Enter id: ");
                    int checkId = sc.nextInt();
                    System.out.println(personDao.existsById(checkId));
                    break;
                case 7:
                    System.out.println("Exit");
                    return;

            }
        }
    }
}