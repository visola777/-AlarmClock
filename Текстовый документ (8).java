import java.util.*;

public class AlarmClock {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Hour: ");
        int h = sc.nextInt();
        System.out.print("Minute: ");
        int m = sc.nextInt();

        System.out.println("Alarm set...");

        while (true) {
            Calendar c = Calendar.getInstance();
            if (c.get(Calendar.HOUR_OF_DAY) == h &&
                c.get(Calendar.MINUTE) == m) {
                System.out.println("ALARM!!!");
                break;
            }
            Thread.sleep(1000);
        }
    }
}
