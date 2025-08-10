package part3.String;

import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String userName,password;
        System.out.println("Please Enter Your Name : ");
        userName = s.nextLine();
        System.out.println("Please Enter Your Password : ");
        password = s.nextLine();
        if(userName.equals("Khaleel") && password.equals("sunshine")){
            System.out.println("You have successfully logged in!");
        }else{
            System.out.println("Incorrect username or password!");
        }

    }
}
