public abstract class LibraryItem {
    protected String title;
    protected int year;
    protected boolean isBorrowed = false;

    public LibraryItem(String title, int year) {
        this.title = title;
        this.year = year;
    }

    public abstract void showInfo();

    public boolean isBorrowed() {
        return isBorrowed;
    }
}
