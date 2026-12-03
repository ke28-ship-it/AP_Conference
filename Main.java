import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
       File myObj = new File("names.csv");

        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                // 1,Twyford,Marcus,3
                String[] arrAttend = data.split(",");
                // [1, Twyford, Marcus, 3]
                Attendee a1 = new Attendee(Integer.parseInt(arrAttend[0]), arrAttend[1], arrAttend[2], Integer.parseInt(arrAttend[3]));
                System.out.println(a1.GetFName());
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        } 
    }
}