class Solution {
    public List<List<Integer>> findWinners(int[][] matches) {

        HashMap<Integer,Integer> loss = new HashMap<>();
        HashMap<Integer,Integer> added = new HashMap<>();

        for(int i = 0; i < matches.length; i++)
        {
            int loser = matches[i][1];
            loss.put(loser,loss.getOrDefault(loser,0)+1);
        }

        List<Integer> zero = new ArrayList<>();
        List<Integer> one = new ArrayList<>();

        for(int i = 0; i < matches.length; i++)
        {
            int winner = matches[i][0];
            int loser = matches[i][1];

            if(!loss.containsKey(winner) && !added.containsKey(winner))
            {
                zero.add(winner);
                added.put(winner,1);
            }

            if(loss.get(loser) == 1)
            {
                one.add(loser);
            }
        }

        Collections.sort(zero);
        Collections.sort(one);

        List<List<Integer>> ans = new ArrayList<>();
        ans.add(zero);
        ans.add(one);

        return ans;
    }
}