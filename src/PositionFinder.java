public class PositionFinder {
    public static void main(String[] args) {
        String sen = "CS Lab is boring and not at the same time and i think its cool and all.";
        String and = "and";
        int pos = sen.indexOf(and);

        // prints the position of each
        // without -1 it stops at 17 because it finds only one, with +1 it allows it not
        // ever hit -1 until there are no more ands
        while (pos != -1) {
            System.out.println(pos);
            pos = sen.indexOf(and, pos + 1);
        }

    }

}
