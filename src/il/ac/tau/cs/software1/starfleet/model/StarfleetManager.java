package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in
	 * descending order by
	 * fire power, and then in descending order by commission year, and finally in
	 * ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear(Collection<Spaceship> fleet) {
		List<Spaceship> sortedFleet = new ArrayList<>(fleet);
		List<String> descShip = new ArrayList<>();
		Collections.sort(sortedFleet, new myShipComparator());
		for (int i = 0; i < sortedFleet.size(); i++) {
			descShip.add(sortedFleet.get(i).toString());
		}
		return descShip;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the
	 * number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> fleetShipCount = new TreeMap<>();
		for (Spaceship ship : fleet) {
			String className = ship.getClass().getSimpleName();
			fleetShipCount.put(className, fleetShipCount.getOrDefault(className, 0) + 1);
		}
		return fleetShipCount;
	}

	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of
	 * maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost(Collection<Spaceship> fleet) {
		int totalFleetMaintenanceCost = 0;
		for (Spaceship ship : fleet) {
			totalFleetMaintenanceCost += ship.getAnnualMaintenanceCost();
		}

		return totalFleetMaintenanceCost;
	}

	/**
	 * Returns a set containing the names of all the fleet's weapons installed on
	 * any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> weaponsfleet = new TreeSet<>();
		for (Spaceship ship : fleet) {
			if (ship instanceof myAbstractBattleship) {
				myAbstractBattleship battleship = (myAbstractBattleship) ship;
				for (Weapon weapon : battleship.getWeapon()) {
					weaponsfleet.add(weapon.getName());

				}
			}
		}

		return weaponsfleet;

	}

	/*
	 * Returns the total number of crew-members serving on board of the given
	 * fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's
	 * ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		float sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to
	 * his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> bestRankOfficers = new HashMap<>();
		for (Spaceship ship : fleet) {
			Officer bestOfficer = null;
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					Officer officer = (Officer) crewMember;
					if (bestOfficer == null || officer.getRank().compareTo(bestOfficer.getRank()) > 0) {
						bestOfficer = officer;
					}
				}
			}
			if (bestOfficer != null) {
				bestRankOfficers.put(bestOfficer, ship);
			}
		}
		return bestRankOfficers;
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of
	 * its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences,
	 * and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer
	 * has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
    Map<OfficerRank, Integer> rankCount = new HashMap<>();
    for (Spaceship ship : fleet) {
        for (CrewMember crewMember : ship.getCrewMembers()) {
            if (crewMember instanceof Officer) {
                Officer officer = (Officer) crewMember;
                OfficerRank rank = officer.getRank();
                rankCount.put(rank, rankCount.getOrDefault(rank, 0) + 1);
            }
        }
    }
    List<Map.Entry<OfficerRank, Integer>> sortedRanks = new ArrayList<>(rankCount.entrySet());
    Collections.sort(sortedRanks, new myRankPopularityComparator());
    return sortedRanks;
}
		
		

}
