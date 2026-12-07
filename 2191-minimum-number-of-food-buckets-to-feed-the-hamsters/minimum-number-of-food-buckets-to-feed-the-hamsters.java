class Solution {
    public int minimumBuckets(String hamsters) {

        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int bucket = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                
                if (i > 0 && arr[i - 1] == 'P') {
                    continue;
                }

                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'P';
                    bucket++;
                }

                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'P';
                    bucket++;
                }

                else {
                    return -1;
                }
            }
        }

        return bucket;
    }
}