package com.xworkz.libraryapp.library;

import com.xworkz.libraryapp.book.BookDetails;
import com.xworkz.libraryapp.exception.*;

public class LibraryImpl implements Library {

    public LibraryImpl(int size){
        bookDetail = new BookDetails[size];
    }

    public BookDetails[] bookDetail;
    int index;
@Override
    public boolean addBook(BookDetails bookDetails){
        boolean isBookAdded = false;
        try {
            if (bookDetails != null) {
                bookDetail[index++] = bookDetails;
                isBookAdded = true;
            } else {
                BookNotAddedException bookNotAddedException = new BookNotAddedException("Invalid books");
                throw bookNotAddedException;
            }
        }catch (BookNotAddedException e){
            e.printStackTrace();
        }
        return isBookAdded;
    }
    @Override
    public boolean updateBookTitleByBookId(int bookId, String updateBookTitle){
        boolean bookTitleUpdate = false;
        try {
            for (BookDetails bookDetails : this.bookDetail) {
                if (bookDetails.getBookId() == bookId) {
                    bookDetails.setTitle(updateBookTitle);
                    System.out.println("Update book title");
                    bookTitleUpdate = true;
                }else{
                    BookTitleNotUpdateException bookTitleNotUpdateException = new BookTitleNotUpdateException("Book id is not found");
                    throw bookTitleNotUpdateException;
            }
            }
        }catch (BookTitleNotUpdateException e){
            e.printStackTrace();
        }
        return bookTitleUpdate;
    }
@Override
    public boolean updateAuthorNameByBookTitle(String title, String updateAuthorName){
        boolean authorNameUpdate = false;
        try {
            if (title != null) {
                for (BookDetails bookDetails : this.bookDetail) {
                    if (bookDetails.getTitle().equals(title)) {
                        bookDetails.setAuthor(updateAuthorName);
                        System.out.println("Author name Update");
                        authorNameUpdate = true;
                    } else {
                        throw new BookAuthorNotUpdateByTitleException("Author name not update with title");
                    }
                }
            }
        }catch (BookAuthorNotUpdateByTitleException e) {
            e.printStackTrace();
        }
        return authorNameUpdate;
    }
@Override
    public boolean updatePublisherByBookTitle(String title1, String newPublisher) {
        boolean isUpdated = false;
        try {
            for (BookDetails bookDetails : this.bookDetail) {
                if (bookDetails.getTitle().equals(title1)) {
                    bookDetails.setPublisher(newPublisher);
                    System.out.println("Publisher updated successfully");
                    isUpdated = true;
                } else {
                    throw new BookPublisherNotUpdateByTitleException("Book title is not found");
                }
            }
        }catch (BookPublisherNotUpdateByTitleException e){
            e.printStackTrace();
        }
        return isUpdated;
    }
@Override
    public boolean updatePriceByBookId(int bookId1, double newPrice) {
        boolean isUpdated = false;
        try {
            for (BookDetails bookDetails : this.bookDetail) {
                if (bookDetails.getBookId() == bookId1) {
                    bookDetails.setPrice(newPrice);
                    System.out.println("Price updated successfully");
                    isUpdated = true;
                } else {
                    throw new BookPriceNotUpdateByIdException("Book price is not update by book id");
                }
            }
        }catch (BookPriceNotUpdateByIdException e){
            e.printStackTrace();
        }
        return isUpdated;
    }
@Override
    public boolean updatePublicationYearByPublisher(String publisher , int newPublicationYear){
        boolean isUpdated = false;
     try {
         for (BookDetails bookDetails : this.bookDetail) {
             if (bookDetails.getPublisher().equals(publisher)) {
                 bookDetails.setPublicationYear(newPublicationYear);
                 System.out.println("Publication Year updated successfully");
                 isUpdated = true;
             } else {
                 throw new PublicationYearNotUpdateByPublisherException("Publisher is not found");
             }
         }
     }catch (PublicationYearNotUpdateByPublisherException e){
         e.printStackTrace();
     }
        return isUpdated;
    }
@Override
    public String getAuthorNameByBookId(int bookId){
        String authorName = null;
        try {
            if (bookId > 0)
                for (BookDetails bookDetails : this.bookDetail) {
                    if (bookDetails.getBookId() == bookId) {
                        return bookDetails.getAuthor();
                    }else{
                        throw new BookAuthorNotGetByBookIdException("Book author name is not found by book id");
                    }
                }
        }catch (BookAuthorNotGetByBookIdException e){
            e.printStackTrace();
        }
        return  authorName;
    }
@Override
    public String getBookPublisherByBookTitle(String title1){
        String publisher = null;
    try {
        if (title1 != null)
            for (BookDetails bookDetails : this.bookDetail) {
                if (bookDetails.getTitle().equals(title1)) {
                    return bookDetails.getPublisher();
                } else {
                    throw new BookPublisherNotGetTitleException("Book publisher in not found book title");
                }
            }
    }catch (BookPublisherNotGetTitleException e){
        e.printStackTrace();
    }
        return publisher;
    }
@Override
    public double getBookPriceByBookId(int bookId){
        double price = 0.0;
    try {
        if (bookId > 0)
            for (BookDetails bookDetails : this.bookDetail) {
                if (bookDetails.getBookId() == bookId) {
                    return bookDetails.getPrice();
                } else {
                    throw new BookPriceNotGetByBookIdException("Book price is not found book id");
                }
            }
        }catch (BookPriceNotGetByBookIdException e){
        e.printStackTrace();
    }
        return price;
    }
@Override
    public int getBookPagesByBookTitle(String title){
        int pages = 0;
    try {
        if (title != null)
            for (BookDetails bookDetails : this.bookDetail) {
                if (bookDetails.getTitle().equals(title)) {
                    return bookDetails.getPages();
                } else {
                    throw new BookPagesNotGetByBookTitleException("Book pages is not found book title");
                }
            }
        }catch (BookPagesNotGetByBookTitleException e){
        e.printStackTrace();
    }
        return pages;
    }
@Override
    public int getPublicationYearByBookPublisher(String publisher){
        int publicationYear = 0;
    try {
        if (publisher != null)
            for (BookDetails bookDetails : this.bookDetail) {
                if (bookDetails.getPublisher().equals(publisher)) {
                    return bookDetails.getPublicationYear();
                } else {
                    throw new BookPublicationYearNotGetByPublisherException("Book publication year is not found book publisher");
                }
            }
    }catch (BookPublicationYearNotGetByPublisherException e){
        e.printStackTrace();
    }
        return publicationYear;
    }
@Override
    public String getAuthorByBookTitle(String title2){
        String author = null;
    try {
        if (title2 != null)
            for (BookDetails bookDetails : this.bookDetail) {
                if (bookDetails.getTitle().equals(title2)) {
                    return bookDetails.getAuthor();
                } else {
                    throw new BookAuthorNotGetByBookTitleException("Book author name is not found book title");
                }
            }
    }catch (BookAuthorNotGetByBookTitleException e){
        e.printStackTrace();
    }
        return author;
    }
@Override
    public int getPublicationYearByAuthor(String author){
        int publicationYear = 0;
    try {
        if (author != null)
            for (BookDetails bookDetails : this.bookDetail) {
                if (bookDetails.getAuthor().equals(author)) {
                    return bookDetails.getPublicationYear();
                } else {
                    throw new BookPublicationYearNotGetByAuthorException("Book publisher year is not found book author");
                }
            }
    }catch (BookPublicationYearNotGetByAuthorException e){
        e.printStackTrace();
    }
        return publicationYear;
    }
    @Override
    public void getAllBooks() {
        System.out.println("List of books are: "+bookDetail.length);
        for (BookDetails bookDetails : bookDetail) {
            System.out.println("The book id: " + bookDetails.getBookId());
            System.out.println("Book title: "+bookDetails.getTitle());
            System.out.println("Book auther: "+bookDetails.getAuthor());
            System.out.println("Book publisher: "+bookDetails.getPublisher());
            System.out.println("Book price: "+bookDetails.getPrice());
            System.out.println("Book pages: "+bookDetails.getPages());
            System.out.println("Book publication year: "+bookDetails.getPublicationYear());
            System.out.println("");
        }
    }
}


/*BookDetails bookDetails;
    public boolean addBookDetails(BookDetails bookDetails){
        boolean isBookAdded = false;
        boolean isBookInfoValid = false;

        BookValidator bookValidator = new BookValidator();

        isBookInfoValid = bookValidator.validateBookInfo(bookDetails);

        if (isBookInfoValid){
            this.bookDetails = bookDetails;
            isBookAdded = true;
        }
        return isBookAdded;
    }
    public void getBookInfo(){
        System.out.println("Book id: "+bookDetails.getBookId());
        System.out.println("Book title: "+bookDetails.getTitle());
        System.out.println("Book auther: "+bookDetails.getAuther());
        System.out.println("Book publisher: "+bookDetails.getPublisher());
        System.out.println("Book price: "+bookDetails.getPrice());
        System.out.println("Book pages: "+bookDetails.getPages());
        System.out.println("Book publication year: "+bookDetails.getPublicationYear());
    }*/


