public class Participant {
    private String surname;
    private String name;
    private int[] scores;

    public Participant(String surname, String name, int s1, int s2, int s3) {
        this.surname = surname;
        this.name = name;
        this.scores = new int[]{s1, s2, s3};
    }

    public int total() {
        return scores[0] + scores[1] + scores[2];
    }

    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return surname + " " + name + " (" + total() + " баллов)";
    }
}
