import java.io.FileWriter;
import java.io.IOException;

public class Main{

    public static void main(String[] args) {
        
        // how to write a file using java 

        // fileWriter : good for small or medium sized tet files
        // buffered writer : better performance for large amount of text
        // printWriter : best for structured data,like reports and logs
        // fileOutputStream /: best for binary files (e.g.  images, audio,files)

        try(FileWriter writer =  new FileWriter("C:\\Users\\91828\\OneDrive\\Desktop\\test.txt")) {
            writer.write("i like eating pizza");
            System.out.println("the file has been written");
        } catch (IOException e) {
            System.out.println("could not write file");
        }
    }
}