class Solution {
    public String pushDominoes(String dominoes) {
        int n = dominoes.length();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            if (dominoes.charAt(i) == '.') arr[i] = 0;
            if (dominoes.charAt(i) == 'L') arr[i] = -1;
            if (dominoes.charAt(i) == 'R') arr[i] = 1;
        }
        int prev = -1;
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) continue;
            if (prev == -1) {
                if (arr[i] == -1) {
                    for (int j = 0; j < i; j++) {
                        arr[j] = -1;
                    }
                }
            }
            else if (arr[prev] == arr[i]) {
                for (int j = prev + 1; j < i; j++) {
                    arr[j] = arr[i];
                }
            }
            else if (arr[prev] == 1 && arr[i] == -1) {
                int left = prev + 1;
                int right = i - 1;

                while (left < right) {
                    arr[left] = 1;
                    arr[right] = -1;

                    left++;
                    right--;
                }
            }

            prev = i;
        }

        if (prev != -1 && arr[prev] == 1) {
            for (int i = prev + 1; i < n; i++) {
                arr[i] = 1;
            }
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {
            if (arr[i] == 1) ans.append('R');
            else if (arr[i] == -1) ans.append('L');
            else ans.append('.');
        }

        return ans.toString();
    }
}