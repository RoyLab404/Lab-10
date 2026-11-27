package lab10.exercise7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import designbook.solutions6.Show;
import lab10.common.Program;

public class ObservableProgram extends Program {
    private final List<ProgramAdditionObserver> additionObservers = new ArrayList<>();
    private final List<ProgramRemovalObserver> removalObservers = new ArrayList<>();
    private final Iterable<Show> scheduleView = () -> Arrays.stream(Day.values()).map(this::get).iterator();

    public void addAdditionObserver(ProgramAdditionObserver observer) {
        additionObservers.add(Objects.requireNonNull(observer));
    }

    public void addRemovalObserver(ProgramRemovalObserver observer) {
        removalObservers.add(Objects.requireNonNull(observer));
    }

    @Override
    public void add(Show show, Day day) {
        super.add(show, day);
        for (ProgramAdditionObserver observer : List.copyOf(additionObservers)) {
            observer.showAdded(scheduleView);
        }
    }

    @Override
    public void remove(Day day) {
        super.remove(day);
        for (ProgramRemovalObserver observer : List.copyOf(removalObservers)) {
            observer.showRemoved(scheduleView);
        }
    }

    @Override
    public void clear() {
        super.clear();
        for (ProgramRemovalObserver observer : List.copyOf(removalObservers)) {
            observer.programCleared(scheduleView);
        }
    }
}
