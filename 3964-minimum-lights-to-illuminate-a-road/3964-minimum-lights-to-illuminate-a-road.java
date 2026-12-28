class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] != 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int ct = 0, ans = 0, coverage = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            if (coverage == 0) {
                ct++;

                if (ct == 3) {
                    ct = 0;
                    ans++;
                }
            } else {
                if (ct > 0) {
                    ct = 0;
                    ans++;
                }
            }
        }

        if (ct > 0) ans++;

        return ans;
    }
}