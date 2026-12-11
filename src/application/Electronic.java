package application;
public class Electronic extends Item {
  private String productName;
  private String manufacturer;

  public Electronic(String elecProductName, String elecManufactuer, int itemNum, int stockNum, int maxUnitNum) {
    super(itemNum, stockNum, maxUnitNum);
    this.productName = elecProductName;
    this.manufacturer = elecManufactuer;
  }

  public String getProductName() {
    return this.productName;
  }

  public String getManufacturer() {
    return this.manufacturer;
  }

  @Override
  public String toString() {
    return super.toString() + ", productName = " + productName + ", manufacturer = " + manufacturer;
  }
}