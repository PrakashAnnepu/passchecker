import java.util.Scanner;

public class PasswordValidator{

    public static String validatePassword(String password){
        if (password.length() < 8){
            return "FAIL: Too short. Must be at least 8 characters.";
        }
        boolean hasUpper=false;
        boolean hasDigit=false;
        for (int i=0;i<password.length();i++){
            char c=password.charAt(i);
            if (Character.isUpperCase(c)){
                hasUpper=true;
            }
            if (Character.isDigit(c)){
                hasDigit=true;
            }
        }

        if (!hasUpper && !hasDigit){
            return "FAIL: Missing an uppercase letter AND a digit.";
        }
        if (!hasUpper){
            return "FAIL: Missing an uppercase letter";
        }
        if (!hasDigit){
            return "FAIL: Missing a digit";
        }
        return "SUCCESS: Password is strong!";
    }

    
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);
        String res= "";

        while (true){
            System.out.print("Enter a new password: ");
            String passw=scanner.nextLine();
            res = validatePassword(passw);
            System.out.println(res);
            if (res.startsWith("SUCCESS")){
                System.out.println("Password saved successfully.Welcome");
                break;
            }
            else{
                System.out.println("Please try again.\n");
            }
        }
        scanner.close();
    }
}