import java.util.Scanner;

public class SensorArrayTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Sensor[] sensors = new Sensor[5];
        double totalSum = 0;

        for (int i = 0; i < sensors.length; i++) {
            System.out.print("Enter location for sensor "+(i + 1)+": ");
            String loc = input.next();

            System.out.print("Enter temperature reading: ");
            double temp = input.nextDouble();

            sensors[i] = new Sensor(loc, temp);

            totalSum += sensors[i].reading;
        }

        double average = totalSum / sensors.length;
        System.out.println("Average Temperature: " + average);

    }
}
