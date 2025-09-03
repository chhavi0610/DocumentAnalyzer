package com.mycompany.wordcountproject;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class ReadFile {

    public static String getInputFile(String filePath) throws FileNotFoundException {
        File file = new File(filePath);
        Scanner sc = new Scanner(file);

        String Input = "";

        while (sc.hasNext()) {
            Input = Input + sc.next() + " ";
        }
        return Input;
    }

    public static ArrayList<Character> getSymbols(String filePath) throws FileNotFoundException {
        File file = new File(filePath);
        Scanner sc = new Scanner(file);
        ArrayList<Character> symbolList = new ArrayList<>();
      
        while (sc.hasNext()) {
        String token = sc.next().trim(); 
        if (!token.isEmpty()) {
            symbolList.add(token.charAt(0)); 
        }
    }

    sc.close();
        return symbolList;
    }

    public static ArrayList getstopwordFile(String s) throws FileNotFoundException {
        File file = new File(s);
        Scanner sc = new Scanner(file);
        ArrayList<String> stopword = new ArrayList<>();
        while (sc.hasNext()) {
            stopword.add(sc.next());
        }
        return stopword;
    }
}
