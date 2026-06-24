package model;
public class Medicine {
    private int id; private String name,manufacturer,category,expiryDate; private double price; private int quantity;
    public Medicine(){}
    public Medicine(String name,String manufacturer,String category,double price,int quantity,String expiryDate){this.name=name;this.manufacturer=manufacturer;this.category=category;this.price=price;this.quantity=quantity;this.expiryDate=expiryDate;}
    public int getId(){return id;} public void setId(int i){this.id=i;}
    public String getName(){return name;} public void setName(String n){this.name=n;}
    public String getManufacturer(){return manufacturer;} public void setManufacturer(String m){this.manufacturer=m;}
    public String getCategory(){return category;} public void setCategory(String c){this.category=c;}
    public double getPrice(){return price;} public void setPrice(double p){this.price=p;}
    public int getQuantity(){return quantity;} public void setQuantity(int q){this.quantity=q;}
    public String getExpiryDate(){return expiryDate;} public void setExpiryDate(String e){this.expiryDate=e;}
}
