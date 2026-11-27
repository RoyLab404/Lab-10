package lab10.exercise6;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import designbook.solutions6.Show;
import lab10.common.Program;

public class ObservableProgram extends Program {
    private final List<ProgramObserver> observers = new ArrayList<>();

    public void addObserver(ProgramObserver observer) {
        observers.add(Objects.requireNonNull(observer));
    }

    @Override
    public void add(Show show, Day day) {
        super.add(show, day);
        Show added = get(day);
        for (ProgramObserver observer : List.copyOf(observers)) {
            observer.showAdded(added, day);
        }
    }

    @Override
    public void remove(Day day) {
        Show removed = get(day);
        super.remove(day);
        for (ProgramObserver observer : List.copyOf(observers)) {
            observer.showRemoved(removed, day);
        }
    }

    @Override
    public void clear() {
        super.clear();
        for (ProgramObserver observer : List.copyOf(observers)) {
            observer.programCleared();
        }
    }
}
