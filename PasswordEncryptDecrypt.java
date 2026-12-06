import java.util.Scanner;

public class PasswordEncryptDecrypt {

  public static void encrypt(char[] password, int key) {
    for (int i = 0; i < password.length; ++i) {
      password[i] = (char) (password[i] - (key % 26));
    }
  }

  public static void decrypt(char[] password, int key) {
    for (int i = 0; i < password.length; ++i) {
      password[i] = (char) (password[i] + (key % 26));
    }
  }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Enter the password: ");
    String input = scanner.next();

    // Convert String to char array so it can be modified in-place like C
    char[] password = input.toCharArray();

    System.out.println("Password= " + new String(password));

    encrypt(password, 0xFACA);
    System.out.println("Encrypted value= " + new String(password));

    decrypt(password, 0xFACA);
    System.out.println("Decrypted value= " + new String(password));

    scanner.close();
  }
}