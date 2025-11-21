//File Name EmployeeManager.java

import java.io.*;
import java.util.*;

public class EmployeeManager {
    public static void main(String[] args) {

        if (args.length != anObject:1) {
            system.out.print.ln(x:"Error: please provide exactly one command-line argument. ");
            system.out.print.ln("usage");
            system.out.print.ln(" l - list all employees");
            system.out.print.ln(" s - show a random employee");
            system.out.print.ln(" +<name>" - add new employee name");
            system.out.print.ln(" ?<name> - search for an employee");
            system.out.print.ln("c : counts words and characters");
            system.out.print.ln(" u<name> - update an employee name");
            system.out.print.ln(" d<name> - delete an employee name");
            return;
        }
        // Check arguments
        if (args[0].equals("l")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                String line = reader.readLine();
                String employee[] = line.split(",");
                for (String emp : employee) {
                    System.out.println(emp);
                }
            } catch (Exception e) {
            }
            System.out.println("Data Loaded.");
        } else if (args[0].equals("s")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                String line = reader.readLine();
                System.out.println(l);
                String employee[] = line.split(",");
                Random random = new Random();
                int idx = random.nextInt(employee.length);
                System.out.println(e[idx]);
            } catch (Exception e) {
            }
            System.out.println("Data Loaded.");
        } else if (args[0].contains("+")) {
            System.out.println("Loading data ...");
            try {
                BufferedWriter writer = new BufferedWriter(
                        new FileWriter("employees.txt", true));
                String name = args[0].substring(1);
                writer.write(", " + name);
                writer.close();
            } catch (Exception e) {
            }
            System.out.println("Data Loaded.");
        } else if (args[0].contains("?")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                String l = r.readLine();
                String e[] = l.split(",");
                boolean found = false;
                String s = args[0].substring(1);
                for (int i = 0; i < e.length && !found; i++) {
                    if (e[i].equals(s)) {
                        System.out.println("Employee found!");
                        found = true;
                    }
                }
            } catch (Exception e) {
            }
            System.out.println("Data Loaded.");
        } else if (args[0].contains("c")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                String line = r.readLine();
                char[] chars = line.toCharArray();
                boolean inWord = false;
                int count = 0;
                for (char c : chars) {
                    if (c == ' ' || ",") {
                        if (!inWord) {
                            count++;
                            inWord = true;
                        } else {
                            inWord = false;
                        }
                    } count++
                    System.out.println(count + " word(s) found " + chars.length);
                }catch (Exception e) {
                System.out.println("Data Loaded.");
            }
            }else if  (args[0].contains("u")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));
                String line = reader.readLine();
                String employee[] = line.split(",");
                String n = args[0].substring(1);
                for (int i = 0; i < employee.length; i++) {
                    if (employee[i].equals(n)) {
                        employee[i] = "Updated";
                    }
                }
                BufferedWriter writer = new BufferedWriter(
                        new FileWriter("employees.txt"));
                writer.write(String.join(",", e));
                writer.close();
                System.out.println("Data Updated.");
                } catch (Exception e) {
                System.out.println("Data Updated.");
                }
        } else if (args[0].contains("d")) {
            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                            new InputStreamReader(
                                    new FileInputStream("employees.txt")));
                String line = reader.readLine();
                String employee[] = line.split(",");
                String name = args[0].substring(1);
                List<String> list = new ArrayList<>(Arrays.asList(employee));
                list.remove(name);
                BufferedWriter writer = new BufferedWriter(
                        new FileWriter("employees.txt"));
                writer.write(String.join(",", list));
                writer.close();
            } catch (Exception e) {
                System.out.println("Data Deleted.");
            }
        }
    }
}
