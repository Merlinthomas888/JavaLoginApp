import java.util.Scanner;
import java.util.HashMap;

public class Login
{
    public static void main(String[] args) {
        HashMap<String,String> users = new HashMap<>();
        users.put("MERLIN","1234");
        users.put("ADMIN","abc@2025");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the username :");
        String userName = sc.nextLine();

        System.out.print("Enter the password");
        String userPassword = sc.nextLine();


        if(users.containsKey(userName))
        {       
            if(users.get(userName).equals(userPassword))
            {
                System.out.println("Login Successful Welcome" + userName);
            }
            else{
                System.out.println("Login Failed ");
            }
        }
        else{
            System.out.println("User doesnot exists ");
        }
    }
}