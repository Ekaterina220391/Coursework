import java.util.Objects;

public class Employee {
    private String name;
    private int department;
    private int salary;
    private static int nextId = 1;   // статический счетчик
    private int id;

    public Employee(String name, int department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.id = nextId++;
    }

    public String getName() {
        return this.name;
    }

    public int getDepartament() {
        return this.department;
    }

    public int getSalary() {
        return this.salary;
    }

    public int getId() {
        return id;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
    public static int getNextId() {
        return nextId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Employee person = (Employee) o;
        return salary == person.salary && Objects.equals(name, person.name);
    }
    @Override
    public String toString() {
        return " ФИО " + this.name + ", Отдел " + this.department+ ", Зарплата"+ this.salary;
        // this указывает на объект нашего класса
    }
    public void printShortInfo(){
        System.out.println ("Employee{name='" + name + "', salary=" + salary + "}");
    }

    public int getDepartment() {
        return department;
    }
}



