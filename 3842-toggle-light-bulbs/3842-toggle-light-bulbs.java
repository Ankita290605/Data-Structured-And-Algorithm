class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        int[] arr = new int[100+1];

        for(int i=0;i<bulbs.size();i++){
            arr[bulbs.get(i)] = 1 - arr[bulbs.get(i)];
        }

        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                ans.add(i);
            }
        }

        return ans;
    }
}