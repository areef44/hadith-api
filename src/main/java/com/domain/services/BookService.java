package com.domain.services;

import java.io.IOException;
import java.util.List;

import org.hibernate.Filter;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.domain.models.entities.Book;
import com.domain.models.repos.BookRepo;
import com.domain.utils.CSVHelper;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Service 
@Transactional 
public class BookService {
    
    @Autowired 
    private EntityManager entityManager;

    @Autowired 
    private BookRepo bookRepo;

    public List<Book> save(MultipartFile file){
        try {
            List<Book> books = CSVHelper.csvToBook(file.getInputStream());
            return bookRepo.saveAll(books);
        } catch (IOException ex) {
            throw new RuntimeException("fail to store csv data: "+ ex.getMessage());
        }
    }

    public Iterable<Book> findAll(boolean isDeleted){
        Session session = entityManager.unwrap(Session.class);
        Filter filter = session.enableFilter("deletedBookFilter");
        filter.setParameter("isDeleted", isDeleted);
        Iterable<Book> book = bookRepo.findAll();
        session.disableFilter("deletedBookFilter");
        return book;
    }

    public List<Book> findAll(){
        return bookRepo.findAll();
    }

    public Book create(Book book){
        return bookRepo.save(book);
    }

    public void remove(Long id) {
        bookRepo.deleteById(id);
    }
}
