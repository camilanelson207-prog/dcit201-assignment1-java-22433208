// Camila Awurakua Nelson
// 2243308
// Question 2: Polymorphism
public class CommissionEmployee extends Employee{
    private double salesTotal;
    private double comissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary, double salesTotal, double comissionRate){
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.comissionRate = comissionRate;
    }

    public double getSalesTotal(){
        return salesTotal;
    }

    @Override
    public double calculatePay(){
        return super.calculatePay() + salesTotal * comissionRate;
    }

    @Override
    public String getRole(){
        return "Commission";
    }
}
