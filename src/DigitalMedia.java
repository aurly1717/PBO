public class DigitalMedia extends LibraryItem implements Borrowable {

    private double fileSize;
    private String format;

    public DigitalMedia(String title, int year, double fileSize, String format) {
        super(title, year);
        this.fileSize = fileSize;
        this.format = format;
    }

    @Override
    public void showInfo() {
        System.out.println("Digital Media: " + title + " (" + year + "), Size: " 
                           + fileSize + "MB, Format: " + format);
    }

    @Override
    public void borrow() {
        if (isBorrowed) {
            System.out.println("Digital Media \"" + title + "\" sedang dipinjam.");
        } else {
            isBorrowed = true;
            System.out.println("Digital Media \"" + title + "\" berhasil dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        if (!isBorrowed) {
            System.out.println("Digital Media \"" + title + "\" belum dipinjam.");
        } else {
            isBorrowed = false;
            System.out.println("Digital Media \"" + title + "\" berhasil dikembalikan.");
        }
    }
}
