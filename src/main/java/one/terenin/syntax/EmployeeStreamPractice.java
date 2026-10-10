package one.terenin.syntax;

import java.time.LocalDate;
import java.util.*;

public class EmployeeStreamPractice {

    public record Project(String name, String client) {}

    public record Employee(
            Long id,
            String name,
            String department,
            double salary,
            boolean isActive,
            LocalDate hireDate,
            List<Project> projects
    ) {}

    public static void main(String[] args) {
        List<Employee> employees = getSampleEmployees();

        List<Employee> activeEmployeesImperative = new ArrayList<>();
        for (Employee e : employees) {
            if (e.isActive()) {
                activeEmployeesImperative.add(e);
            }
        }

        // functional solution


        List<Double> salariesImperative = new ArrayList<>();
        for (Employee e : employees) {
            salariesImperative.add(e.salary());
        }

        // functional solution

        Set<Project> uniqueProjectsImperative = new HashSet<>();
        for (Employee e : employees) {
            uniqueProjectsImperative.addAll(e.projects());
        }

        // functional solution

        List<Employee> sortedByHireDateImperative = new ArrayList<>(employees);
        sortedByHireDateImperative.sort(Comparator.comparing(Employee::hireDate));

        // functional solution

        List<Employee> sortedBySalary = new ArrayList<>(employees);
        sortedBySalary.sort((e1, e2) -> Double.compare(e2.salary(), e1.salary()));

        // functional solution

        List<Employee> top2To4Imperative = new ArrayList<>();
        if (sortedBySalary.size() > 1) {
            for (int i = 1; i < Math.min(4, sortedBySalary.size()); i++) {
                top2To4Imperative.add(sortedBySalary.get(i));
            }
        }

// functional solution

        Employee firstItEmployeeImperative = null;
        for (Employee e : employees) {
            if ("IT".equals(e.department()) && e.isActive()) {
                firstItEmployeeImperative = e;
                break;
            }
        }

        // functional solution

//////////////////////////////////// -------------------------------- no needed
        boolean allEarnMoreThan30kImperative = true;
        for (Employee e : employees) {
            if (e.salary() <= 30000) {
                allEarnMoreThan30kImperative = false;
                break;
            }
        }


        long countHiredAfter2022Imperative = 0;
        for (Employee e : employees) {
            if (e.hireDate().getYear() >= 2023) {
                countHiredAfter2022Imperative++;
            }
        }


        Employee highestPaidImperative = employees.isEmpty() ? null : employees.get(0);
        for (Employee e : employees) {
            if (e.salary() > highestPaidImperative.salary()) {
                highestPaidImperative = e;
            }
        }


        double totalItSalaryImperative = 0.0;
        for (Employee e : employees) {
            if ("IT".equals(e.department()) && e.isActive()) {
                totalItSalaryImperative += e.salary();
            }
        }
    }

    private static List<Employee> getSampleEmployees() {
        Project p1 = new Project("Мобильное приложение", "Сбер");
        Project p2 = new Project("CRM система", "Газпром");
        Project p3 = new Project("Редизайн сайта", "Яндекс");
        Project p4 = new Project("Аналитика данных", "ВТБ");

        return List.of(
                new Employee(1L, "Алексей", "IT", 120000, true, LocalDate.of(2021, 5, 10), List.of(p1, p2)),
                new Employee(2L, "Мария", "HR", 65000, true, LocalDate.of(2020, 3, 15), List.of()),
                new Employee(3L, "Дмитрий", "IT", 150000, true, LocalDate.of(2023, 1, 20), List.of(p2, p4)),
                new Employee(4L, "Елена", "Marketing", 80000, false, LocalDate.of(2022, 11, 1), List.of(p3)),
                new Employee(5L, "Игорь", "IT", 95000, false, LocalDate.of(2023, 8, 12), List.of(p1)),
                new Employee(6L, "Ольга", "Finance", 110000, true, LocalDate.of(2019, 9, 1), List.of(p4))
        );
    }
}