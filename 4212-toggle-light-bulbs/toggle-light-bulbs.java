class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i:bulbs)
            map.put(i,map.getOrDefault(i,0)+1);
        List<Integer> list=new ArrayList<>();
        for(int i=1;i<=100;i++)
        {
            if(map.getOrDefault(i,0)%2!=0)
                list.add(i);
        }
        return list;
    }
}