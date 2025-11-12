package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;

public class MainApp {
   public static void main(String[] args) throws SQLException {
      AnnotationConfigApplicationContext context =
            new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);

      Car car1 = new Car ("Dodge", 1956);
      Car car2 = new Car ("Mercedes SL R129", 1989);
      Car car3 = new Car ("Lotus Elise", 1995);
      Car car4 = new Car ("BMW M3 E46", 1980);
      Car car5 = new Car ("Porsche 911", 1965);
      User user1 = new User("carUser1", "carUserLastName1", "carUser@mail.ru");
      User user2 = new User("carUser2", "carUserLastName2", "carUser@mail.ru");
      User user3 = new User("carUser3", "carUserLastName3", "carUser@mail.ru");
      User user4 = new User("carUser4", "carUserLastName4", "carUser@mail.ru");
      User user5 = new User("carUser5", "carUserLastName5", "carUser@mail.ru");

      user1.setCar(car1); user2.setCar(car2); user3.setCar(car3); user4.setCar(car4); user5.setCar(car5);
      userService.add(user1); userService.add(user2); userService.add(user3); userService.add(user4); userService.add(user5);

      System.out.println("User with this car:" + userService.getUserByCar("Dodge", 1956));

//      userService.add(new User("User1", "Lastname1", "user1@mail.ru"));
//      userService.add(new User("User2", "Lastname2", "user2@mail.ru"));
//      userService.add(new User("User3", "Lastname3", "user3@mail.ru"));
//      userService.add(new User("User4", "Lastname4", "user4@mail.ru"));
//
//      List<User> users = userService.listUsers();
//      for (User user : users) {
//         System.out.println("Id = "+user.getId());
//         System.out.println("First Name = "+user.getFirstName());
//         System.out.println("Last Name = "+user.getLastName());
//         System.out.println("Email = "+user.getEmail());
//         System.out.println();
//      }


      context.close();
   }
}
