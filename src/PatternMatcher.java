//class activity two
//find "and"(s) in statement and counts the amount there are

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PatternMatcher {
    public static void main(String[] args) {
        int i = 0;
        String sen = "CS Lab is boring and not at the same time and i think its cool and all.";
        Pattern p = Pattern.compile("and");
        Matcher m = p.matcher(sen);

        // counts the amount of 'ands'
        while (m.find()) {
            i++;
        }
        System.out.println(i);

    }

}
