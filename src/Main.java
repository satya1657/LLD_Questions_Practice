import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        LocalDate localDate = LocalDate.now();
        LocalDateTime now = LocalDateTime.now();
        Date date = new Date();
        System.out.println("localDate --> "+now);
    }
}