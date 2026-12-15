
package filehandling;

import java.io.FileReader;
import java.io.StreamTokenizer;
import java.io.IOException;

public class StreamTokenizerDemo {

    public static void main(String[] args) {

        String fileName = "data/tokenizer_demo.txt";

        try {
            // Create sample file
            java.io.FileWriter writer = new java.io.FileWriter(fileName);
            writer.write("Car 100 Bike 200 ElectricCar 300");
            writer.close();

            try (FileReader reader = new FileReader(fileName)) {

                StreamTokenizer tokenizer = new StreamTokenizer(reader);

                while (tokenizer.nextToken() != StreamTokenizer.TT_EOF) {

                    if (tokenizer.ttype == StreamTokenizer.TT_WORD) {
                        System.out.println("Word: " + tokenizer.sval);

                    } else if (tokenizer.ttype == StreamTokenizer.TT_NUMBER) {
                        System.out.println("Number: " + tokenizer.nval);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
