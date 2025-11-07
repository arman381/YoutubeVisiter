package org.example;

public class Playlist implements ChannelElement {
    private String name;

    public Playlist(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void accept(ChannelVisitor visitor) {
        visitor.visit(this);
    }
}
