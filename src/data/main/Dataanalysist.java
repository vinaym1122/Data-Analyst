package data.main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

import data.utility.MathUtil;

public class Dataanalysist {

    public static void main(String[] args) {

    	String csvFile = "C:\\Users\\DELL\\OneDrive\\Desktop\\Java\\converted_file.csv";


        Map<String, List<Double>> salaryList = new HashMap<>();
        Map<String, Integer> employeeCount = new HashMap<>();

       
        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {

            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {

            
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                String[] values = line.split(",");

                if (values.length < 3) continue;

                String category = values[0].trim();
                String salaryStr = values[2].trim();

                double salary;
                try {
                    salary = Double.parseDouble(salaryStr);
                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid salary: " + salaryStr);
                    continue;
                }

                employeeCount.put(category,
                        employeeCount.getOrDefault(category, 0) + 1);

                salaryList
                        .computeIfAbsent(category, k -> new ArrayList<>())
                        .add(salary);
            }

        } catch (IOException e) {
            System.out.println("Error reading CSV file!");
            e.printStackTrace();
            return;
        }

     
        Scanner sc = new Scanner(System.in);

        System.out.println("--------- VVK SOFTWARE & SOLUTIONS ---------");
        System.out.println("1. Software Development");
        System.out.println("2. Testing");
        System.out.println("3. Cybersecurity");
        System.out.println("4. Cloud");
        System.out.println("5. Data");
        System.out.print("Enter your choice: ");

        int option = sc.nextInt();
        sc.close();

        String selectedCategory = null;

        switch (option) {
            case 1: selectedCategory = "Software Development"; break;
            case 2: selectedCategory = "Testing"; break;
            case 3: selectedCategory = "Cybersecurity"; break;
            case 4: selectedCategory = "Cloud"; break;
            case 5: selectedCategory = "Data"; break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        List<Double> slist = salaryList.getOrDefault(selectedCategory, new ArrayList<>());
        int count = employeeCount.getOrDefault(selectedCategory, 0);

        double[] arr = slist.stream().mapToDouble(d -> d).toArray();

        Map<String, Double> result = new HashMap<>();

        result.put("Employee Count", (double) count);
        result.put("Total Salary", MathUtil.sum(arr));
        result.put("Average Salary", MathUtil.mean(arr));
        result.put("Variance", MathUtil.variance(arr));

    
        System.out.println("\n----------- TEAM ANALYSIS REPORT -----------");
        System.out.println("Category: " + selectedCategory);

        result.forEach((k, v) ->
                System.out.printf("%s : %.2f\n", k, v));

        System.out.println("-------------------------------------------");
    }
}
