package il.ac.tau.cs.software1.starfleet.model;

import java.util.Comparator;

public class myShipComparator implements Comparator<Spaceship> {

    @Override
    public int compare(Spaceship a, Spaceship b) {
        int result = Integer.compare(b.getFirePower(), a.getFirePower());
        if (result != 0) {
            return result;
        }
        result = Integer.compare(b.getCommissionYear(), a.getCommissionYear());
        if (result != 0) {
            return result;
        }
        return a.getName().compareTo(b.getName());
    }
}
