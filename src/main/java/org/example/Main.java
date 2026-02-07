package org.example;

import java.util.Scanner;
import  java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
        static Map<String, String> entriesBook = new HashMap<>();
        static List<String> entriesToVerify = new ArrayList<>();

        public static void verifyEntries() {
            for (String entryName : entriesToVerify){
                if (entriesBook.containsKey(entryName))
                    System.out.println(entryName +"="+entriesBook.get(entryName));
                else System.out.println("NotFound");
            }
        }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Provide the total of entries for the phoneBook: ");
        int entries = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < entries; i++) {
            System.out.println("Please provide the name of entry "+(i+1)+". Only lower-case letters and format first-name last-name: ");
            String readingName = scanner.nextLine();
            if (!readingName.matches("^[a-z]+ [a-z]+$"))
                throw new Exception("Please add a correct name format");
            System.out.println("Please provide the phone number of entry "+readingName+". Exactly 8 digits without any leading zeros: ");
            String readingPhone = scanner.nextLine();
            if (!readingPhone.matches("\\d{8}"))
                throw new Exception("Please add a correct phone format");

            entriesBook.put(readingName, readingPhone);
        }

        for (int i = 0; i < entries; i++) {
            System.out.println("Please provide the name of entry "+(i+1)+" you are looking for");
            String readingName = scanner.nextLine();
            entriesToVerify.add(readingName);
        }

        verifyEntries();
    }
}