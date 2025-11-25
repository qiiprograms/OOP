public class DigitalMedia extends LibraryItem implements Borrowable {
    private double fileSize;
    private String format;
    private boolean isBorrowed = false;

    public DigitalMedia(String title, int year, double fileSize, String format) {
        super(title, year);
        this.fileSize = fileSize;
        this.format = format;
    }

    @Override
    public void showInfo() {
        System.out.println("Digital Media: " + title + " (" + year + "), " + format + ", " + fileSize + "MB");
    }

    @Override
    public void borrow() {
        if (!isBorrowed) {
            isBorrowed = true;
            System.out.println("Digital Media \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("Digital Media \"" + title + "\" sedang dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        if (isBorrowed) {
            isBorrowed = false;
            System.out.println("Digital Media \"" + title + "\" telah dikembalikan.");
        } else {
            System.out.println("Digital Media \"" + title + "\" belum dipinjam.");
        }
    }
}
