interface Printable {
    void print();
}

class Magazine implements Printable {
    private String name;

    public Magazine(String name) {
        this.name = name;
    }

    @Override
    public void print() {
        System.out.println(name);
    }

    public static void printMagazines(Printable[] printable) {
        for (Printable item : printable) {
            if (item instanceof Magazine) {
                Magazine magazine = (Magazine) item;
                System.out.println(magazine.name);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Printable[] printables = new Printable[] {
                new Magazine("Forbes"),
                new Magazine("National Geographic"),
                new Printable() {
                    @Override
                    public void print() {
                        System.out.println("Book: Clean Code");
                    }
                },
                new Printable() {
                    @Override
                    public void print() {
                        System.out.println("Book: Khristomatia");
                    }
                },
                new Magazine("Maxim")

        };

        Magazine.printMagazines(printables);
    }
}




