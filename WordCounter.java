import java.util.Scanner;
public class WordCounter{
    public static void main(String[]args){
        Scanner sim = new Scanner(System.in);

        System.out.println("Enter the sentence to get the number of words in it");
        String sentence = sim.nextLine();
        sim.close();

        int numberOfWords = sentence.split("\\s").length;
        System.out.println("The sentence has : "+numberOfWords+" words");
    }
}