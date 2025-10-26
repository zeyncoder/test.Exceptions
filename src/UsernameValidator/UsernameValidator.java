package UsernameValidator;

import java.util.Scanner;

public class UsernameValidator {
     public static void validateUsername(String username){
if(username.length() < 5){
throw new IllegalArgumentException("Istifadeci adi 5 herfden azdir ");
}  if (username.contains(" ")) {
    throw new IllegalArgumentException("Bosluq olmadan yazilmalidir");
    
} if (Character.isDigit(username.charAt(0))) {
    throw new IllegalArgumentException("Username reqemle baslaya bilmez");
    
}
         if (!username.matches("[A-Za-z0-9]+")) {
             throw new IllegalArgumentException("İstifadəçi adı yalnız hərflər və rəqəmlərdən ibarət olmalıdır!");
         }
         System.out.println(username);


     }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Username: ");
String username = scanner.nextLine();
try {
    validateUsername(username);
}catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
}
finally {
    scanner.close();
}





    }
}
