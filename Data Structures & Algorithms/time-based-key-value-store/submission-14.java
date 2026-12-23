class TimeMap {
    private Map<String, Map<Integer, List<String>>> storage;

    public TimeMap() {
        storage = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if (!storage.containsKey(key)) {
            storage.put(key, new HashMap<>());
        }
        if (!storage.get(key).containsKey(timestamp)) {
            storage.get(key).put(timestamp, new ArrayList<>());
        }
        storage.get(key).get(timestamp).add(value);
    }
    
    public String get(String key, int timestamp) {
        if (!storage.containsKey(key)) {
            return "";
        }
        int seen = -1;

        for (int time : storage.get(key).keySet()) {
            if (time <= timestamp) {
                seen = Math.max(seen, time);
            }
        }

        if (seen == -1) {
            return "";
        }
        int back = storage.get(key).get(seen).size() - 1;
        return storage.get(key).get(seen).get(back);
    }
}
