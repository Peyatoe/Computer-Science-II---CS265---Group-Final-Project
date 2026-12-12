package application;
public abstract class Item implements Restockable{
  // Attributes
  protected int itemNumber;
  protected int stock;
  protected int maxUnits;


  // Behaviors
  protected Item(int pitemNumber, int pstock, int pmaxUnits) {
    this.itemNumber = pitemNumber;
    this.stock = pstock;
    this.maxUnits = pmaxUnits;
  }
  
  public int getItemNumber(){
    return this.itemNumber;
  }

    public int getStock(){
    return this.stock;
  }

    public int getMaxUnits(){
    return this.maxUnits;
  }

    public void restock(){
    stock = maxUnits;
  }
  @Override
  public String toString(){
    return "Item Number: " + itemNumber
        + "\nStock - " + stock
        + "\nMax Units - " + maxUnits + "\n\n";
  }
}