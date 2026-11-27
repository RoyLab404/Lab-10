package lab10.exercise7;

import designbook.solutions6.Show;

@FunctionalInterface
public interface ProgramAdditionObserver {
    void showAdded(Iterable<Show> schedule);
}
