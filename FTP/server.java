import java.io.*;
import java.net.*;

public class server {
    public static void main(String[] args) throws Exception {
        ServerSocket sersock = new ServerSocket(4000);
        System.out.println("Server ready for connection");

        Socket sock = sersock.accept();
        System.out.println("Connection is successful and waiting for chatting");

        InputStream istream = sock.getInputStream();
        BufferedReader fileRead =
            new BufferedReader(new InputStreamReader(istream));

        String fname = fileRead.readLine();

        OutputStream ostream = sock.getOutputStream();
        PrintWriter pwrite = new PrintWriter(ostream, true);

        // Check whether the file exists
        File file = new File(fname);

        if (file.exists()) {
            BufferedReader ContentRead =
                new BufferedReader(new FileReader(file));

            String str;
            while ((str = ContentRead.readLine()) != null) {
                pwrite.println(str);
            }

            ContentRead.close();
            System.out.println("File sent successfully.");
        } else {
            pwrite.println("ERROR: File does not exist.");
            System.out.println("File not found: " + fname);
        }

        sock.close();
        sersock.close();
        pwrite.close();
        fileRead.close();
    }
}