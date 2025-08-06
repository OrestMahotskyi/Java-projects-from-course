import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTime {
    public static void main(String[] args) {
        Date current = new Date();
        SimpleDateFormat DayOfWeer = new SimpleDateFormat("d MMM");
        SimpleDateFormat DayOfWeeK = new SimpleDateFormat("\"yyyy-MM-dd'T'HH:mm:ss.SSSXXX\"");
        String DayOfWeek = DayOfWeer.format(current);
        String DayOfWeep = DayOfWeeK.format(current);
        System.out.println("Current day of week " + DayOfWeek);
        System.out.println("Current day of week " + DayOfWeep);
    }
}
