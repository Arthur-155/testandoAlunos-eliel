package com.crud.demo.book.bookmain;

import com.crud.demo.book.BookDTO;
import com.crud.demo.book.BookModel;
import com.crud.demo.book.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;


    @GetMapping
    public ResponseEntity<List<BookDTO.BookResponseDTO>> listarLivros(){
       var list = bookService.findAll()
               .stream().map(BookDTO.BookResponseDTO::from).toList();
        return ResponseEntity.ok(list);
    }

    @PostMapping
    public ResponseEntity<BookModel> criarLivro(@RequestBody BookDTO bookDTO){
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(bookDTO.getId()).toUri();
        BookModel response = bookService.criarLivro(bookDTO.transformaParaObjeto());
        return ResponseEntity.created(uri).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarLivro(@PathVariable Long id){
        bookService.deletarLivro(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookModel> update(@PathVariable Long id, @RequestBody BookModel bookModel){
         BookModel response  = bookService.update(id, bookModel);
        return ResponseEntity.ok().body(response);
    }

}
