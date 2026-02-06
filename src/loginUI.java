import java.util.Scanner;

public class loginUI {
     static UserService userService = new UserService();//Make this static so static methods can use it
     static Scanner input= new Scanner(System.in);

     public loginUI(){
        String continueChoice = "";//
        do{
        System.out.print("1. Login \n 2. Register New User \n 3. Exit");
            System.out.println();
        System.out.println("Enter the choice:");

        int choice= input.nextInt();
        input.nextLine();

        switch (choice){
            case 1:
                perfomLogin();
                break;
            case 2:
                performRegister();
                break;
            case 3:
                System.exit(0);
            default:
                System.out.println("invalid choice");

        }
        System.out.print("\nDo you want to go back to the Main Entrance? (y/n): ");
        continueChoice = input.next();
        input.nextLine();
    }while(continueChoice.equalsIgnoreCase("y"));


    }
    private static void perfomLogin(){

        System.out.println("enter the username:");
        String uname= input.nextLine();

        System.out.println("enter the password:");
        String password= input.nextLine();
        Users user= userService.login(uname,password);

        if(user!= null){
            System.out.println("Your are welcome" +user.getUsername());
            // HAND-OFF: Move to the Dashboard UI
            new dashboardUI(user);
        }else{
            System.out.println("Invalid credentilas");
        }
    }

    private static void performRegister(){
        Users newUser=new Users();

        System.out.println("enter the username:");
        newUser.setUsername(input.nextLine());
        System.out.print("Enter New Password: ");
        newUser.setPassword(input.nextLine());
        System.out.print("Enter Email: ");
        newUser.setEmail(input.nextLine());
        System.out.print("Enter Address: ");
        newUser.setAddress(input.nextLine());

        String result = userService.registerUser(newUser);
        System.out.println(result);

        if(result.contains("successfully")) {
            System.out.println("Please login with your username to start shopping!");
        }

    }



}
