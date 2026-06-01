public class Node{
    private Artist artist;
    private Node next;

    Node(Artist artist){
        this.artist = artist;
        this.next = null;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public void setNext(Node next) {
        this.next = next;
    }

    public Artist getArtist() {
        return artist;
    }
    public Node getNext() {
        return next;
    }
}