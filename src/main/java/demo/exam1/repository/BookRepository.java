package demo.exam1.repository;

import demo.exam1.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    @Query("select b from Book b where b.title like %?1%")
    Book findByTitle(String title);

    @Query("select b from Book b where b.author like %?1%")
    Book findByAuthor(String author);
}
