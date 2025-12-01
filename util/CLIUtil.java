package util;

import java.util.Scanner;

public class CLIUtil {
  private static Scanner scanner;

  static {
    scanner = new Scanner(System.in);
  }

  public static int getInt() {
    return scanner.nextInt();
  }

  public static double getDouble() {
    return scanner.nextDouble();
  }
   public static String getString() {
    return scanner.next();
  }
   public static String askForString(String message) {
    System.out.println(message);
    return scanner.nextLine();
  }
}

