package academy.tochkavhoda.school;

import academy.tochkavhoda.school.TrainingException;
import academy.tochkavhoda.school.TrainingErrorCode;
import academy.tochkavhoda.school.Trainee;
import academy.tochkavhoda.school.Group;
import academy.tochkavhoda.school.School;
import academy.tochkavhoda.school.TraineeMap;
import academy.tochkavhoda.school.TraineeQueue;
import academy.tochkavhoda.school.TraineeBidiMap;
import academy.tochkavhoda.school.TraineeMultiValuedMap;

public class TrainingException extends Exception {
    private final TrainingErrorCode errorCode;

    public TrainingException(TrainingErrorCode errorCode) {
        super(errorCode.toString());
        this.errorCode = errorCode;
    }

    public TrainingException(TrainingErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public TrainingErrorCode getErrorCode() {
        return errorCode;
    }
}