// Camila Awurakua Nelson
// 22433208
// Question 3: Polymorphism

public class Intern extends Employee {
    private static final double stipend = 1200;

    public Intern(String name, String staffId, double monthlySalary){
        super(name,staffId, monthlySalary);
    }

    @Override
    public String getRole(){
        return "Intern";
    }
}
