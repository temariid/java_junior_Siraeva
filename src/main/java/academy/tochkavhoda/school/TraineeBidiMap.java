package academy.tochkavhoda.school;

import org.apache.commons.collections4.BidiMap;
import org.apache.commons.collections4.bidimap.DualHashBidiMap;

import java.util.HashSet;
import java.util.Set;

public class TraineeBidiMap {
    private BidiMap<String, Trainee> bidiMap;

    public TraineeBidiMap() {
        this.bidiMap = new DualHashBidiMap<>();
    }

    public void addTrainee(Trainee trainee, String passport) throws TrainingException {
        if (bidiMap.containsValue(trainee)) {
            throw new TrainingException(TrainingErrorCode.DUPLICATE_TRAINEE);
        }
        if (bidiMap.containsKey(passport)) {
            throw new TrainingException(TrainingErrorCode.DUPLICATE_PASSPORT);
        }
        bidiMap.put(passport, trainee);
    }

    public void replaceTraineePassport(Trainee trainee, String passport) throws TrainingException {
        // Проверяем, существует ли студент
        if (!bidiMap.containsValue(trainee)) {
            throw new TrainingException(TrainingErrorCode.TRAINEE_NOT_FOUND);
        }

        // Получаем старый паспорт
        String oldPassport = bidiMap.getKey(trainee);

        // Если новый паспорт совпадает со старым
        if (oldPassport.equals(passport)) {
            throw new TrainingException(TrainingErrorCode.DUPLICATE_PASSPORT);
        }

        // Если паспорт уже принадлежит кому-то другому
        if (bidiMap.containsKey(passport)) {
            throw new TrainingException(TrainingErrorCode.DUPLICATE_PASSPORT);
        }

        // Удаляем старую запись и добавляем новую
        bidiMap.remove(oldPassport);
        bidiMap.put(passport, trainee);
    }

    public void removeTrainee(Trainee trainee) throws TrainingException {
        if (!bidiMap.containsValue(trainee)) {
            throw new TrainingException(TrainingErrorCode.TRAINEE_NOT_FOUND);
        }
        String passport = bidiMap.getKey(trainee);
        bidiMap.remove(passport);
    }

    public void removeTraineeByPassport(String passport) throws TrainingException {
        if (!bidiMap.containsKey(passport)) {
            throw new TrainingException(TrainingErrorCode.PASSPORT_NOT_FOUND);
        }
        bidiMap.remove(passport);
    }

    public Trainee getTraineeByPassport(String passport) throws TrainingException {
        if (!bidiMap.containsKey(passport)) {
            throw new TrainingException(TrainingErrorCode.PASSPORT_NOT_FOUND);
        }
        return bidiMap.get(passport);
    }

    public String getPassportByTrainee(Trainee trainee) throws TrainingException {
        if (!bidiMap.containsValue(trainee)) {
            throw new TrainingException(TrainingErrorCode.TRAINEE_NOT_FOUND);
        }
        return bidiMap.getKey(trainee);
    }

    public Set<Trainee> getAllTrainees() {
        return new HashSet<>(bidiMap.values());
    }

    public Set<String> getAllPassports() {
        return new HashSet<>(bidiMap.keySet());
    }

    public boolean hasAnybodyPassport(String passport) {
        return bidiMap.containsKey(passport);
    }

    public int getTraineesCount() {
        return bidiMap.size();
    }
}