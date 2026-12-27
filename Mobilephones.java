public class Mobilephones {
private String brand;
private  String model;
private  double Price;
private int Batterypercentage;
public void setbrand(String brand){
this.brand=brand;
}
public void setmodel(String model){
this.model=model;
}
public void setPrice(double price){
this.Price=price;
}
public void setbatterypercentage(int batterypercentage){
this.Batterypercentage=batterypercentage;
}
public String getbrand(){
return brand;
}
public String getmodel(){
return model;
}
public double getPrice(){
return Price;
}
public int getBatterypercentage(){
return  Batterypercentage;
}
public static void main(String[] args) {
    Mobilephones m=new Mobilephones();
    m.setbrand("xxx");
    m.setmodel("vivo");
    m.setPrice(25000);
    m.setbatterypercentage(100);
System.out.println(m.getbrand());
System.out.println(m.getmodel());
System.out.println(m.getPrice());
System.out.println(m.getBatterypercentage());
}

    
}
