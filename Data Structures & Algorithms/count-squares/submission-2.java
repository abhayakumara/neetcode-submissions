class CountSquares {
    Map<List<Integer>, Integer> map;
    List<List<Integer>> pts;
    public CountSquares() {
        map = new HashMap<>();
        pts = new ArrayList<>();
    }
    
    public void add(int[] point) {
        List<Integer> p = List.of(point[0], point[1]);
        map.put(p, map.getOrDefault(p, 0) + 1);
        pts.add(p);
    }
    
    public int count(int[] point) {
        int res = 0;
        int px = point[0], py = point[1];
        for(List<Integer> p : pts) {
            int x = p.get(0), y = p.get(1);
            if(Math.abs(px - x) != Math.abs(py - y) || px == x || py == y) {
                continue;
            }
            res+=map.getOrDefault(List.of(x, py), 0) *
            map.getOrDefault(List.of(px, y), 0);
        }
        return res;
    }
}
