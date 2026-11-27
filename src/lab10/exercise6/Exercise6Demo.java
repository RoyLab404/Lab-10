package lab10.exercise6;

import designbook.solutions6.Movie;
import lab10.common.Program.Day;

public class Exercise6Demo {
    public static void main(String[] args) {
        ObservableProgram program = new ObservableProgram();
        program.addObserver(new ConcreteProgramObserver());

        program.add(new Movie("Arrival", 2016, 116), Day.MONDAY);
        program.add(new Movie("Coco", 2017, 105), Day.FRIDAY);
        program.remove(Day.MONDAY);
        program.clear();
    }
}
