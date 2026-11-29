class Solution {
    public int numberOfMatches(int n) {
        int teams = n;
        int matches = 0;
        while(teams >= 2) {
            matches += teams/2;
            teams =  teams/2 + teams%2;
        }
        return matches;
    }
}