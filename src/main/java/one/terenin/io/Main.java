package one.terenin.io;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        final String lineToBytesDirectly = "line_to_bytes_directly\uD83D\uDE02";


        byte[] bytesASCII = lineToBytesDirectly.getBytes(StandardCharsets.US_ASCII);
        //
        byte[] bytesUTF = lineToBytesDirectly.getBytes(StandardCharsets.UTF_16);
        System.out.println(Arrays.toString(bytesASCII));
        System.out.println(Arrays.toString(bytesUTF));

        File file = new File("./emoji.txt");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.out.println("Unable to create file: " + e.getMessage());
            }
        }

        boolean isFile = file.isFile();
        if (!isFile) {
            throw new RuntimeException("The file is a masked directory");
        }

        //Writer writer = new BufferedWriter(Files.newBufferedWriter(file.toPath()));
        // rewrite to writer OutputStream code
        // extra: create reader and inputStream, try to read data, is it has any diffs?

        OutputStream outputStream = null;
        try {
            outputStream = new BufferedOutputStream(Files.newOutputStream(file.toPath()));

            outputStream.write(bytesASCII);
            outputStream.write("\n".getBytes(StandardCharsets.UTF_8));
            outputStream.write(bytesUTF);
        } finally {
            if (outputStream != null) {
                outputStream.close();
            }
        }

    }
}
