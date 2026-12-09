
// The following program works, but its names are poorly chosen. Refactor it using Java naming conventions without changing its behaviour.

class bk {
    private int i;
    private int p;
    static int c = 0;

    bk(int i, int p) {
        this.i = i;
        this.p = p;
        c++;
    }

    public int gi() {
        return i;
    }

    public int gp() {
        return p;
    }

    public static int gc() {
        return c;
    }
}

public class namingreview {
    public static void main(String[] args) {
        bk b = new bk(501, 240);

        System.out.println("Book ID: " + b.gi());
        System.out.println("Pages: " + b.gp());
        System.out.println("Total Books: " + bk.gc());
    }
}