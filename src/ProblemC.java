class InvalidDurationException extends Exception {

    InvalidDurationException(String message) {
        super(message);
    }
}

class DurationChecker {

    static void checkDuration(int duration) throws InvalidDurationException {

        if (duration <= 0) {
            throw new InvalidDurationException(
                    "Song duration must be greater than zero."
            );
        }

        System.out.println("Valid song duration: " + duration + " seconds");
    }
}

public class ProblemC {

    public static void main(String[] args) {

        try {
            DurationChecker.checkDuration(0);
        } catch (InvalidDurationException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
