package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship {
    private List<Weapon> weapons;

    public myAbstractBattleship(String name, int commissionYear, float maximalSpeed,
            Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    public List<Weapon> getWeapon() {
        return weapons;
    }

    @Override
    public int getFirePower() {
        int sum = 0;
        for (Weapon weapon : weapons) {
            sum += weapon.getFirePower();
        }
        return super.getFirePower() + sum;
    }

    protected int getWeaponsCost() {
        int sum = 0;
        for (Weapon weapon : weapons) {
            sum += weapon.getAnnualMaintenanceCost();
        }
        return sum;
    }

    @Override
    public String toString() {
        return super.toString()
            + "\n\tWeaponArray=" + getWeapon();
    }
}
