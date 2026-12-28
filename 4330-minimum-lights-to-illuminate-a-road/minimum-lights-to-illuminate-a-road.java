class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for(int i = 0; i< n; i++){
            if(lights[i] >0){
                int left = Math.max(0,i - lights[i]);
                int right =Math.min(n - 1,i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        int coverage =0;
        int count = 0;
        for(int i = 0;i < n; i++){
            coverage += diff[i];
            if(coverage >0){
                continue;
            }
            int pos = Math.min(i + 1,n - 1);
            int right = Math.min(n - 1,pos + 1);
            count++;
            coverage++;
            diff[right + 1]--;
        }
        return count;
    }
}
