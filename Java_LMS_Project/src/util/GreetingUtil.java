package util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class GreetingUtil {

    public static String getGreeting() {
        LocalDateTime now = LocalDateTime.now();
        int hour = now.getHour();

        String english;
        String kyrgyz;

        if (hour >= 5 && hour < 12) {
            english = "Good morning!";
            kyrgyz = "Кутман таң!";
        } else if (hour >= 12 && hour < 18) {
            english = "Good afternoon!";
            kyrgyz = "Кутман күн!";
        } else if (hour >= 18 && hour < 22) {
            english = "Good evening!";
            kyrgyz = "Кутман кеч!";
        } else {
            english = "Good night!";
            kyrgyz = "Кутман түн!";
        }

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("HH:mm:ss");

        return "---" + english + "---" + kyrgyz
                + " Саат: " + now.format(formatter) + "---";
    }
}
