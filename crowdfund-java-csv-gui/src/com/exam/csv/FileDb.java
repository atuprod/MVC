package com.exam.csv;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileDb {
    private final Path dataDir;

    public FileDb(String dataDir){
        this.dataDir = Paths.get(dataDir);
    }

    public Path path(String name){
        return dataDir.resolve(name);
    }

    public void ensureDir(){
        try { Files.createDirectories(dataDir); } catch (IOException ignored) {}
    }

    public boolean exists(String name){
        return Files.exists(path(name));
    }

    public List<String[]> readAll(String name){
        Path p = path(name);
        List<String[]> rows = new ArrayList<>();
        if (!Files.exists(p)) return rows;
        try (BufferedReader br = Files.newBufferedReader(p)){
            String line;
            while ((line = br.readLine()) != null){
                rows.add(parseCsvLine(line));
            }
        } catch (IOException e){
            throw new RuntimeException(e);
        }
        return rows;
    }

    public synchronized void writeAll(String name, List<String[]> rows){
        Path p = path(name);
        try (BufferedWriter bw = Files.newBufferedWriter(p)){
            for (String[] r : rows){
                bw.write(joinCsv(r));
                bw.newLine();
            }
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    // minimal CSV (no quotes inside values for simplicity)
    private static String[] parseCsvLine(String line){
        List<String> out = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        boolean inQ = false;
        for (int i=0;i<line.length();i++){
            char c = line.charAt(i);
            if (c=='"'){ inQ = !inQ; }
            else if (c==',' && !inQ){ out.add(sb.toString()); sb.setLength(0); }
            else sb.append(c);
        }
        out.add(sb.toString());
        return out.toArray(new String[0]);
    }

    private static String joinCsv(String[] cols) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cols.length; i++) {
            String v = cols[i] == null ? "" : cols[i];
            if (v.contains(",") || v.contains("\"")) {
                // escape double quote ( " → "" )
                v = "\"" + v.replace("\"", "\"\"") + "\"";
            }
            if (i > 0) sb.append(',');
                sb.append(v);
        }
        return sb.toString();
    }

}   
