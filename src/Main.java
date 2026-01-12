//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        for (int i = 1; i <= 11; i++) {
            Employee e = new Employee("Сотр" + i, i % 5 + 1, 50 + i * 30);
            boolean added = book.addEmployee(e);
            System.out.println("Добавлен сотрудник " + i + ": " + added);
        }


     System.out.println("\n=== Все сотрудники ===");
        book.printAllEmployees();

        System.out.println("\n=== Средняя зарплата: " + book.getAverageSalary());

        System.out.println("\n=== Налоги PROPORTIONAL ===");
        book.printTaxes("PROPORTIONAL");

        System.out.println("\n=== Налоги PROGRESSIVE ===");
        book.printTaxes("PROGRESSIVE");

        System.out.println("\n=== Индексация отдела 1 на 20% ===");
        book.indexSalaryByDepartment(1, 20);

        System.out.println("\n=== Первый сотрудник отдела 1 с зарплатой > 100 ===");
        book.findFirstEmployeeByDepartmentAndSalary(1, 100);

        System.out.println("\n=== Первые 3 сотрудника с зарплатой < 200 ===");
        book.printFirstEmployeesLessWage(200, 3);

    Employee test = new Employee("Test", 1, 110);
        System.out.println("Есть сотрудник с зарплатой 110: " + book.hasEmployee(test));

    Employee found = book.getEmployeeById(5);
        if (found != null){
        System.out.

println("\n=== Сотрудник с id=5 ===");
        System.out.println(found);
    }
            }
            }







