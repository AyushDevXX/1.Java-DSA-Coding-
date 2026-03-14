import java.util.*;;

public class ActivitySelection {

    // case 1: when arrays are sorted on the basis of end time.
    public static void activitySelectionSorted(int start[], int end[]) {
        int maxAct = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        // add the first activity
        maxAct = 1;
        ans.add(0);

        int lastEnd = end[0];
        for (int i = 1; i < end.length; i++) {
            if (start[i] >= lastEnd) {
                // select the activity
                maxAct++;
                ans.add(i);
                lastEnd = end[i];
            }
        }
        System.out.println("maximum no. of activities are: " + maxAct);
        System.out.println("the activities are " + ans);
    }

    // case 2: when arrays are not sorted on the basis of end time
    public static void activitySelectionOptimized(int start[], int end[]) {

        // first sort the arrays on the basis of end time
        int activities[][] = new int[start.length][3];
        for (int i = 0; i < start.length; i++) {
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }
        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));

        int maxAct = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        // add first activity
        maxAct = 1;
        ans.add(activities[0][0]);

        int lastEnd = activities[0][2];
        for (int i = 1; i < activities.length; i++) {
            // select the activity
            if (activities[i][1] >= lastEnd) {
                maxAct++;
                ans.add(activities[i][0]);
                lastEnd = activities[i][2];
            }
        }

        System.out.println("the no. of activities are : " + maxAct);
        System.out.println("the activities are : " + ans);

    }

    public static void main(String[] args) {
        // int[] start = {1,3,0,5,8,5};
        // int[] end = {2,4,6,7,9,9};
        // activitySelectionSorted(start, end);
        int[] start = { 0, 1, 3, 5, 5, 8 };
        int[] end = { 6, 2, 4, 7, 9, 9 };
        activitySelectionOptimized(start, end);
    }
}