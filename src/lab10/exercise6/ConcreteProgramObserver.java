package lab10.exercise6;

import designbook.solutions6.Show;
import lab10.common.Program;
import lab10.common.Program.Day;

public class ConcreteProgramObserver implements ProgramObserver {
    @Override
    public void showAdded(Show show, Day day) {
        System.out.printf("Thêm %s: %s%n", day, show.description());
    }

    @Override
    public void showRemoved(Show show, Day day) {
        if (Program.isNullShow(show)) {
            System.out.printf("Ngày %s đang trống%n", day);
        } else {
            System.out.printf("Gỡ %s: %s%n", day, show.description());
        }
    }

    @Override
    public void programCleared() {
        System.out.println("Đã xóa toàn bộ lịch chiếu");
    }
}
