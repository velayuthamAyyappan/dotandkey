package com.sap.dotandkey.Sneha;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitioningExample {
    public static void main(String[] args) {

        List<Employee> emp = List.of(
                new Employee(25,"Sneha",35000.99,"IT"),
                new Employee(27,"Prashanth",85000.89,"Engineer"),
                new Employee(24,"Hari",27000.77,"IT"),
                new Employee(23,"Jeni",19000.34,"Admin")
        );

        Map<Boolean, List<Employee>> resultList = emp.stream().collect(Collectors.partitioningBy(e-> e.getSalary() >25000));

        System.out.println(resultList);
    }
}
