public class Athlete {

    private int athleteId;
    private String name;
    private int age;
    private String gender;
    private String sport;
    private String team;
    private int matchesPlayed;
    private int score;

    public Athlete(int athleteId,
                   String name,
                   int age,
                   String gender,
                   String sport,
                   String team,
                   int matchesPlayed,
                   int score) {

        this.athleteId = athleteId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.sport = sport;
        this.team = team;
        this.matchesPlayed = matchesPlayed;
        this.score = score;
    }

    // Getters
    public int getAthleteId() {
        return athleteId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getSport() {
        return sport;
    }

    public String getTeam() {
        return team;
    }

    public int getMatchesPlayed() {
        return matchesPlayed;
    }

    public int getScore() {
        return score;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setSport(String sport) {
        this.sport = sport;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public void setMatchesPlayed(int matchesPlayed) {
        this.matchesPlayed = matchesPlayed;
    }

    public void setScore(int score) {
        this.score = score;
    }

    // Display
    public void display() {
        System.out.println("--------------------------------------------");
        System.out.println("Athlete ID      : " + athleteId);
        System.out.println("Name            : " + name);
        System.out.println("Age             : " + age);
        System.out.println("Gender          : " + gender);
        System.out.println("Sport           : " + sport);
        System.out.println("Team            : " + team);
        System.out.println("Matches Played  : " + matchesPlayed);
        System.out.println("Performance     : " + score);
        System.out.println("--------------------------------------------");
    }

    @Override
    public String toString() {
        return athleteId + " | " +
               name + " | " +
               team + " | " +
               sport + " | Score : " + score;
    }
}
