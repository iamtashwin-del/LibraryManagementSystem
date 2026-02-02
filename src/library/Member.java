package library;

public class Member {
    private int id;
    private String firstName;
    private String secondName;

    public Member(int id,String firstName,String secondName){
        this.id=id;
        this.firstName=firstName;
        this.secondName=secondName;
    }

    public void borrowBook(Book book){
        book.borrowBook();
    }

    public void returnBook(Book book){
        book.returnBook();
    }
}
