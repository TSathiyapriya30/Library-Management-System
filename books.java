package LibraryManagementSystem;
import java.util.Scanner;

public class books {
    book[] theBooks=new book[50];
    public int count;
    Scanner sc=new Scanner(System.in);

    public int compareBookObjects(book b1, book b2) {
        if (b1.bookName.equalsIgnoreCase(b2.bookName)) {
            System.out.println("Book with this name already exists.");
            return 0;
        }
        if(b1.sNo==b2.sNo){
            System.out.println("Book with this serial number already existe");
            return 0;
        }
        return 1;
    }
    public void addBook(book b){
        for(int i=0;i<count;i++){
            if(this.compareBookObjects(b,this.theBooks[i])==0)
            return;
        }
        if(count<50){
            theBooks[count]=b;
            count++;
        }
        else{
            System.out.println("No space to add more books");
        }
    }
    public void searchBySno(){
        System.out.println("Enter the Serial No. Of book:");
        int sNo=sc.nextInt();
        for(int i=0;i< count;i++){
            if(sNo==theBooks[i].sNo){
                System.out.println("Book Found");
                System.out.println("s.no:"+ theBooks[i].sNo);
                System.out.println("Name:"+theBooks[i].bookName);
                System.out.println("Author:"+theBooks[i].authorName);
                System.out.println("Toatl Quantity:"+theBooks[i].bookQty);
                System.out.println("Available Quantity:"+theBooks[i].bookQtyCopy);
                return;
            }
           
        }
         System.out.println("No Book with Serial No"+sNo+"found");
    }
    public void searchByAuthor(){
        System.out.println("Enter Author name:");
        String author=sc.nextLine();
        int flag=0;
        for(int i=0;i<count;i++){
            if(author.equalsIgnoreCase(theBooks[i].authorName)){
                 System.out.println("Book Found");
                System.out.println("s.no:"+ theBooks[i].sNo);
                System.out.println("Name:"+theBooks[i].bookName);
                System.out.println("Toatl Quantity:"+theBooks[i].bookQty);
                System.out.println("Available Quantity:"+theBooks[i].bookQtyCopy);
                flag++;

            }
        }
        if(flag==0){
            System.out.println("No book found");
        }
    }
    public void showAllBooks(){
        System.out.println("BOOK LIST");
        for(int i=0;i<count;i++){
             System.out.println("Book Found");
                System.out.println("s.no:"+ theBooks[i].sNo);
                System.out.println("Name:"+theBooks[i].bookName);
                System.out.println("Author:"+theBooks[i].authorName);
                System.out.println("Toatl Quantity:"+theBooks[i].bookQty);
                System.out.println("Available Quantity:"+theBooks[i].bookQtyCopy);
                System.out.println("-------------------------");
        }
    }
    public void upgradeBookQty(){
        System.out.println("Enter Serial number of the book");
        int sNo=sc.nextInt();
        for(int i=0;i<count;i++){
            if(sNo==theBooks[i].sNo){
                System.out.println("Enter the additional numberr of books:");
                int addQty=sc.nextInt();
                theBooks[i].bookQty+=addQty;
                theBooks[i].bookQtyCopy+=addQty;
                return;
            }
        }
    }
    public void checkOutBook(){
        System.out.println("Enter the S.NO of book to be checked out:");
        int sNo=sc.nextInt();
        for(int i=0;i<count;i++){
            if(sNo==theBooks[i].sNo){
                if(theBooks[i].bookQtyCopy>0){
                    theBooks[i].bookQtyCopy--;
                    System.out.println("Book checked out");
                } else{
                    System.out.println("No copies available");
                }
                return;
            }
        }
        System.out.println("book not found");
    }
    public void checkInBook(){
        System.out.println("Enter the S.No of the book to check in");
        int sNo=sc.nextInt();
        for(int i=0;i<count;i++){
            if(sNo==theBooks[i].sNo){
                theBooks[i].bookQtyCopy++;
                System.out.println("Book checked in successfully");
                return;
            }
        }
        System.out.println("Book not found");
    }   
}
