import java.util.*;

public class TransactionAnalyzer {

    public static int[] twoSum(int[] nums,int target){

        Map<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){

            int complement=target-nums[i];

            if(map.containsKey(complement))
                return new int[]{map.get(complement),i};

            map.put(nums[i],i);
        }

        return new int[]{-1,-1};
    }

    public static void main(String[] args){

        int[] nums={500,300,200};

        int[] res=twoSum(nums,500);

        System.out.println(res[0]+" "+res[1]);
    }
}