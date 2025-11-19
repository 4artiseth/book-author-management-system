-- Insert Authors
INSERT INTO authors (name, email, bio, nationality) VALUES
('J.K. Rowling', 'jk.rowling@example.com', 'British author best known for the Harry Potter series', 'British'),
('George R.R. Martin', 'george.martin@example.com', 'American novelist and short story writer in the fantasy genre', 'American'),
('Agatha Christie', 'agatha.christie@example.com', 'English writer known for detective novels', 'British'),
('Stephen King', 'stephen.king@example.com', 'American author of horror, supernatural fiction, and fantasy', 'American'),
('Dan Brown', 'dan.brown@example.com', 'American author best known for thriller novels', 'American'),
('Paulo Coelho', 'paulo.coelho@example.com', 'Brazilian lyricist and novelist', 'Brazilian'),
('Harper Lee', 'harper.lee@example.com', 'American novelist widely known for To Kill a Mockingbird', 'American'),
('Jane Austen', 'jane.austen@example.com', 'English novelist known for romantic fiction', 'British'),
('Mark Twain', 'mark.twain@example.com', 'American writer, humorist, and entrepreneur', 'American'),
('Gabriel García Márquez', 'gabriel.marquez@example.com', 'Colombian novelist and Nobel Prize winner', 'Colombian');

-- Insert Books
INSERT INTO books (title, isbn, publication_year, price, genre, author_id) VALUES
('Harry Potter and the Philosopher''s Stone', '978-0-7475-3269-9', 1997, 299.99, 'Fantasy', 1),
('Harry Potter and the Chamber of Secrets', '978-0-7475-3849-3', 1998, 299.99, 'Fantasy', 1),
('A Game of Thrones', '978-0-553-10354-0', 1996, 399.99, 'Fantasy', 2),
('A Clash of Kings', '978-0-553-10803-3', 1998, 399.99, 'Fantasy', 2),
('Murder on the Orient Express', '978-0-00-711931-9', 1934, 249.99, 'Mystery', 3),
('The Shining', '978-0-385-12167-5', 1977, 349.99, 'Horror', 4),
('The Da Vinci Code', '978-0-385-50420-1', 2003, 329.99, 'Thriller', 5),
('The Alchemist', '978-0-06-112241-5', 1988, 199.99, 'Fiction', 6),
('To Kill a Mockingbird', '978-0-06-112008-4', 1960, 279.99, 'Fiction', 7),
('Pride and Prejudice', '978-0-14-143951-8', 1813, 229.99, 'Romance', 8);
