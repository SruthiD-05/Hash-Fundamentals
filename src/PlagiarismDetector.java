import java.util.*;

public class PlagiarismDetector {

    private Map<String, Set<String>> index = new HashMap<>();

    public void addDocument(String id, String text) {

        String[] words = text.split(" ");

        for (int i = 0; i < words.length - 4; i++) {

            String gram = words[i]+" "+words[i+1]+" "+words[i+2]+" "+words[i+3]+" "+words[i+4];

            index.putIfAbsent(gram, new HashSet<>());
            index.get(gram).add(id);
        }
    }

    public int compare(String text) {

        String[] words = text.split(" ");
        int matches = 0;

        for (int i = 0; i < words.length - 4; i++) {

            String gram = words[i]+" "+words[i+1]+" "+words[i+2]+" "+words[i+3]+" "+words[i+4];

            if (index.containsKey(gram))
                matches++;
        }

        return matches;
    }

    public static void main(String[] args) {

        PlagiarismDetector p = new PlagiarismDetector();

        p.addDocument("doc1","this is a sample essay for testing plagiarism detection");

        System.out.println("Matches: "+p.compare("this is a sample essay for testing"));
    }
}