package LibraryManagementSystem;
import java.util.Scanner;;
public class Library {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        books bookObj = new books();
        students studentObj = new students();

        int choice;
        do {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Search by Serial Number");
            System.out.println("3. Search by Author");
            System.out.println("4. Show All Books");
            System.out.println("5. Register Student");
            System.out.println("6. Show All Students");
            System.out.println("7. Borrow Book");
            System.out.println("8. Return Book");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            choice =sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Serial No: ");
                    int sNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Book Name: ");
                    String bName = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String authName = sc.nextLine();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    book b=new book(sNo, bName, authName, qty, qty);
                    bookObj.addBook(b);
                    break;

                case 2:
                    bookObj.searchBySno();
                    break;

                case 3:
                    bookObj.searchByAuthor();
                    break;

                case 4:
                    bookObj.showAllBooks();
                    break;

                case 5:
                    System.out.print("Enter Student Name: ");
                    String sName = sc.nextLine();
                    System.out.print("Enter Reg No: ");
                    String regNum = sc.nextLine();
                    student s = new student(sName, regNum);
                    studentObj.addStudent(s);
                    break;

                case 6:
                     studentObj.showAllStudents();
                    break;

                case 7:
                    studentObj.borrowBook(bookObj);
                    break;

                case 8:
                    studentObj.returnBook(bookObj);
                    break;

                case 9:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 9);

        sc.close();
    }
}
//java LibraryManagementSystem.Library to run
    

