class TimeMap {
    class Node {
        String v;
        int t;

        Node(String v, int t) {
            this.v = v;
            this.t = t;
        }
    }
    Map<String, List<Node>> map;
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key)) {
            map.put(key, new ArrayList<>());
        }
        map.get(key).add(new Node(value, timestamp));
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)) {
            return "";
        }

        List<Node> nodes = map.get(key);
        int s = 0, e = nodes.size() - 1;

        while(s <= e) {
            int mid = s + (e - s)/2;
            Node midNode = nodes.get(mid);
            if(midNode.t == timestamp) {
                return midNode.v; 
            } else if(midNode.t > timestamp) {
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        return e >= 0 ? map.get(key).get(e).v : "";
    }
}
