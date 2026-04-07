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

public enum TrainingErrorCode {
    // Общие
    TRAINEE_NOT_FOUND,
    EMPTY_TRAINEE_QUEUE,

    // Group
    GROUP_WRONG_NAME,
    GROUP_WRONG_ROOM,

    // School
    SCHOOL_WRONG_NAME,
    DUPLICATE_GROUP_NAME,
    GROUP_NOT_FOUND,

    // TraineeMap
    DUPLICATE_TRAINEE,

    // TraineeBidiMap
    DUPLICATE_PASSPORT,
    PASSPORT_NOT_FOUND,

    // Для MatrixNonSimilarRows
    EMPTY_MATRIX
}