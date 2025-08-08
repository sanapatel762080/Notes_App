import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NoteApp{
    
    private static Scanner sc = new Scanner(System.in);

    

    
    private static void readNote(File file) {
        try{
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;
            boolean hasContent = false;

            while((line = br.readLine()) != null)
            {
                System.out.println(line);
                hasContent = true;
            }
            if(!hasContent)
            {
                System.out.println("No Notes found");
            }

        }catch(IOException e)
        {
        System.err.println("Error reading file: " + e.getMessage());

        }
    }


    private static void writeNote(File file) {
    System.out.println("Enter note content (single line):");
    String note = sc.nextLine();
    
    try (FileWriter fw = new FileWriter(file, true);
         BufferedWriter bw = new BufferedWriter(fw)) {

        bw.write(note);
        bw.newLine();
        System.out.println("Your Note Saved!!");

    } catch (IOException e) {
        System.err.println("Error writing to file: " + e.getMessage());
    }
}


    
    public static void main(String[] args) {

        File file = new File("notes.txt");

         try {
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            System.err.println("Error creating notes file: " + e.getMessage());
            System.exit(1);
        }
        int choice=0;

        do
        {
            System.out.println();
            System.out.println();
            System.out.println("***********WELCOME TO NOTES APP*************");
            System.out.println("***********                    *************");
            System.out.println("**          Select The Option Below        **");
            System.out.println("**                                         **");
            System.out.println("**         1. Write A Note                 **");
            System.out.println("**         2. Read A Note                  **");
            System.out.println("**         3. Exit                         **");
            
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 3.");
                continue; // go back to menu
            }

            switch(choice)
            {
                case 1: 
                        writeNote(file);
                        break;

                case 2:
                        readNote(file);
                        break;

                
                case 3: 
                        System.out.println("Thank You for Visiting...");
                        choice = 4;
                        break;

                default :
                        System.out.println("Invalid Option...please choose between(1-3)");
            }

        }while(choice != 3);

    }
}

