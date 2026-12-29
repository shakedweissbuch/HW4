package il.ac.tau.cs.software1.starfleet.model;

import java.util.Comparator;
import java.util.Map;

public class myRankPopularityComparator implements Comparator<Map.Entry<OfficerRank, Integer>> {

    @Override
    public int compare(Map.Entry<OfficerRank, Integer> a, Map.Entry<OfficerRank, Integer> b) {
        int result = Integer.compare(a.getValue(), b.getValue());
        if (result != 0) {
            return result;
        }
        return a.getKey().compareTo(b.getKey());
    }
}
