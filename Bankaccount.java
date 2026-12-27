public class Bankaccount {
private String Accountholder;
private double initialbalance;
private double deposite;

public void setAccountholder(String Accountholder){
this.Accountholder=Accountholder;
}
public void setinitialbalance(double initialbalance){
this.initialbalance=initialbalance;
}
public void setdeposite(double deposite){
this.deposite=deposite;
}
public  String getAccountholder(){
return Accountholder;
}
public double getinitialbalance(){
return initialbalance;
}
public double getdeposite(){
return deposite;
}
public static void main(String[] args) {
    Bankaccount b=new Bankaccount();
    b.setAccountholder("sara");
    b.setinitialbalance(3000);
    b.setdeposite(1000);
    System.out.println(b.getAccountholder());
    System.out.println(b.getinitialbalance());
    System.out.println(b.getdeposite());
}

    
}
