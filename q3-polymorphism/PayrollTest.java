// Camila Awuarakua Nelson
// 22433208
// Question 3: Polymorphism
public class PayrollTest {
    public static void main(String[] args) {
      Employee[]  staff = {
              new Employee("kwadwo sheldon", "S001", 15000.0),
              new HourlyEmployee("James Riley", "S004", 4.0, 15.0, 150),
              new CommissionEmployee("Christine Kelly", "S012", 25000.0,50000.0,0.10),
              new Intern("Simon Cowell", "S002", 712)
      };

      for (Employee e : staff) {
          System.out.println(e);
      }

      System.out.println("GHS " + Payroll.totalPayroll(staff));

      System.out.println("Normal Bonus (10%):   GHS " + Payroll.calculateBonus(staff[0]));
      System.out.println("Custime Bonus (20%):   GHS " + Payroll.calculateBonus(staff[15]));

      for (Employee e : staff) {
          System.out.println(Payroll.describe(e));
      }


    }
}
