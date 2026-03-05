import java.util.*;

public class WebsiteAnalytics {

    Map<String,Integer> pageViews = new HashMap<>();
    Map<String,Set<String>> uniqueVisitors = new HashMap<>();
    Map<String,Integer> trafficSource = new HashMap<>();

    public void processEvent(String url,String user,String source){

        pageViews.put(url,pageViews.getOrDefault(url,0)+1);

        uniqueVisitors.putIfAbsent(url,new HashSet<>());
        uniqueVisitors.get(url).add(user);

        trafficSource.put(source,trafficSource.getOrDefault(source,0)+1);
    }

    public void showDashboard(){

        System.out.println("Page Views: "+pageViews);
        System.out.println("Unique Visitors: "+uniqueVisitors);
        System.out.println("Traffic Sources: "+trafficSource);
    }

    public static void main(String[] args){

        WebsiteAnalytics a=new WebsiteAnalytics();

        a.processEvent("/news","u1","google");
        a.processEvent("/news","u2","facebook");

        a.showDashboard();
    }
}