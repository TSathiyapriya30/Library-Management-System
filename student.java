package LibraryManagementSystem;

public class student {
    String studentName;
    String regNum;
    book borrrowedBook[]= new book[3];
    public int count=0;

    public student(String studentName,String regNum){
        this.studentName=studentName;
        this.regNum=regNum;
    }
}
