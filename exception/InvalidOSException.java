package exception;

public class InvalidOSException extends Exception{
    public InvalidOSException(int angka) {
        System.out.println("Salah pilihan operating system: " + angka);
    }
}
