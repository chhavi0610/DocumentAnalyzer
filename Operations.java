package com.mycompany.wordcountproject;

import java.io.FileNotFoundException;
import java.util.*;

public class Operations {

    public static String removeSymbol(String input) throws FileNotFoundException {
        ArrayList<Character> symbolList = ReadFile.getSymbols("D:\\SpecialSymbol.txt");
        
        char inputArray[] = input.toCharArray();
        
        ArrayList<Character> inputList = new ArrayList<>();
        for (Character character : inputArray) {
            inputList.add(character);
        }
        inputList.removeAll(symbolList);
        String str = "";
        for (Character character : inputList) {
            str += character;
        }
        return str;
    }

    public static String removeStopWord(String input) throws FileNotFoundException {
        ArrayList<String> stopwords = ReadFile.getstopwordFile("D:\\StopWord.txt");
        String inputString[] = input.split(" ");
        ArrayList<String> inputList = new ArrayList<>();
        for (String string : inputString) {
            inputList.add(string);
        }
        inputList.removeAll(stopwords);
        String Input = "";
        for (String string : inputList) {
            Input += string + " ";
        }
        return Input;
    }
  
    public static ArrayList<String> getDuplicateWords(String input) {

        String[] inputString = input.split(" ");

        ArrayList<String> wordList = new ArrayList<>();
        for (String string : inputString) {
            wordList.add(string);
        }
        return wordList;

    }

    public static TreeSet<String> getUniqueList(ArrayList<String> wordList) {
        return new TreeSet<>(wordList);

    }

    public static String[][] getWordCount(ArrayList<String> wordList, TreeSet<String> uniqueList) {

        String wordCount[][] = new String[uniqueList.size()][2];
        int row = 0;
        for (String strings : uniqueList) {
            wordCount[row][0] = strings;
            wordCount[row][1] = String.valueOf(Collections.frequency(wordList, strings));
            row++;
        }
        return wordCount;
    }

    public static String[][] getAscending(String[][] wordCount) {
        for (int i = 0; i < wordCount.length; i++) {
            for (int j = 0; j < wordCount.length; j++) {
                int value1 = Integer.parseInt(wordCount[i][1]);
                int value2 = Integer.parseInt(wordCount[j][1]);
                if (value1 > value2) {
                    String temp = wordCount[i][0];
                    wordCount[i][0] = wordCount[j][0];
                    wordCount[j][0] = temp;

                    temp = wordCount[i][1];
                    wordCount[i][1] = wordCount[j][1];
                    wordCount[j][1] = temp;
                }
            }
        }

        return wordCount;
    }

    public static String[][] getDescending(String[][] wordCount) {
        for (int i = 0; i < wordCount.length; i++) {
            for (int j = 0; j < wordCount.length; j++) {
                int value1 = Integer.parseInt(wordCount[i][1]);
                int value2 = Integer.parseInt(wordCount[j][1]);
                if (value1 < value2) {
                    String temp = wordCount[i][0];
                    wordCount[i][0] = wordCount[j][0];
                    wordCount[j][0] = temp;

                    temp = wordCount[i][1];
                    wordCount[i][1] = wordCount[j][1];
                    wordCount[j][1] = temp;
                }
            }
        }

        return wordCount;
    }

    public static String[][] getTop5(String[][] wordCount) {
        String top5[][] = new String[5][2];
        for (int i = 0; i < 5; i++) {
            top5[i][0] = wordCount[i][0];
            top5[i][1] = wordCount[i][1];
        }
        return top5;
    }

    public static String[][] getTop10(String[][] wordCount) {
        String top10[][] = new String[10][2];
        for (int i = 0; i < 10; i++) {
            top10[i][0] = wordCount[i][0];
            top10[i][1] = wordCount[i][1];
        }
        return top10;
    }

    public static String[][] getBottom5(String[][] wordCount) {
        String Bottom5[][] = new String[5][2];
        for (int i = 0; i < 5; i++) {
            Bottom5[i][0] = wordCount[i][0];
            Bottom5[i][1] = wordCount[i][1];
        }
        return Bottom5;
    }

    public static String[][] getBottom10(String[][] wordCount) {
        String Bottom10[][] = new String[5][2];
        for (int i = 0; i < 5; i++) {
            Bottom10[i][0] = wordCount[i][0];
            Bottom10[i][1] = wordCount[i][1];
        }
        return Bottom10;
    }

    public static char[][] getCharCount(String input) {
        char[][] alphabet = new char[26][2];
        char inputArr[] = input.toCharArray();

        int row = 0;

        ArrayList<Character> charList = new ArrayList<>();
        for (Character ch : inputArr) {
            charList.add(ch);
        }
        for(int i = 97;i<=122;i++){
        alphabet[row][0]=(char)i;
        alphabet[row][1]=(char)Collections.frequency(charList, (char)i);
        row++;
        }
        return alphabet;
    }

    public static char[][] getAscending(char[][] alphabet) {
        for (int i = 0; i < alphabet.length; i++) {
            for (int j = 0; j < alphabet.length; j++) {
                int value1 = (int)(alphabet[i][1]);
                int value2 = (int)(alphabet[j][1]);
                if (value1 > value2) {
                    char temp = alphabet[i][0];
                    alphabet[i][0] = alphabet[j][0];
                    alphabet[j][0] = temp;

                    temp = alphabet[i][1];
                    alphabet[i][1] = alphabet[j][1];
                    alphabet[j][1] = temp;
                }
            }
        }

        return alphabet;
    }

    public static char[][] getDescending(char[][] alphabet) {
        for (int i = 0; i < alphabet.length; i++) {
            for (int j = 0; j < alphabet.length; j++) {
                int value1 = (int)alphabet[i][1];
                int value2 = (int)alphabet[j][1];
                if (value1 < value2) {
                    char temp = alphabet[i][0];
                    alphabet[i][0] = alphabet[j][0];
                    alphabet[j][0] = temp;

                    temp = alphabet[i][1];
                    alphabet[i][1] = alphabet[j][1];
                    alphabet[j][1] = temp;
                }
            }
        }

        return alphabet;
    }

    public static char[][] getTop5(char[][] alphabet) {
        char top5[][] = new char[5][2];
        for (int i = 0; i < 5; i++) {
            top5[i][0] = alphabet[i][0];
            top5[i][1] = alphabet[i][1];
        }
        return top5;
    }

    public static char[][] getTop10(char[][] alphabet) {
        char top10[][] = new char[10][2];
        for (int i = 0; i < 10; i++) {
            top10[i][0] = alphabet[i][0];
            top10[i][1] = alphabet[i][1];
        }
        return top10;
    }

    public static char[][] getBottom5(char[][] alphabet) {
        char Bottom5[][] = new char[5][2];
        for (int i = 0; i < 5; i++) {
            Bottom5[i][0] = alphabet[i][0];
            Bottom5[i][1] = alphabet[i][1];
        }
        return Bottom5;
    }

    public static char[][] getBottom10(char[][] alphabet) {
        char Bottom10[][] = new char[5][2];
        for (int i = 0; i < 5; i++) {
            Bottom10[i][0] = alphabet[i][0];
            Bottom10[i][1] = alphabet[i][1];
        }
        return Bottom10;
    }

    public static void print(String[][] bottom) {
        for (String[] strings : bottom) {
            System.out.println(strings[0] + " " + strings[1]);
        }
    }

}
