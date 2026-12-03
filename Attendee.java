// Attendee.java     
// @Author ELON KATZ
  
import java.io.File;                  // Import the File class
import java.io.FileNotFoundException; // Import this class to handle errors
import java.util.Scanner;             // Import the Scanner class to read text files

public class Attendee {
  private int id;
  private String lName;
  private String fName;
  private int comp;

  public Attendee(int inid, String inlName, String infName, int incomp){
    id = inid;
    lName = inlName;
    fName = infName;
    comp = incomp;
  }

  public String GetFName(){
    return fName;
  }
  public String GetLName(){
    return lName;
  }
  public int GetComp(){
    return comp;
  }
}