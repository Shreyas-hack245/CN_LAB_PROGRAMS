import java.io.*;
import java.net.*;

public class server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(4000);
        System.out.println("Server ready");

        Socket s = ss.accept();

        BufferedReader br = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        String fname = br.readLine();

        BufferedReader fr = new BufferedReader(
            new FileReader(fname));

        PrintWriter pw = new PrintWriter(
            s.getOutputStream(), true);

        String str;
        while ((str = fr.readLine()) != null) {
            pw.println(str);
        }

        s.close();
        ss.close();
    }
}