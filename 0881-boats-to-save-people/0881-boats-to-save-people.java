class Solution {
    public int numRescueBoats(int[] people, int limit) {

        Arrays.sort(people);

        int start = 0;
        int end = people.length - 1;
        int boats = 0;
        int weight = 0;

        while (start <= end) {
            weight = people[start] + people[end];

            if (weight <= limit) {
                start++;
            }
            boats++;
            end--;
        }

        return boats;
    }
}