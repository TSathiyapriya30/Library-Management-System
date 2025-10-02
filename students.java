package LibraryManagementSystem;
import java.util.Scanner;

public class students {
    student[] theStudents=new student[50];
    public int count;

    Scanner sc=new Scanner(System.in);
    public void addStudent(student s){
        for (int i = 0; i < count; i++) {
            if(s.regNum.equalsIgnoreCase(theStudents[i].regNum)){
                System.out.println("Student already exist");
                return;
            }
        }
        if(count<50){
            theStudents[count]=s;
            count++;
        }
    }
    public void showAllStudents(){
        System.out.println("Student List");
        for(int i=0;i<count;i++){
            System.out.println("Name:"+theStudents[i].studentName);
            System.out.println("Reg No:"+theStudents[i].regNum);
            System.out.println("------------------");
        }
    }
    public void borrowBook(books bookObj){
        System.out.println("Reg no:");
        String regNum=sc.nextLine();

        for(int i=0;i<count;i++){
            if(regNum.equalsIgnoreCase(theStudents[i].regNum)){
                if(theStudents[i].count==3){
                    System.out.println("Student cannot borrow more than 3 books");
                    return;
                }
                bookObj.showAllBooks();
                System.out.println("Enter Serial number of the book:");
                int sNo=sc.nextInt();

                for(int j=0;j<bookObj.count;j++){
                    if(sNo==bookObj.theBooks[j].sNo){
                        if(bookObj.theBooks[j].bookQtyCopy>0){
                            bookObj.theBooks[j].bookQtyCopy--;
                            theStudents[i].borrrowedBook[theStudents[i].count]= bookObj.theBooks[j]; 
                            theStudents[i].count++;
                            System.out.println("Book Borrowed ");
                            return;
                        }else{
                            System.out.println("no copies available");
                            return;
                        }
                    }

                }
            }
        }
        System.out.println("Student not found");
    }
    public void returnBook(books bookObj){
        System.out.println("Enter reg no:");
        String regNum = sc.nextLine();
         for (int i = 0; i < count; i++) {
            if (regNum.equalsIgnoreCase(theStudents[i].regNum)) {
                System.out.print("Enter Serial No of Book: ");
                int sNo = sc.nextInt();

                for (int j = 0; j < theStudents[i].count; j++) {
                    if (sNo == theStudents[i].borrrowedBook[j].sNo) {
                        bookObj.theBooks[j].bookQtyCopy++;
                        theStudents[i].borrrowedBook[j] = null;
                        System.out.println("Book returned successfully.");
                        return;
                    }
                }
            }
        }

        System.out.println("Student not found");
    }
    
}
