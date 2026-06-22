public class count {
    public static void main(String[] args) {

        String text = "Peter and Sasha were friends for 12 years.";

        int characters = text.length();
        int lines = text.split("\n").length;
        int words = text.trim().split("\\s+").length;

        System.out.println("Number of lines: " + lines);
        System.out.println("Number of words: " + words);
        System.out.println("Number of characters: " + characters);
    }
}