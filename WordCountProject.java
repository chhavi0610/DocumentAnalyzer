package com.mycompany.wordcountproject;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.TreeSet;

public class WordCountProject {

    public static void main(String[] args) throws FileNotFoundException {
        
        String input = ReadFile.getInputFile("D:\\InputFile.txt");
    // input= Operations.removeStopWord(input);
       input =Operations.removeSymbol(input);
        System.out.println(input);
//        //System.out.println(Operations.getUniqueList(Operations.getDuplicateWords(input)));
//        for (String t : ts) {
//            System.out.print(t);
//        }
   //     String [][] array = Operations.getWordCount(Operations.getDuplicateWords(input), ts);
     //   String [][] arr = Operations.getBottom10(array);
        //System.out.println(Operations.getWordCount(Operations.getDuplicateWords(input),ts));        
  //      Operations.print(array);
    }
}
