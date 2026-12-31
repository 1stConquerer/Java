// Richest Customer Wealth
class LC1672
{
    public static void main(String[] args )
    {
        int[][] accounts = new int[][]{{1, 2, 3, 4}, {3, 2, 1}};
        System.out.println(maximumWealth(accounts));

    }

    public static int maximumWealth(int[][] accounts) 
    {
        int maxWealth = 0;
        for(int[] i:accounts)
        {
            int sum = 0;
            for(int j : i )
            {
              sum+=j;
            }
             if (sum > maxWealth)
             maxWealth = sum;
        }
        return maxWealth;
        
    }
}