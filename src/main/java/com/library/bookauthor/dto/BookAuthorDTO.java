package com.library.bookauthor.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookAuthorDTO {
    private Long bookId;
    private String bookTitle;
    private String isbn;
    private Integer publicationYear;
    private Double price;
    private String genre;
    private Long authorId;
    private String authorName;
    private String authorEmail;
    private String authorNationality;
}
