import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.util.Scanner;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class AlarmClock implements Runnable {
    private final LocalTime alarmTime;
    private final String filePath;
    private final Scanner scanner;

    AlarmClock(LocalTime alarmTime, String filePath, Scanner scanner) {
        this.alarmTime = alarmTime;
        this.filePath = filePath;
        this.scanner = scanner;
    }

    public void run() {
        while(LocalTime.now().isBefore(this.alarmTime)) {
            try {
                Thread.sleep(1000L);
                int hours = LocalTime.now().getHour();
                int min = LocalTime.now().getMinute();
                int sec = LocalTime.now().getSecond();
                System.out.printf("\r%02d:%02d:%02d", hours, min, sec);
            } catch (InterruptedException var4) {
                System.out.println("Thread Got Interrupted");
            }
        }

        System.out.println("\n-----------Alaram Ringing------");
        this.playSound(this.filePath);
    }

    private void playSound(String filePath) {
        File file = new File(filePath);

        try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)) {
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
            System.out.println("Press enter to stop");
            this.scanner.nextLine();
            this.scanner.close();
        } catch (UnsupportedAudioFileException var8) {
            System.out.println("audio format not supported");
        } catch (LineUnavailableException var9) {
            System.out.println("Audio is Unavailable");
        } catch (IOException var10) {
            System.out.println("Something went wrong ");
        }

    }
}