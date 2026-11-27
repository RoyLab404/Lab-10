package lab10.exercise6;

import designbook.solutions6.Show;
import lab10.common.Program.Day;

public interface ProgramObserver {
    void showAdded(Show show, Day day);

    void showRemoved(Show show, Day day);

    void programCleared();
}
