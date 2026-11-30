import java.util.ArrayList;
import java.util.List;

class Author {
    private String name;
    private String expertise;

    public Author(String name, String expertise) {
        this.name = name;
        this.expertise = expertise;
    }

    public String getName() {
        return name;
    }

    public String getExpertise() {
        return expertise;
    }

    public void displayAuthor() {
        System.out.println("Penulis       : " + name);
        System.out.println("Keahlian      : " + expertise);
    }
}

class Book {
    private String bookCode;
    private String title;
    private int year;
    private List<Author> authors;

    public Book(String bookCode, String title,
                int year, List<Author> authors) {
        this.bookCode = bookCode;
        this.title = title;
        this.year = year;
        this.authors = authors;
    }

    public String getBookCode() {
        return bookCode;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public List<Author> getAuthors() {
        return authors;
    }

    public void displayBook() {
        System.out.println("Kode Buku     : " + bookCode);
        System.out.println("Judul Buku    : " + title);
        System.out.println("Tahun Terbit  : " + year);

        for (Author author : authors) {
            author.displayAuthor();
        }
    }
}

class Category {
    private String categoryName;
    private List<Book> books;

    public Category(String categoryName) {
        this.categoryName = categoryName;
        this.books = new ArrayList<>();
    }

    public String getCategoryName() {
        return categoryName;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void displayCategory() {
        System.out.println("\n==================================");
        System.out.println("KATEGORI: " + categoryName);
        System.out.println("Jumlah Buku: " + books.size());
        System.out.println("==================================");

        for (int i = 0; i < books.size(); i++) {
            System.out.println("\nBuku ke-" + (i + 1));
            books.get(i).displayBook();
            System.out.println("----------------------------------");
        }
    }
}

public class Modul6 {

    public static Category createCategory(
        String categoryName,
        String[] titles,
        String author1Name,
        String author1Expertise,
        String author2Name,
        String author2Expertise,
        int startCode
    ) {

        Category category = new Category(categoryName);

        Author author1 = new Author(
            author1Name, author1Expertise);

        Author author2 = new Author(
            author2Name, author2Expertise);

        for (int i = 0; i < titles.length; i++) {

            List<Author> authors = new ArrayList<>();

            if (i % 2 == 0) {
                authors.add(author1);
            } else {
                authors.add(author2);
            }

            Book book = new Book(
                "BK" + (startCode + i),
                titles[i],
                2020 + i,
                authors
            );

            category.addBook(book);
        }

        return category;
    }

    public static void main(String[] args) {
        List<Category> categories = new ArrayList<>();

        categories.add(createCategory(
            "Teknologi",
            new String[] {
                "Dasar Pemrograman Java",
                "Pengenalan Kecerdasan Buatan",
                "Sistem Informasi Modern",
                "Jaringan Komputer",
                "Pengembangan Aplikasi Digital"
            },
            "Rizky Pratama", "Pemrograman",
            "Dimas Saputra", "Teknologi Informasi",
            1
        ));

        categories.add(createCategory(
            "Filsafat",
            new String[] {
                "Pengantar Ilmu Filsafat",
                "Filsafat Kehidupan",
                "Pemikiran Kritis",
                "Sejarah Pemikiran Manusia",
                "Logika dan Penalaran"
            },
            "Ahmad Wijaya", "Filsafat",
            "Budi Santoso", "Logika",
            6
        ));

        categories.add(createCategory(
            "Sejarah",
            new String[] {
                "Sejarah Indonesia",
                "Peradaban Dunia",
                "Sejarah Kerajaan Nusantara",
                "Perjuangan Kemerdekaan",
                "Sejarah Perkembangan Manusia"
            },
            "Agus Setiawan", "Sejarah Indonesia",
            "Rina Marlina", "Sejarah Dunia",
            11
        ));

        categories.add(createCategory(
            "Agama",
            new String[] {
                "Pengantar Studi Agama",
                "Nilai Moral dan Kehidupan",
                "Pendidikan Akhlak",
                "Sejarah Peradaban Islam",
                "Etika dalam Kehidupan"
            },
            "Muhammad Fajar", "Studi Agama",
            "Nur Aisyah", "Pendidikan Agama",
            16
        ));

        categories.add(createCategory(
            "Psikologi",
            new String[] {
                "Pengantar Psikologi",
                "Psikologi Perkembangan",
                "Kecerdasan Emosional",
                "Psikologi Kepribadian",
                "Memahami Perilaku Manusia"
            },
            "Siti Rahmawati", "Psikologi",
            "Dewi Anggraini", "Psikologi Perkembangan",
            21
        ));

        categories.add(createCategory(
            "Politik",
            new String[] {
                "Pengantar Ilmu Politik",
                "Sistem Pemerintahan",
                "Demokrasi dan Masyarakat",
                "Kebijakan Publik",
                "Politik dan Kekuasaan"
            },
            "Arif Nugroho", "Ilmu Politik",
            "Fajar Hidayat", "Kebijakan Publik",
            26
        ));

        categories.add(createCategory(
            "Fiksi",
            new String[] {
                "Petualangan di Negeri Awan",
                "Rahasia Hutan Senja",
                "Kisah di Balik Jendela",
                "Perjalanan Menuju Bintang",
                "Surat dari Masa Depan"
            },
            "Nadia Putri", "Novel Fiksi",
            "Raka Mahendra", "Cerita Petualangan",
            31
        ));

        System.out.println("==================================");
        System.out.println("       SISTEM PERPUSTAKAAN");
        System.out.println("==================================");

        System.out.println("Jumlah Kategori: " + categories.size());

        int totalBooks = 0;

        for (Category category : categories) {
            category.displayCategory();
            totalBooks += category.getBooks().size();
        }

        System.out.println("\n==================================");
        System.out.println("RINGKASAN PERPUSTAKAAN");
        System.out.println("==================================");
        System.out.println("Jumlah Kategori : " + categories.size());
        System.out.println("Jumlah Buku     : " + totalBooks);
        System.out.println("==================================");
    }
}