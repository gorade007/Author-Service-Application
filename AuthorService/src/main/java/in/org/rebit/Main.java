package in.org.rebit;


import in.org.rebit.configuration.AuthorApplicationConfiguration;
import in.org.rebit.entity.Author;
import in.org.rebit.exception.AuthorNotFoundException;
import in.org.rebit.service.AuthorService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws AuthorNotFoundException {
       Scanner sc = new Scanner(System.in);
        AnnotationConfigApplicationContext factory
                =  new AnnotationConfigApplicationContext(AuthorApplicationConfiguration.class);

        AuthorService authorService = factory.getBean(AuthorService.class);



        int choice;
        do{
            System.out.print("Enter choice: ");
            System.out.println("1) Create Author \t 2) Find By ID \t 3) Find by Name \t 4) Delete Author \t 5) Update Author");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Adding Author");
                    System.out.println("Enter Author Name: ");
                    String name = sc.next();
                    System.out.println("Enter Author email: ");
                    String email = sc.next();
                    System.out.println("Enter Author phone: ");
                    Long phone = sc.nextLong();

                    authorService.create(new Author(name,email,phone));
                    break;


                case 2:
                    System.out.println("Finding Author");
                    System.out.println("Enter Author Id: ");
                    Long id = sc.nextLong();
                    authorService.findById(id);

                case 3:
                    System.out.println("Finding Author");
                    System.out.println("Enter Author Name: ");
                    String name1  = sc.next();
                    authorService.findByName(name1);

                case 4:
                    System.out.println("Deleting Author");
                    System.out.println("Enter Author Id: ");
                    Long id1 = sc.nextLong();
                    authorService.delete(id1);

                case 5:
                    System.out.println("Update Author");
                    System.out.println("Enter Author Id: ");
                    long id2 = sc.nextLong();
                    System.out.println("Enter Updated Author Email : ");
                    String email1 = sc.next();
                    //authorService.update(id2);
            }

        }
        while (choice != -1);
    }
}