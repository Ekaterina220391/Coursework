public class EmployeeBook {
    private Employee[] employees = new Employee[10];

    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return false;
            }
        }
        return false;
    }
    public Employee getEmployeeById(int id) {
        for (Employee e : employees) {
            if (e == null) break;
            if (e.getId() == id) return e;
        }
        return null;
    }

    public void printAllEmployees() {
        for (Employee e : employees) {
            if (e != null) {
                System.out.println(e.toString());
            }
        }
    }

    public double getAverageSalary() {
        double sum = 0;
        int count = 0;
        for (Employee e : employees) {
            if (e == null) {
                break;
            }
            sum += e.getSalary();
            count++;
        }
        return count == 0 ? 0 : sum / count;
    }

    public void printTaxes(String taxType) {
        for (Employee e : employees) {
            if (e == null) {
                break;
            }
            double salary = e.getSalary();
            double tax = 0.0;

            switch (taxType) {
                case "PROPORTIONAL":
                    tax = salary * 0.13;
                    break;
                case "PROGRESSIVE":
                    if (salary <= 150) {
                        tax = salary * 0.13;
                    } else if (salary <= 350) {
                        tax = salary * 0.17;
                    } else {
                        tax = salary * 0.21;
                    }
                    break;
                default:
                    System.out.println("Неизвестная схема: " + taxType);
                    continue;
            }

        System.out.println(e.getName() + ": зарплата=" + salary + ", налог=" + tax);
    }
}

        public void indexSalaryByDepartment ( int department, double percent){
            for (Employee e : employees) {
                if (e == null) {
                    break;
                }
                if (e.getDepartment() != department) {
                    continue;
                }

                double newSalary = e.getSalary() * (1 + percent / 100.0);
                e.setSalary(newSalary);
            }
        }

        public void findFirstEmployeeByDepartmentAndSalary ( int department, double minSalary){
            for (int i = 0; i < employees.length; i++) {
                Employee e = employees[i];
                if (e == null) {
                    break;
                }
                if (e.getDepartment() == department && e.getSalary() > minSalary) {
                    System.out.println("Найден сотрудник под номером " + i + ":");
                    e.printShortInfo();
                    break;
                }
            }
        }
        public void printFirstEmployeesLessWage ( double wage, int employeeNumber){
            int i = 0;
            int found = 0;

            while (i < employees.length && found < employeeNumber) {
                Employee e = employees[i];
                if (e == null) {
                    break;
                }
                if (e.getSalary() < wage) {
                    e.printShortInfo();
                    found++;
                }
                i++;
            }
        }
        public boolean hasEmployee (Employee target){
            for (Employee e : employees) {
                if (e == null) {
                    break;
                }
                if (e.equals(target)) {
                    return true;
                }
            }
            return false;
        }

}



