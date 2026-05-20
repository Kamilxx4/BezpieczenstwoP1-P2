import java.io.*;
import java.nio.file.*;
import java.security.MessageDigest;

public class Main
{
    private static final String SAVE_FILE = "file_state.txt";

    public static void main(String[] args)
    {
        String filePath = "test.txt";

        try
        {
            byte[] fileBytes = Files.readAllBytes(Paths.get(filePath));

            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(fileBytes);

            StringBuilder currentHash = new StringBuilder();

            for (byte b : hashBytes)
            {
                currentHash.append(String.format("%02x", b));
            }

            File stateFile = new File(SAVE_FILE);

        }
        catch (Exception e)
        {
            System.out.println("Błąd: " + e.getMessage());
        }
    }
}