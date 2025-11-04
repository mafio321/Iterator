package edu.io;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String t = ui(args);        
        if(t==null) return;
        var ts = new TextSource(t);
        if(args[0].equalsIgnoreCase("c")) {
            var it = ts.iterator();
            while(it.hasNext()){
                System.out.println(it.next());
            }
        }
        else {
            var it = ts.wordIterator();
            while(it.hasNext()){
                System.out.println(it.next());
            }
        }
        
    }

    private static String ui(String[] args) {
        if(args.length==0 || args.length>2) System.out.println("itx <tryb> [<nazwa_pliku>]");
        else{
            if(args[0].equalsIgnoreCase("c") || args[0].equalsIgnoreCase("w")){
                if(args.length==1) return ConsoleGetT();
                else return FileGetT(args[1]);
            }else System.out.println("Podano nieznany tryb:\nc -- iterowanie po znakach,\nw -- iterowanie po słowach.");
        }
        return null;
    }

    private static String ConsoleGetT() {
        Scanner sc = new Scanner(System.in);
        String output = sc.nextLine();
        sc.close();
        return output;
    }
    private static String FileGetT(String filename) {
        File file = new File(filename);
        try {
            Scanner scFile = new Scanner(file);
            String outputFile = "";
            while (scFile.hasNextLine()) {
                outputFile += scFile.nextLine();
            }
            scFile.close();
            return outputFile;
        } catch (FileNotFoundException e) {
            System.out.println("Nie znaleziono pliku: " + filename);
        }
        return null;
    }
}