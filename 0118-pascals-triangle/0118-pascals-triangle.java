class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> ansList = new ArrayList<>();

        for(int row = 0; row < numRows; row++) {

            List<Integer> list = new ArrayList<>();

            int ans = 1;
            list.add(ans);

            for(int i = 1; i <= row; i++) {
                ans = ans * (row - i + 1);
                ans = ans / i;

                list.add(ans);
            }

            ansList.add(list);
        }

        return ansList;
    }
}