package application;
public class Book extends Item {
  private String author;
  private String title;

  public Book(String bookAuthor, String bookTitle, int itemNum, int stockNum, int maxUnitNum) {
    super(itemNum, stockNum, maxUnitNum);
    this.author = bookAuthor;
    this.title = bookTitle;
  }

  public String getAuthor() {
    return this.author;
  }

  public String getTitle() {
    return this.title;
  }

  @Override
  public String toString() {
    return "book:\n" + 
    "Title - " + title + "\n" + 
    "Author - " + author + "\n" +
    "Item Number - " + itemNumber + "\n" +
    "Stock - " + stock + "\n" +
    "Maximum Stock - " + maxUnits + "\n\n";
  }
}