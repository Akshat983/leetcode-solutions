class Solution {
    public int numOfSubarrays(int[] arr) {
        long even = 1;
        long odd = 0;
        long sum = 0;
        long ans = 0;

        for(int x : arr) {
            sum += x;

            if(sum % 2 == 0) {
                ans += odd;
                even++;
            } else {
                ans += even;
                odd++;
            }
        }

        return (int)(ans % 1000000007);
    }
}