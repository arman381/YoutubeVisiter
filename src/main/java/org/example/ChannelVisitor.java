package org.example;

public interface ChannelVisitor {
    void visit(Video video);
    void visit(Playlist playlist);
}
