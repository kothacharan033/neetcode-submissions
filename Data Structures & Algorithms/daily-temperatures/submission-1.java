class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int arr[] = new int[temperatures.length];
        Arrays.fill(arr,0);
        for(int i = 0; i < temperatures.length - 1; i++) {
            int temp = temperatures[i];
            for(int j = i+1; j < temperatures.length; j++) {
                if(temperatures[j] > temp) {
                    arr[i] = j - i;
                    break;
                }
            }
        }

        return arr;
    }
}
