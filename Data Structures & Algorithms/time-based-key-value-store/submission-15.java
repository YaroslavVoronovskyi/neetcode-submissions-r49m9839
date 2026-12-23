class TimeMap {
    private Map<String, TreeMap<Integer, String>> storage;

    public TimeMap() {
        storage = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        storage.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp, value);
    }
    
    public String get(String key, int timestamp) {
        if (!storage.containsKey(key)) {
            return "";
        }
        TreeMap<Integer, String> tree = storage.get(key);
        Map.Entry<Integer, String> entry = tree.floorEntry(timestamp);
        return entry == null ? "" : entry.getValue();
    }
}
