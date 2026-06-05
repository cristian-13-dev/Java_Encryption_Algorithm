package org.example;

import java.util.Scanner;

public class Main {
  static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    Message message = new Message();

    String userMessage;
    String userKey;

    System.out.println("Please select a option (1 or 2): ");
    System.out.println("1. Encrypt a message");
    System.out.println("2. Decrypt a message");
    System.out.println();
    System.out.print("Your option: ");

    int userOption = scanner.nextInt();
    scanner.nextLine();

    if (userOption == 1) {
      System.out.print("Enter your secret message: ");
      userMessage = scanner.nextLine();

      System.out.print("Create a key to encrypt your message: ");
      userKey = scanner.nextLine();

      System.out.println(message.process(userMessage, userKey, Mode.ENCRYPT));
    } else {
      System.out.print("Enter your encrypted message: ");
      userMessage = scanner.nextLine();

      System.out.print("Enter the secret key: ");
      userKey = scanner.nextLine();

      System.out.println(message.process(userMessage, userKey, Mode.DECRYPT));
    }

    scanner.close();
  }
}
