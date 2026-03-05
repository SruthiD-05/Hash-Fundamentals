import java.util.*;

public class AutocompleteSystem {

    Map<String,Integer> freq=new HashMap<>();

    public void addQuery(String q){
        freq.put(q,freq.getOrDefault(q,0)+1);
    }

    public List<String> search(String prefix){

        List<String> result=new ArrayList<>();

        for(String q:freq.keySet()){
            if(q.startsWith(prefix))
                result.add(q);
        }

        result.sort((a,b)->freq.get(b)-freq.get(a));

        return result.subList(0,Math.min(10,result.size()));
    }

    public static void main(String[] args){

        AutocompleteSystem a=new AutocompleteSystem();

        a.addQuery("java tutorial");
        a.addQuery("javascript");

        System.out.println(a.search("jav"));
    }
}