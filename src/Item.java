public abstract class Item implements Restockable{
  // Attributes
  protected int itemNumber;
  protected int Stock;
  protected int maxUnits;


  // Behaviors
  public int getItemNumber(){
    return this.itemNumber;
  }

    public int getStock(){
    return this.Stock;
  }

    public int getMaxUnits(){
    return this.maxUnits;
  }

    public void Restock(){
    Stock = maxUnits;
  }
  @Override
  public String toString(){
    return "itemNumber = " + itemNumber
        + ", stock = " + Stock
        + ", maxUnits = " + maxUnits + "}";
  }
}