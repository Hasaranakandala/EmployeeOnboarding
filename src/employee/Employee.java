package employee;
import entity.Person;

public class Employee extends  Person {

    private String empId;
    private String position ;

    public Employee(String name,int idCard,String empId,String position){
        super(name,idCard);
        this.empId=empId;
        this.position=position;
    }

    protected  String getEmpId() {
        return empId;
    }

    protected  String getPosition() {
        return position;
    }
    @Override
    public String toString(){
       return  super.toString()+"\n"+
        "The empployee id : "+this.empId+"\n"+"The position : "+this.position;

    }
}
