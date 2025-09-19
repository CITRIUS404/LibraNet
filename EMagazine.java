public class EMagazine extends LibraryItem {
    private int issueNumber;

    public EMagazine(String title, int issueNumber) {
        super(title);
        this.issueNumber = issueNumber;
    }

    public void archiveIssue() {
        System.out.println("Archiving issue " + issueNumber + " of " + getTitle());
    }
}

