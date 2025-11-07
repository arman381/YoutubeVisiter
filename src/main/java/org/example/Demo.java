package org.example;

public class Demo {
    public static void main(String[] args) {
        ChannelElement video = new Video("My first video", 300);
        ChannelElement playlist = new Playlist("Beginner Tutorials");

        ChannelVisitor visitor = new ChannelVisitor() {
            @Override
            public void visit(Video video) {
                System.out.println("Visiting Video: " + video.getTitle());
            }

            @Override
            public void visit(Playlist playlist) {
                System.out.println("Visiting Playlist: " + playlist.getName());
            }
        };

        video.accept(visitor);
        playlist.accept(visitor);
    }
}
