package LibraryManagementSystem;

public class book {
    int sNo;
    String bookName;
    String authorName;
    int bookQty;
    int bookQtyCopy;

    public book(int sNo,String bookName,String authorName, int bookQty,int bookQtyCopy){
        this.sNo=sNo;
        this.bookName=bookName;
        this.authorName=authorName;
        this.bookQty=bookQty;
        this.bookQtyCopy=bookQtyCopy;
    }
    
}
