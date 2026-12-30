class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashSet<String> distinct = new HashSet<>();
        HashSet<String> seen = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            if (!seen.contains(arr[i])) {
                seen.add(arr[i]);
                distinct.add(arr[i]); 
            } else {
                distinct.remove(arr[i]);
            }
        }

        int l = 0;
        for (int i = 0; i < arr.length; i++) {
            if (distinct.contains(arr[i])) {
                l++;
                if (l == k) {
                    return arr[i];
                }
            }
        }

        return "";
    }
}
