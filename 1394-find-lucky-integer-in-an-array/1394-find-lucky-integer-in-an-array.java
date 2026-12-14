class Solution {
    public int findLucky(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int num=-1;

        for(int i=0;i<arr.length;i++){
            map.put(arr[i], map.getOrDefault(arr[i],0)+1);
        }

        for(int key : map.keySet()){
            if(key == map.get(key)){
                num = Math.max(num,key);
            }
        }

        return num;
    }
}