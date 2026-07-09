package com.internship.calculator;

import java.io.*;
import java.util.Scanner;

public class Main {
    static FileWriter writer;

    public static void main(String[] args) throws IOException {
        System.out.println("JVM Runtime Version: " + System.getProperty("java.version"));
        writer = new FileWriter("results.txt", true);
        String filePath = openFile();
        readFile(filePath);
        writer.close();
    }

    public static String openFile()
    {
        Scanner scanner = new Scanner(System.in);
        String path = " ";
        boolean valid = false;

        while (!valid)
        {
            System.out.print("Enter file path: ");
            path = scanner.nextLine();

            if (new File(path).isFile()) {
                System.out.println("File opened");
                valid = true;
            }
            else
            {
                System.out.println("File not found: " + path);
                System.out.println("Please check the path and try again.");
            }
        }


        return path;
    }


    public static void readFile(String path)
    {
        try(BufferedReader reader = new BufferedReader(new FileReader(path)))
        {
            String l;
            while ((l = reader.readLine()) != null)
                calculate(l);
        }
        catch(FileNotFoundException e)
        {
            System.out.println("Could not locate file");
        }
        catch(IOException e)
        {
            System.out.println("Something went wrong");
        }
    }

    public static void calculate(String line){

        String[] parts = line.trim().split("\\s+");
        if (parts.length == 3)
        {
            try
            {
                double num1 = Double.parseDouble(parts[0]);
                double num2 = Double.parseDouble(parts[2]);
                char operation = parts[1].charAt(0);

                switch(operation){
                    case '+' -> writeFile(String.valueOf(num1 + num2));
                    case '-' -> writeFile(String.valueOf(num1 - num2));
                    case '*' -> writeFile(String.valueOf(num1 * num2));
                    case '/' -> {
                        if (num2 == 0)
                            writeFile("Error: Division by zero is mathematically undefined");
                        else
                            writeFile(String.valueOf(num1 / num2));
                    }
                    default -> writeFile("Error: Operator " + operation + " not supported");
                }
            }
            catch(NumberFormatException e)
            {
                writeFile("Error: Invalid number format on this token");
            }

        }
        else
        {
            writeFile("Error: Malformed expression structure");
            return;
        }

    }

    public static void writeFile(String result)
    {
        try {
            writer.write(result + "\n");
        } catch (IOException e) {
            System.out.println("Could not write result: " + e.getMessage());
        }
    }
}