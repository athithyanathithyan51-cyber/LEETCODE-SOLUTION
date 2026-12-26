class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) { 
        List<Integer> ls = new ArrayList<>();     
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i:bulbs){
            hm.put(i,hm.getOrDefault(i,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry : hm.entrySet()){
            int key = entry.getKey();
            int val = entry.getValue();
            if(val%2==1){
                ls.add(key);
            }
        }
        Collections.sort(ls);
        return ls;
    }
}