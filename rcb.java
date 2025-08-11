
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import static javax.print.attribute.standard.MediaSizeName.C;

public class rcb {
    public static  void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formater = DateTimeFormatter.ofPattern("HH:mm:ss");

        LocalTime alarmtime = null;
        String  filepath = "sunflower.wav";

        while(alarmtime == null) {

            try {
                System.out.println("Enter alarm time in HH:mm:ss format in military time ,fuck AM/PM,:");
                String input = scanner.nextLine();

                alarmtime = LocalTime.parse(input, formater);
               // System.out.println("Alarm set for: " + alarmtime);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid time format. Please enter time in HH:mm:ss format.");
            }

        }




        AlarmClock alarm = new AlarmClock(alarmtime,filepath,scanner );
        Thread alarmThread = new Thread(alarm);
        alarmThread.start();





    }
}