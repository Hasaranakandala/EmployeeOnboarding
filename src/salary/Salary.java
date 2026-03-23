package salary;
import employee.Employee;

public class Salary extends  Employee{

    private float payment;

public  Salary(String name,int idCard,String empId,String position,float payment){
    super(name,idCard,empId,position);
    this.payment=payment;
}
public float getPayment(){
    return payment;

}
@Override
    public String toString(){
    return  super.toString()+"\n"+
     "The payment : "+this.payment;



}
 public    float calculateBonus(float percentage){
        return (payment*percentage)/100;
    }
 public float calculateBonus(float percentage,float allowance){
    return (payment*percentage)/100+allowance;}
public float calculateBonus(int fixedAmount){
    return fixedAmount;
}

}
