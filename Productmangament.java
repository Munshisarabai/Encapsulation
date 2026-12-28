public class Productmangament {
String productname;
int price;
int Quantity;
public Productmangament(){

}
public void setproductname(String productname){
this.productname=productname;
}
public void setprice(int price){
this.price=price;
}
public void setQuantity(int quantity ){
this.Quantity=quantity;
}
public String getproductname(){
return productname;
}    
public int getprice(){
return  price;
}
public int getQuantity(){
return Quantity;
}
public static void main(String[] args) {
    Productmangament p=new Productmangament();
    p.setproductname("AC");
    p.setprice(90000);
    p.setQuantity(2);
System.out.println(p.getproductname());
System.out.println(p.getprice());
System.out.println(p.getQuantity());

}
}
