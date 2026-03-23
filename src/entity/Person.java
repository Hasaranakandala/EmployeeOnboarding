package entity;

public class Person {
    private String name;
    private int idCard;

    public Person(String name,int idCard){
        this.name=name;
        this.idCard=idCard;

    }
    protected String getName(){
        return  name;
    }
    protected int idCard(){
        return idCard;

    }

    @Override
   public String toString(){
return "The name : "+this.name+" \n"+"The id card : "+this.idCard;

   }
}
