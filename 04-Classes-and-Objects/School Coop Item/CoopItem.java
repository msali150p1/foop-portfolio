public class CoopItem{
    
    private String item;
    private double price;
    private int stock;
    
    public CoopItem(String item, double price, int stock){
        
        
        this.item = item;
        this.price = price;
        this.stock = stock;
        
    }
    
    public String getItem(){
        
        return item;
        
    }
    
     public double getPrice(){
        
        return price;
        
    }
    
     public int getStock(){
        
        return stock;
        
    }
    
    public void setPrice(double price){
        if (price > 0){
            this.price = price;
        }
    }
    
    
    public void showInfo(){
      System.out.println("Item: " + item);
      System.out.printf("Price: P%.2f%n", price);
      System.out.println("Stock: " + stock);
      
    }
}