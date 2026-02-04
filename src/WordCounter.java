public class WordCounter {
    public static void main(String[] args) {
        String sen = "CS Lab is boring and not at the same time and i think its cool and all.";
        String and = "and";
        int pos = sen.indexOf(and);

        // finds position of each and

        // length of sen var in a integer count, subtracted from when it has no "ands"
        // as a length, integer count, and then is divded by length of word
        // counts the amount of times the word is shown: and is counted 3 times in the
        // sentence
        int count = (sen.length() - sen.replaceAll("and", "").length()) / and.length();
        System.out.println("The amount of 'and's are: " + count);

        // prints the position of each
        // without -1 it stops at 17 because it finds only one, with +1 it allows it not
        // ever hit -1 until there are no more ands
        while (pos != -1) {
            System.out.println(pos);
            pos = sen.indexOf(and, pos + 1);
        }

    }
}
