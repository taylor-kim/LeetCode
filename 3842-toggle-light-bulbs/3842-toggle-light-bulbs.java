class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        return mySol(bulbs);
    }

    public List<Integer> mySol(List<Integer> bulbs) {
        Set<Integer> on = new TreeSet();

        for (int b : bulbs) {
            if (!on.add(b)) {
                on.remove(b);
            }
        }

        return new ArrayList(on);
    }
}