package Bibliotekspenge;

public class LibraryRoyaltyCalculator {
    public static void main(String[] args) {
        Author author1 = new Author("Olga Ravn");
        Title printCelestine = new PrintedBook("Celestine", "SKØN",140,166);
        Title audioCelestine = new AudioBook("Celestine","SKØN",140,192);
        Title printDenHvideRose = new PrintedBook("Den Hvide Rose", "LYRIK",25,80);
        author1.addTitle(printCelestine);
        author1.addTitle(audioCelestine);
        author1.addTitle(printDenHvideRose);
        System.out.println(author1.getName()+": " +  String.format("%.2f", author1.calculateRoyalties()) + "kr.");
    }
}
