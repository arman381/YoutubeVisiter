package org.example;

public class Video implements ChannelElement {
    private String title;
    private int durationSeconds;

    public Video(String title, int durationSeconds) {
        this.title = title;
        this.durationSeconds = durationSeconds;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    @Override
    public void accept(ChannelVisitor visitor) {
        visitor.visit(this);
    }
}
