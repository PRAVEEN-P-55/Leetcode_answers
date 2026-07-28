class Solution {
    public int findSpecialInteger(int[] arr) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        
        int maxFrequency = 0;
        int specialKey = 0;

        for (int c : arr) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            if (maxFrequency < entry.getValue()) {
                maxFrequency = entry.getValue();
                specialKey = entry.getKey();
                }
        }
        
        return specialKey;
    }
}
