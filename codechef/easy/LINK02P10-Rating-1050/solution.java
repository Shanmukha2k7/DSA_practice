import java.util.Scanner;

class Node {
    int value;
    Node next;

    Node(int val) {
        value = val;
        next = null;
    }
}

class Playlist {
    Node head;
    Node tail;
    Node cur;

    Playlist() {
        head = null;
        tail = null;
        cur = null;
    }

    void addSong(int songId) {
        Node newSong = new Node(songId);
        if (head == null) {
            head = newSong;
            tail = newSong;
            cur = newSong;
            tail.next = head;
        } else {
            tail.next = newSong;
            tail = newSong;
            tail.next = head;
        }
    }

    void nextSong() {
        if (cur != null)
            cur = cur.next;
    }

    void prevSong() {
        if (cur == null || cur == head)
            return;

        Node temp = head;
        while (temp != null && temp.next != cur) {
            temp = temp.next;
        }
        if (temp != null)
            cur = temp;
    }

    void switchSong(int songId) {
        Node temp = head;
        do {
            if (temp.value == songId) {
                cur = temp;
                return;
            }
            temp = temp.next;
        } while (temp != head);
    }

    int current() {
        return cur != null ? cur.value : -1;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Playlist myPlaylist = new Playlist();
        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            int q = scanner.nextInt();
            if (q == 1) {
                int songId = scanner.nextInt();
                myPlaylist.addSong(songId);
            } else if (q == 2) {
                myPlaylist.nextSong();
            } else if (q == 3) {
                myPlaylist.prevSong();
            } else if (q == 4) {
                int songId = scanner.nextInt();
                myPlaylist.switchSong(songId);
            } else {
                System.out.println(myPlaylist.current());
            }
        }
    }
}
