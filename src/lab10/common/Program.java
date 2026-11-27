package lab10.common;

import java.util.EnumMap;
import java.util.Objects;

import designbook.solutions6.Show;

/** Lịch chiếu trong một tuần, dựa trên Program của bài 6.13. */
public class Program {
    public enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }

    private static final Show NULL_SHOW = new NullShow();
    private final EnumMap<Day, Show> shows = new EnumMap<>(Day.class);

    public Program() {
        resetShows();
    }

    public void clear() {
        resetShows();
    }

    private void resetShows() {
        for (Day day : Day.values()) {
            shows.put(day, NULL_SHOW);
        }
    }

    public void add(Show show, Day day) {
        shows.put(Objects.requireNonNull(day), Objects.requireNonNull(show));
    }

    public void remove(Day day) {
        shows.put(Objects.requireNonNull(day), NULL_SHOW);
    }

    public Show get(Day day) {
        return shows.get(Objects.requireNonNull(day)).copy();
    }

    public static boolean isNullShow(Show show) {
        return show instanceof NullShow;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        for (Day day : Day.values()) {
            result.append(String.format("%9s: %s\n", day.name(), shows.get(day).description()));
        }
        return result.toString();
    }

    private static final class NullShow implements Show {
        @Override
        public String description() {
            return "";
        }

        @Override
        public int runningTime() {
            return 0;
        }

        @Override
        public Show copy() {
            return new NullShow();
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof NullShow;
        }

        @Override
        public int hashCode() {
            return 0;
        }
    }
}
