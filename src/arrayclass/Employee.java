
package arrayclass;

import java.util.ArrayList;

public class Employee {

    private String empname;
    private int empage;
    public Employee(String empname, int empage) {
        this.empname = empname;
        this.empage = empage;
    }
    public String getEmpname() {
        return empname;
    }
    public int getEmpage() {
        return empage;
    }
    public void setEmpname(String empname) {
        this.empname = empname;
    }

    public void setEmpage(int empage) {
        this.empage = empage;
    }

    public static void main(String[] args) {
        ArrayList<Employee> emp = new ArrayList<>();
        emp.add(new Employee("Arun", 22));
        emp.add(new Employee("Kumar", 23));
        System.out.println("Before Update:");
        System.out.println(emp.get(0).getEmpname());
        System.out.println(emp.get(0).getEmpage());
        emp.get(0).setEmpname("Mohan");
        emp.get(0).setEmpage(24);
        System.out.println("\nAfter Update:");
        System.out.println(emp.get(0).getEmpname());
        System.out.println(emp.get(0).getEmpage());
        System.out.println("\nDisplay All Employees:");
        for (Employee e : emp) {
            System.out.println(
                e.getEmpname() + " " + e.getEmpage()
            );
        }
    }
}
