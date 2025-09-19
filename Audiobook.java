public class Audiobook extends LibraryItem implements Playable {
    private int duration;

    public Audiobook(String title, int duration) {
        super(title);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public void play() {
        System.out.println("Playing audiobook: " + getTitle());
    }
}

