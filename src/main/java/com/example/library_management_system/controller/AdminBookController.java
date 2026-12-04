package com.example.library_management_system.controller;

import com.example.library_management_system.Exception.BookException;
import com.example.library_management_system.payload.dto.BookDTO;
import com.example.library_management_system.payload.response.ApiResponse;
import com.example.library_management_system.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/books")
public class AdminBookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<BookDTO> createBook(@Valid @RequestBody BookDTO dto) throws BookException {
        BookDTO createdBook = bookService.createBook(dto);
        return ResponseEntity.ok().body(createdBook);
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<BookDTO>> createBooksInBulk(@Valid @RequestBody List<BookDTO> dtos) throws BookException {
        List<BookDTO> createdBooks = bookService.createBooksInBulk(dtos);
        return ResponseEntity.ok().body(createdBooks);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDTO> updateBook(@PathVariable Long id,
                                              @RequestBody BookDTO dto) throws BookException {
        BookDTO bookDTO = bookService.updateBook(id, dto);
        return ResponseEntity.ok().body(bookDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteBook(@PathVariable Long id) throws BookException {
        bookService.deleteBook(id);
        return ResponseEntity.ok(new ApiResponse("Book deleted Successfully",true));
    }

    @GetMapping("/stats")
    public ResponseEntity<BookController.BookStatsResponse> getBookStats(){
        long totalActive = bookService.getTotalActiveBooks();
        long totalAvailable = bookService.getTotalAvailableBooks();

        return ResponseEntity.ok(new BookController.BookStatsResponse(totalActive, totalAvailable));
    }

}
