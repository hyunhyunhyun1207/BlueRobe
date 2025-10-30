package BlueRobe;

public class Scrolls {
    private final boolean sixtyScroll = (int)(Math.random() * 100 + 1) < 60;
    private final boolean thirtyScroll = (int)(Math.random() * 100 + 1) < 30;
    private final boolean tenScroll = (int)(Math.random() * 100 + 1) < 10;


    public boolean isSixtyScroll() {
        return sixtyScroll;
    }

    public boolean isThirtyScroll() {
        return thirtyScroll;
    }

    public boolean isTenScroll() {
        return tenScroll;
    }
}
