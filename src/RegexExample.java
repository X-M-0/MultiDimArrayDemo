import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexExample {
    public static void main(String[] args){
        String text = "The quick brown fox jumps over the lazy dog.";
        String patternstring =" fox";

        Pattern pattern = Pattern.compile(patternstring);

        Matcher matcher = pattern.matcher(text);

        if(matcher.find()){
            System.out.println("Match found:"+matcher.group());
        }else {
            System.out.println("No match found.");}

        // Replace "fox" with "cat"
        String replacedText = matcher.replaceAll("cat");
        System.out.println("Replaced text:"+replacedText);
    }
}
