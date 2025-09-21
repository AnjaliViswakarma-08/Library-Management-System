package src.util;
import java.util.*;
import java.io.*;
public class FileUtil {
    // Reading a file
    public static List<String> readFile(String fn)
    {
        List<String> lines = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(fn)))
        {
            for(String line = br.readLine();line!=null;line = br.readLine())
                lines.add(line);
        }
        catch(IOException e)
        {
            System.out.println("File not Found, Returning Empty list: "+fn);
        }
        return lines;
    }
    // Writing a file - overwrites all the data present with the current data provided
    public static void writeFile(String fn,List<String> lines)
    {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(fn)))
        {
            for(String s:lines)
            {
                bw.write(s);
                bw.newLine();
            }
            
        }
        catch(IOException e)
        {
            System.out.println("Error Writing to the file "+fn);
        }
    }
    // Appending Data
    public static void appendLine(String fn,String line)
    {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(fn,true)))
        {
            bw.write(line);
            bw.newLine();            
        }
        catch(IOException e)
        {
            System.out.println("Error Writing to the file "+fn);
        }
    }
}
