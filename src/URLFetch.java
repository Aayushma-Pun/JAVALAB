import java.io.*;
import java.net.*;

public class URLFetch {
    public static void main(String[] args) {
        try {
            URL url = new URL("https://www.example.com");
            URLConnection con = url.openConnection();
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(con.getInputStream()));
            String line;
            System.out.println("Fetching data...\n");

            while ((line = in.readLine()) != null) {
                // LINE BREAK AFTER HTML TAGS
                String formatted = line.replace(">", ">\n");
                System.out.println(formatted);
            }
            in.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}