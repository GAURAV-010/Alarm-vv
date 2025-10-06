import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime= null;
        String filePath = "src\\Baarishein.wav";
        while(alarmTime== null){
            try{
                System.out.print("Enter an Alarm Time : ");
                String inputTime = scanner.nextLine();

                alarmTime = LocalTime.parse(inputTime,formatter );
                System.out.println("Alarm set for : "+ alarmTime);
            }
            catch(DateTimeParseException e){
                System.out.println("Enter proper time ");
            }
            if (alarmTime != null && alarmTime.isBefore(LocalTime.now())) {
                System.out.println("Alarmed time has already passed");
                alarmTime = null;
            }
        }
        AlarmClock alarmclock = new AlarmClock(alarmTime,filePath,scanner);
        Thread alarmThread = new Thread(alarmclock);
        alarmThread.start();

    }
}