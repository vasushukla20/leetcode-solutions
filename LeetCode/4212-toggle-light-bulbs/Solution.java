class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> arr=new ArrayList<>();
        for (int i:bulbs){
            if (arr.contains(i))arr.remove(Integer.valueOf(i));
            else arr.add(i);
        }
        Collections.sort(arr);
        return arr;
    }
}