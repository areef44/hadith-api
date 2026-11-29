package com.domain.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.web.multipart.MultipartFile;

import com.domain.models.entities.Book;

public class CSVHelper {

    private static final String TYPE = "text/csv";

    public static boolean hasCSVFormat(MultipartFile file) {
        if (file == null) {
            return false;
        }

        String contentType = file.getContentType();
        String filename = file.getOriginalFilename();
        return TYPE.equalsIgnoreCase(contentType)
                || "application/vnd.ms-excel".equalsIgnoreCase(contentType)
                || (filename != null && filename.toLowerCase().endsWith(".csv"));
    }

    public static List<Book> csvToBook(InputStream is) {
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .setIgnoreHeaderCase(true)
                .setTrim(true)
                .setIgnoreEmptyLines(true)
                .get();

        try (BufferedReader fileReader = new BufferedReader(new InputStreamReader(is, "UTF-8")); 
        CSVParser parser = CSVParser.builder().setReader(fileReader).setFormat(format).get()) {

            List<Book> books = new ArrayList<>();

            for (CSVRecord csvRecord : parser) {
                Book book = new Book();
                book.setId(Long.parseLong(csvRecord.get("Id")));
                book.setTitle(csvRecord.get("Title"));
                book.setDescription(csvRecord.get("Description"));
                book.setPrice(Double.parseDouble(csvRecord.get("Price")));
                books.add(book);
            }
            parser.close();
            return books;
        } catch (IOException ex) {
            throw new RuntimeException("fail to parse CSV file: " + ex.getMessage());
        }
    }
}
