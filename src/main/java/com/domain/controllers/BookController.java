package com.domain.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.domain.dto.ResponseData;
import com.domain.models.entities.Book;
import com.domain.services.BookService;
import com.domain.utils.CSVHelper;

@RestController 
@RequestMapping("/api/v1/books")
public class BookController {
    @Autowired 
    private BookService bookService;

    @GetMapping 
    public ResponseEntity<?> findAllBook(){
        ResponseData response = new ResponseData();
        try {
            List<Book> books = bookService.findAll();
            response.setStatus(true);
            response.getMessages().add("Get all books");
            response.setPayload(books);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.setStatus(false);
            response.getMessages().add("Could not get books:"+ e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file){
        ResponseData response = new ResponseData();

        if(!CSVHelper.hasCSVFormat(file)){
             response.setStatus(false);
            response.getMessages().add("Please upload a csv file");
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(response);
        }
        try {
            List<Book> books = bookService.save(file);
            response.setStatus(true);
            response.getMessages().add("Uploaded the successfully:"+ file.getOriginalFilename());
            response.setPayload(books);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.setStatus(false);
            response.getMessages().add("Could not upload the file "+ file.getOriginalFilename());
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(response);
        }
    }

    @PostMapping
    public Book createOne(@RequestBody Book book){
        return bookService.create(book);
    }

    @DeleteMapping("/{id}")
    public void removeOne(@PathVariable("id") Long id){
        bookService.remove(id);
    }

    @GetMapping("/by-deleted")
    public Iterable<Book> findAll(@RequestParam(value="isDeleted", required = false, defaultValue = "false") boolean isDeleted){
        return bookService.findAll(isDeleted);
    }
}
