package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public List<Integer> grayCode(int n) {
        List<Integer> result = new ArrayList<>();
        result.add(0);

        for (int i = 1; i <= n; i++) {
            int prefix = 1 << (i - 1);

            for (int j = result.size() - 1; j >= 0; j--) {
                result.add(prefix | result.get(j));
            }
        }

        return result;
    }

    private List<Integer>[] graph;
    private int[] subtreeSize;
    private int[] answer;
    private int n;

    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        this.n = n;
        this.graph = new ArrayList[n];
        this.subtreeSize = new int[n];
        this.answer = new int[n];


        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] edge : edges) {
            graph[edge[0]].add(edge[1]);
            graph[edge[1]].add(edge[0]);
        }


        dfs1(0, -1);


        dfs2(0, -1);

        return answer;
    }


    private void dfs1(int node, int parent) {
        subtreeSize[node] = 1;

        for (int child : graph[node]) {
            if (child == parent) continue;

            dfs1(child, node);

            subtreeSize[node] += subtreeSize[child];
            answer[0] += answer[child] + subtreeSize[child];
        }
    }

    private void dfs2(int node, int parent) {
        for (int child : graph[node]) {
            if (child == parent) continue;

            answer[child] = answer[node] + n - 2 * subtreeSize[child];

            dfs2(child, node);
        }
    }

    public int findLength(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int[][] dp = new int[m + 1][n + 1];
        int maxLen = 0;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (nums1[i - 1] == nums2[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    maxLen = Math.max(maxLen, dp[i][j]);
                }
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.grayCode(2)); // [0, 1, 3, 2]
        System.out.println(solution.grayCode(3)); // [0,1,3,2,6,7,5,4]
        System.out.println(Arrays.toString(solution.sumOfDistancesInTree(6, new int[][]{{0, 1}, {0, 2}, {2, 3}, {2, 4}, {2, 5}}))); // [8,12,6,10,10,10]
        System.out.println(Arrays.toString(solution.sumOfDistancesInTree(1, new int[][]{}))); // [0]
        System.out.println(Arrays.toString(solution.sumOfDistancesInTree(2, new int[][]{{1, 0}}))); // [1, 1]
        System.out.println(solution.findLength(new int[]{1, 22, 3, 2, 22, 1}, new int[]{3, 2, 1, 4, 7})); // 2
        System.out.println(solution.findLength(new int[]{1, 2, 3, 2, 1}, new int[]{3, 2, 1, 4, 7})); // 3
        System.out.println(solution.findLength(new int[]{0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0})); // 5
    }
}
