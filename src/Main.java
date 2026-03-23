import salary.Salary;
import entity.Person;
import employee.Employee;

public class Main {
    public static void main(String[] args) {

        System.out.println("PERSON DETAILS ");
        System.out.println("__________________");
        Person person= new Person("hasara nakandala",122);
        System.out.println(person.toString());
        System.out.println();
        System.out.println("EMPLOYEE DETAILS");
        System.out.println("__________________");
        Employee employee= new Employee("hasara nakandala",123,"SE-2023-002","ML Engineer");
        System.out.println(employee.toString());
        System.out.println();
        Salary salary= new Salary("hasara nakandala ",122,"SE-2023-002","ML engineer",10000f);
        System.out.println(salary.toString());
        System.out.println(salary.calculateBonus(20f));
        System.out.println(salary.calculateBonus(20,2000));
        System.out.println(salary.calculateBonus(5000));

        
    }
}