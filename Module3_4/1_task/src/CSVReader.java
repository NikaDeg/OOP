import java.io.*;

public class CSVReader {
    private final static String FILENAME = "Module3_4/1_task/temploki.csv";
    public static void main(String[] args) {
        FileReader file;
        BufferedReader bufferedstream = null;
        String line;
        String[] columnNames = new String[0];
        boolean header = true;
        double sum = 0;
        int count = 0;

        try {
            file = new FileReader(FILENAME);
            bufferedstream = new BufferedReader(file);

            do {
                line = bufferedstream.readLine();
                if (line != null) {
                    if (header) {
                        header = false; //I skiped 1st header line
                    } else {
                        String[] columns = line.split(";");
                        // column[0] - date, [1] - t.
                        if (columns[0].contains("01.01.2023")) {
                            sum += Double.parseDouble(columns[1].replace(',', '.'));
                            count++;
                        }
                    }
                }
            } while (line != null);

            System.out.println("Average temperature on 1.1.2023: " + sum / count);

        } catch (IOException e) {
            // Error output, will print to console even in case of output redirection
            System.err.println(e);
        } finally {
            try {
                // we will close the stream only if we were able to open it
                if (bufferedstream != null)
                    bufferedstream.close();
            } catch (Exception e) {
                System.out.println("Error while closing the file " + FILENAME);
            }
        }
    }
}
