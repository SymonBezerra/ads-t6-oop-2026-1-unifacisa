package org.unifacisa.turma6.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.unifacisa.turma6.entity.Book;
import org.unifacisa.turma6.entity.User;
import org.unifacisa.turma6.entity.UserBook;
import org.unifacisa.turma6.entity.UserStatus;
import org.unifacisa.turma6.repository.BookRepository;
import org.unifacisa.turma6.repository.UserBookRepository;
import org.unifacisa.turma6.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LibraryService {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final UserBookRepository userBookRepository;

    public LibraryService(UserRepository userRepository, BookRepository bookRepository, UserBookRepository userBookRepository) {
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
        this.userBookRepository = userBookRepository;
    }

    public List<Book> findAllBooks() {
        return bookRepository.findAll();
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    public List<UserBook> findAllLoans() {
        return userBookRepository.findAllByOrderByCreatedAtDesc();
    }

    public Book createBook(String name, Long isbn) {
        Book book = new Book(null, name, isbn);
        return bookRepository.save(book);
    }

    public User createUser(String name) {
        User user = new User(null, name, UserStatus.REGULAR);
        return userRepository.save(user);
    }

    @Transactional
    public UserBook loanBook(Long userId, Long bookId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found"));

        if (user.getStatus() == UserStatus.PENDING) {
            throw new IllegalStateException("Pending users cannot take another book");
        }

        UserBook loan = new UserBook(null, LocalDateTime.now(), book, user);
        UserBook createdLoan = userBookRepository.save(loan);

        user.setStatus(UserStatus.PENDING);
        userRepository.save(user);

        return createdLoan;
    }

    @Transactional
    public void returnBook(Long loanId) {
        UserBook loan = userBookRepository.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Loan not found"));

        Long userId = loan.getUser().getId();
        userBookRepository.delete(loan);

        long pendingLoans = userBookRepository.countByUserId(userId);
        if (pendingLoans == 0L) {
            User user = loan.getUser();
            user.setStatus(UserStatus.REGULAR);
            userRepository.save(user);
        }
    }

    @Transactional
    public UserBook checkIn(Long loanId) {
        UserBook loan = userBookRepository.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Loan not found"));
        loan.setCreatedAt(LocalDateTime.now());
        return userBookRepository.save(loan);
    }
}
