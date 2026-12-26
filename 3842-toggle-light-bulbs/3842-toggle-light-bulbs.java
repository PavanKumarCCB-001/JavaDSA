class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        List<Integer> res = new ArrayList<>();
        for (Integer i : bulbs) {
            if (!res.contains(i))
                res.add(i);
            else
                res.remove(i);
        }
        Collections.sort(res);
        return res;
    }
}