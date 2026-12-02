class Solution {
    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
         int[] days = {0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334};
        int start = Math.max(convert(arriveAlice, days), convert(arriveBob, days));
        int end = Math.min(convert(leaveAlice, days), convert(leaveBob, days));
        return Math.max(0, end - start + 1);
    }
    int convert(String date, int[] days) {
        int month = Integer.parseInt(date.substring(0, 2));
        int day = Integer.parseInt(date.substring(3));
        return days[month - 1] + day;
    }
}