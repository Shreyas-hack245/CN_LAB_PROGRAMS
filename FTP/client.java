import java.io.*;
import java.net.*;

public class client {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("127.0.0.1", 4000);

        BufferedReader key = new BufferedReader(
            new InputStreamReader(System.in));

        System.out.println("Enter filename:");
        String fname = key.readLine();

        PrintWriter pw = new PrintWriter(s.getOutputStream(), true);
        pw.println(fname);

        BufferedReader br = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        String str;
        while ((str = br.readLine()) != null) {
            System.out.println(str);
        }

        s.close();
    }
}