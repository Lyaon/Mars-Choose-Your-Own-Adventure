import java.util.Scanner;
import java.util.Random;
class Main {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int survivalhours = 3;
    int health = 10;
    Random random = new Random();
    int survivalchance2 = random.nextInt(10) + 1;
    System.out.println("Hello, whats your name?");
    String name = input.next();
    System.out.println("Welcome to Mars " + name);
    System.out.println("You just landed with your explorers");
    System.out.println("You landed in a sandstorm");
    System.out.println("[1] Do you try and build a shelter");
    System.out.println("[2] Do you try and run to somewhere without a sandstorm");
    int choice1 = input.nextInt();

    if (choice1 == 1) {
      System.out.println("You grab whatever supplies you can from your ship while it is rocking back and forth");
      System.out.println("A fellow explorer suddenly yells that the ship is going to tip over");
      System.out.println("You all hastily jump out but forget your first aid kit and water.");
      System.out.println("[1] Do you go back in and risk getting trapped");
      System.out.println("[2] Do you forget about it and come back later?");
      int choice2 = input.nextInt();
      if (choice2 == 1) {
        System.out.println("You run back in and grab the supplies");
        int survivalchance1 = random.nextInt(2) + 1;
        if (survivalchance1 == 1) {
          System.out.println("Before you make it out, the ship tips over and crushes you!");
          System.exit(0);
        } else if (survivalchance1 == 2) {
          System.out.println("You sneak back in and manage to get out with supplies just as the ship tips over, collapsing in on itself and destroying any further resources!");
          survivalhours = survivalhours + 4;
        }
      } else if (choice2 == 2) {
        System.out.println("You decide to leave it in hopes that it is still there when you return but it lowers the length that you can survive.");
        survivalhours = survivalhours - 1;
      }
    }
      System.out.println("You push a little through the howling wind and sand to a little mound of sand and use the materials you gathered to build something that resembles a shelter.");
      System.out.println("You and the explorers stay in your shelter fighting the sand for over an hour");
      survivalhours = survivalhours - 1;
      System.out.println(" ");
      System.out.println("Another explorer says that it looks like the storm is letting up");
      System.out.println("[1] Do you risk your life to go back and look for radio equipment");
      System.out.println("[2] Stay put and wait out the storm but risk not being able to get help after");
      int choice3 = input.nextInt();
      if (choice3 == 1) {
        int survivalchance3 = random.nextInt(3) + 1;
        System.out.println("You decide to go back and look for radio equipment");
        System.out.println("You slowly make it back to the ship and look around for any reminants of radio tech");
        System.out.println("You find a radio receiver and try to use it to call for help");
        if (survivalchance3 == 1 || survivalchance3 == 2) {
          System.out.println("The radio reciever doesn't work. You are stranded without help and a destroyed ship");
          System.out.println("At that moment the ship moves and crushed you. The End");
          System.exit(0);
        if (survivalchance3 == 3) {
          System.out.println("The radio works and you radio for help. They say that help will be there in 3 hours.");
          System.out.println("You make it back to the group of explorers");
          System.out.println("You have to hold on for another 2 hours.");
            // switch statement deciding how many hours you survive longer
            switch (survivalchance2) {
              case 1:
                System.out.println("Sadly you dont survive long enough");
                System.exit(0);
              case 2:
                System.out.println("Sadly you dont survive long enough");
                System.exit(0);
              case 3:
                System.out.println("You manage to survive and help arrives and rescues you!");
                System.exit(0);
              case 4: 
                System.out.println("You manage to survive and help arrives and rescues you!");
                System.exit(0);
              case 5:
                System.out.println("You manage to survive and help arrives and rescues you!");
                System.exit(0);
              case 6:
                System.out.println("You manage to survive and help arrives and rescues you!");
                System.exit(0);
              case 7:
                System.out.println("You manage to survive and help arrives and rescues you!");
                System.exit(0);
              case 8:
                 System.out.println("You manage to survive and help arrives and rescues you!");
                 System.exit(0);
               case 9:
                 System.out.println("You manage to survive and help arrives and rescues you!");
                 System.exit(0);
               case 10:
                 System.out.println("You manage to survive and help arrives and rescues you!");
                 System.exit(0);
         }
     }
       if (choice3 == 2) {
         System.out.println("You decide to stay put and wait out the storm and hope that the other explorer gets help and makes it back");
         survivalhours = survivalhours - 3;
         if (survivalhours <= 0) {
           System.out.println("After hours and hours of waiting nobody returns, you have run out of food and water and your oxygen tanks are running low.");
           System.out.println("You manage to hold on for a few more hours but eventually you die");
           System.exit(0);
         }
         if (survivalhours > 0) {
           System.out.println("After more than 3 hours of anxiously waiting you see a figure appear through the still raging storm");
           System.out.println("The explorer returns and says that help is on the way in 3 hours");
           System.out.print("You hope that you can hold on for long enough");
           // switch statement deciding how many hours you survive longer
           switch (survivalchance2) {
             case 1:
               System.out.println("Sadly you dont survive long enough");
               System.exit(0);
             case 2:
               System.out.println("Sadly you dont survive long enough");
               System.exit(0);
             case 3:
               System.out.println("Sadly you dont survive long enough");
               System.exit(0);
             case 4: 
               System.out.println("You manage to survive and help arrives and rescues you!");
               System.exit(0);
             case 5:
               System.out.println("You manage to survive and help arrives and rescues you!");
               System.exit(0);
             case 6:
               System.out.println("You manage to survive and help arrives and rescues you!");
               System.exit(0);
             case 7:
               System.out.println("You manage to survive and help arrives and rescues you!");
               System.exit(0);
             case 8:
               System.out.println("You manage to survive and help arrives and rescues you!");
               System.exit(0);
             case 9:
               System.out.println("You manage to survive and help arrives and rescues you!");
               System.exit(0);
             case 10:
               System.out.println("You manage to survive and help arrives and rescues you!");
               System.exit(0);
         }
   } else if (choice1 == 2) {
     System.out.println("You trek to somewhere without a sandstorm");
     System.out.println("The sand is too much though, and you fall and don't get up");
     System.out.println("The end.");
     System.exit(0); 
   }
 }          
        }
      }
  }
}