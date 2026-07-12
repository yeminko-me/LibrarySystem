package librarysystem.model;

import java.time.LocalDate;

public class BookManagement {
    private int bookId;
    private String bookName;
    private String authorName;
    private LocalDate publishDate;
    private int lendingFlag;
    private Integer lendingUserId;

    public BookManagement() {}

    public BookManagement(int bookId, String bookName, String authorName, LocalDate publishDate,
                int lendingFlag, Integer lendingUserId) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        this.publishDate = publishDate;
        this.lendingFlag = lendingFlag;
        this.lendingUserId = lendingUserId;
    }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public String getBookName() { return bookName; }
    public void setBookName(String bookName) { this.bookName = bookName; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }

    public LocalDate getPublishDate() { return publishDate; }
    public void setPublishDate(LocalDate publishDate) { this.publishDate = publishDate; }

    public int getLendingFlag() { return lendingFlag; }
    public void setLendingFlag(int lendingFlag) { this.lendingFlag = lendingFlag; }

    public Integer getLendingUserId() { return lendingUserId; }
    public void setLendingUserId(Integer lendingUserId) { this.lendingUserId = lendingUserId; }
}
