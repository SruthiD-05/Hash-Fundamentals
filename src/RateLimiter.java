import java.util.*;

class TokenBucket{
    int tokens;
    long lastRefill;

    TokenBucket(int max){
        tokens=max;
        lastRefill=System.currentTimeMillis();
    }
}

public class RateLimiter {

    Map<String,TokenBucket> clients=new HashMap<>();
    int maxTokens=1000;

    public boolean check(String client){

        clients.putIfAbsent(client,new TokenBucket(maxTokens));

        TokenBucket bucket=clients.get(client);

        if(bucket.tokens>0){
            bucket.tokens--;
            return true;
        }

        return false;
    }

    public static void main(String[] args){

        RateLimiter r=new RateLimiter();

        System.out.println(r.check("client1"));
    }
}