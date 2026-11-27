package lab10.exercise7;

import designbook.solutions6.Show;

public interface ProgramRemovalObserver {
    void showRemoved(Iterable<Show> schedule);

    void programCleared(Iterable<Show> schedule);
}
