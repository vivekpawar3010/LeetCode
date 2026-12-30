class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new HashMap<>();
        for (String element : arr) {
            freq.put(element, freq.getOrDefault(element, 0) + 1);
        }

        List<String> out = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (freq.get(arr[i]) == 1) {
                out.add(arr[i]);
            }
        }

        if (out.size() < k) {
            return "";
        } else {
            return out.get(k - 1);
        }
    }
}