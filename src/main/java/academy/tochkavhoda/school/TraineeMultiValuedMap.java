package academy.tochkavhoda.school;

import org.apache.commons.collections4.MultiValuedMap;
import org.apache.commons.collections4.multimap.HashSetValuedHashMap;

import java.util.Collection;

public class TraineeMultiValuedMap {
    private MultiValuedMap<Integer, Trainee> multiMap;

    public TraineeMultiValuedMap() {
        this.multiMap = new HashSetValuedHashMap<>();
    }

    public boolean addTrainee(Trainee trainee) {
        return multiMap.put(trainee.getRating(), trainee);
    }

    public boolean removeTrainee(Trainee trainee) {
        return multiMap.removeMapping(trainee.getRating(), trainee);
    }

    public Collection<Trainee> getTraineesByRating(int rating) {
        return multiMap.get(rating);
    }

    public boolean hasAnyBodyRating(int rating) {
        return !multiMap.get(rating).isEmpty();
    }

    public int getTraineesCount() {
        return multiMap.size();
    }
}