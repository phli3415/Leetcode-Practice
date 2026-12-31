class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, ((a, b)->(Integer.compare(a[0], b[0]))));
        List<int[]> list = new ArrayList<>();
        int[] arr = new int[2];
        arr[0] = intervals[0][0];
        arr[1] = intervals[0][1];
        for(int[] interval: intervals){
            if (interval[0] > arr[1]){
                list.add(new int[]{arr[0], arr[1]});
                arr = interval;
            }
            else if(interval[1] > arr[1]){
                arr[1] = interval[1];
            }
        }
        list.add(new int[]{arr[0], arr[1]});
        return list.toArray(new int[0][]);
    }
}