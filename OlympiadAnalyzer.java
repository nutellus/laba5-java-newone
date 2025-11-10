import java.util.List;

public class OlympiadAnalyzer {

    public static void printBestParticipants(List<Participant> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("Нет данных об участниках.");
            return;
        }

        int max = list.stream()
                .mapToInt(Participant::total)
                .max()
                .orElse(0);

        System.out.println("Максимальный результат: " + max);
        System.out.println("Победители:");
        for (Participant p : list) {
            if (p.total() == max) {
                System.out.println(p.getSurname() + " " + p.getName());
            }
        }
    }
}
