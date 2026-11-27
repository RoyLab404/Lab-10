package lab10.exercise7;

import java.util.ArrayList;
import java.util.List;

import designbook.solutions6.Movie;
import designbook.solutions6.Show;
import lab10.common.Program;
import lab10.common.Program.Day;

public class Exercise7Demo {
    public static void main(String[] args) {
        ObservableProgram program = new ObservableProgram();
        program.addAdditionObserver(schedule -> printSchedule("Sau khi thêm", schedule));
        program.addRemovalObserver(new ProgramRemovalObserver() {
            @Override
            public void showRemoved(Iterable<Show> schedule) {
                printSchedule("Sau khi gỡ", schedule);
            }

            @Override
            public void programCleared(Iterable<Show> schedule) {
                printSchedule("Sau khi xóa lịch", schedule);
            }
        });

        program.add(new Movie("Arrival", 2016, 116), Day.MONDAY);
        program.add(new Movie("Coco", 2017, 105), Day.FRIDAY);
        program.remove(Day.MONDAY);
        program.clear();
    }

    private static void printSchedule(String label, Iterable<Show> schedule) {
        List<String> titles = new ArrayList<>();
        for (Show show : schedule) {
            if (!Program.isNullShow(show)) {
                titles.add(show.description());
            }
        }
        String summary = titles.isEmpty() ? "lịch trống" : String.join(", ", titles);
        System.out.println(label + ": " + summary);
    }
}
