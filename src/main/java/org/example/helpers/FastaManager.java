package org.example.helpers;


import org.example.dto.FastaFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import javax.sound.sampled.Line;



public class FastaManager {
    public static FastaFile readFasta(String filePath) {
        Path path = Paths.get(filePath);
        FastaFile fastaFile = null;
        try {
            fastaFile = new FastaFile();
            for (String line : Files.readAllLines(path)) {
                if (line.startsWith(">")) {
                    fastaFile.setId(line.substring(1).trim());
                } else {
                    fastaFile.setContent(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo FASTA: " + e.getMessage());
        }
        return fastaFile;

    }

    public void writeFasta(FastaFile fastaFile, String filePath) {

        Path path = Paths.get(filePath);
        StringBuilder content = new StringBuilder();
        content.append(">").append(fastaFile.getId()).append("\n");
        content.append(fastaFile.getContent());
        try {
            Files.write(path, content.toString().getBytes());

        }catch (IOException e) {
            System.out.println("Error al escribir el archivo FASTA: " + e.getMessage());
        }


    }



}
