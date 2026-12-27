package com.example.ct_001;

/** 기준 단어와 음성 인식 결과의 일치율. 화면 두 곳이 같은 계산을 쓰도록 한곳에 둔다. */
final class PronunciationSimilarity {
    private PronunciationSimilarity() {
    }

    /** 편집 거리를 긴 쪽 글자 수로 나눠 0~100으로 바꾼다. 소수점 아래는 버린다. */
    static int percent(String target, String input) {
        int maxLength = Math.max(target.length(), input.length());
        if (maxLength == 0) {
            return 100;
        }
        return (int) ((1 - (double) editDistance(target, input) / maxLength) * 100);
    }

    private static int editDistance(String str1, String str2) {
        int[][] dp = new int[str1.length() + 1][str2.length() + 1];
        for (int i = 0; i <= str1.length(); i++) {
            for (int j = 0; j <= str2.length(); j++) {
                if (i == 0) dp[i][j] = j;
                else if (j == 0) dp[i][j] = i;
                else if (str1.charAt(i - 1) == str2.charAt(j - 1)) dp[i][j] = dp[i - 1][j - 1];
                else dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
            }
        }
        return dp[str1.length()][str2.length()];
    }
}
