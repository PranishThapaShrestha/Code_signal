import java.lang.reflect.Array;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int solution(int target, int[] stations) {

        Arrays.sort(stations);

        int currentPosition = 0;
        int footDistance = 0;
        int droneRange = 10;

        while (currentPosition < target) {

            Integer nextStation = null;
            for (int s : stations) {
                if (s > currentPosition) {
                    nextStation = s;
                    break;
                }
            }

            if (nextStation == null || nextStation > target) {
                footDistance += target - currentPosition;
                break;
            }

            footDistance += nextStation - currentPosition;
            currentPosition = footDistance + droneRange;

        }
        return footDistance;

    }

    public static void main(String[] args) {

        System.out.println(solution(24, new int[]{3, 2, 4, 5, 12, 11}));

    }
}