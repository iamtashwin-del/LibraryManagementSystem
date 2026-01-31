package library;

public class Book {
    private int bookId;
    private String bookName;
    private String author;
    private int totalCopies;
    private int availableCopies;

    public Book(int bookId,String bookName,String author,int totalCopies){
        this.bookId=bookId;
        this.bookName=bookName;
        this.author=author;
        this.totalCopies=totalCopies;
        availableCopies=totalCopies;
    }

    private boolean isAvailable(){
        return availableCopies >0;
    }

    public void borrowBook(){
        if(isAvailable()){
            System.out.println("Enjoy your read");
            availableCopies--;
        }
        else{
            System.out.println("library.Book is not available");
        }
    }

    public void returnBook(){
        if (availableCopies < totalCopies) {
            availableCopies++;
            System.out.println("Thank you for returning");
        } else {
            System.out.println("All copies are already in the library");
        }
    }

    public void addCopies(int count){
        if(count<=0){
            System.out.println("Invalid input");
            return;
        }
        System.out.println(count+ " copies of "+bookName+" are added");
        totalCopies=totalCopies+count;
        availableCopies=availableCopies+count;
    }
}
