package org.unifacisa.turma6.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.unifacisa.turma6.entity.Book;
import org.unifacisa.turma6.entity.User;
import org.unifacisa.turma6.entity.UserBook;
import org.unifacisa.turma6.entity.UserStatus;
import org.unifacisa.turma6.repository.BookRepository;
import org.unifacisa.turma6.repository.UserBookRepository;
import org.unifacisa.turma6.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LibraryServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private BookRepository bookRepository;

    @Mock
    private UserBookRepository userBookRepository;

    private LibraryService libraryService;

    @BeforeEach
    void setUp() {
        libraryService = new LibraryService(userRepository, bookRepository, userBookRepository);
    }

    @Test
    void shouldLoanBookAndSetUserPending() {
        User user = new User(1L, "Alice", UserStatus.REGULAR);
        Book book = new Book(1L, "Domain-Driven Design", 9780321125217L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(userBookRepository.save(any(UserBook.class))).thenAnswer(invocation -> invocation.getArgument(0));

        UserBook loan = libraryService.loanBook(1L, 1L);

        assertNotNull(loan.getCreatedAt());
        assertEquals(UserStatus.PENDING, user.getStatus());
        verify(userRepository).save(user);
        verify(userBookRepository).save(any(UserBook.class));
    }

    @Test
    void shouldRejectLoanWhenUserIsPending() {
        User user = new User(1L, "Bob", UserStatus.PENDING);
        Book book = new Book(1L, "Clean Code", 9780132350884L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        assertThrows(IllegalStateException.class, () -> libraryService.loanBook(1L, 1L));
    }

    @Test
    void shouldSetUserRegularAfterReturningLastBook() {
        User user = new User(2L, "Carla", UserStatus.PENDING);
        UserBook loan = new UserBook(10L, LocalDateTime.now().minusDays(10), new Book(3L, "Refactoring", 9780201485677L), user);

        when(userBookRepository.findById(10L)).thenReturn(Optional.of(loan));
        when(userBookRepository.countByUserId(2L)).thenReturn(0L);

        libraryService.returnBook(10L);

        assertEquals(UserStatus.REGULAR, user.getStatus());
        verify(userBookRepository).delete(loan);
        verify(userRepository).save(user);
    }

    @Test
    void shouldCheckInByRefreshingLoanDate() {
        User user = new User(3L, "Diego", UserStatus.PENDING);
        LocalDateTime oldDate = LocalDateTime.now().minusDays(31);
        UserBook loan = new UserBook(20L, oldDate, new Book(9L, "Spring in Action", 9781617297571L), user);

        when(userBookRepository.findById(20L)).thenReturn(Optional.of(loan));
        when(userBookRepository.save(any(UserBook.class))).thenAnswer(invocation -> invocation.getArgument(0));

        UserBook checkedIn = libraryService.checkIn(20L);

        assertNotNull(checkedIn.getCreatedAt());
        assertTrue(checkedIn.getCreatedAt().isAfter(oldDate));
        verify(userBookRepository).save(loan);
    }
}
