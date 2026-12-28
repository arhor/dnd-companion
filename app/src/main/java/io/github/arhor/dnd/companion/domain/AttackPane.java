package io.github.arhor.dnd.companion.domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SuppressWarnings({"unused"})
public class AttackPane {
    public boolean saveData;
    public char separator;
    public int weaponCount;
    public List<Weapon> weaponList;


    public AttackPane() {
        this.separator = (char) 8864;
        this.weaponList = new ArrayList<>();
        this.weaponCount = 0;
        this.saveData = true;
    }

    public AttackPane(String str) {
        int iSafeParseInt;
        boolean z;
        this.separator = (char) 8864;
        if (str != null) {
            this.weaponList = new ArrayList<>();

            List<String> arrayList = new ArrayList<>(Arrays.asList(str.split(String.valueOf(this.separator))));
            if (arrayList.isEmpty()) {
                iSafeParseInt = 0;
                z = false;
            } else {
                iSafeParseInt = safeParseInt(arrayList.get(0));
                if (iSafeParseInt >= 100) {
                    iSafeParseInt /= 100;
                    z = true;
                } else {
                    z = false;
                }
            }
            arrayList.remove(0);
            int i = 0;
            while (i < iSafeParseInt) {
                if (arrayList.size() >= 11) {
                    int iSafeParseInt2 = safeParseInt(arrayList.get(10));
                    Weapon weaponVar = new Weapon(arrayList.subList(0, (iSafeParseInt2 * 2) + 11));
                    iSafeParseInt2 = z ? 4 : iSafeParseInt2;
                    if ((iSafeParseInt2 * 2) > -11) {
                        arrayList.
                            subList(0, (iSafeParseInt2 * 2) + 11)
                            .clear();
                    }
                    addWeapon(weaponVar);
                } else {
                    i = iSafeParseInt;
                }
                i++;
            }
            this.saveData = false;
            return;
        }
        this.weaponList = new ArrayList<>();
        this.weaponCount = 0;
        this.saveData = true;
    }

    private static int safeParseInt(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static boolean fullParseBoolean(String str) {
        return Boolean.parseBoolean(str) || safeParseInt(str) > 0;
    }

    public void addWeapon(Weapon weaponVar) {
        this.weaponList.add(weaponVar);
        this.weaponCount++;
        this.saveData = true;
    }

    public void addWeapon(String name, String range, int type, int abilityCode, int dieNumber, int dieSize) {
        addWeapon(
            new Weapon(
                name,
                range,
                type,
                abilityCode,
                dieNumber,
                dieSize
            )
        );
    }

    public void addWeapon(String str, String str2, int i, int i2, int i3, int i4, int i5, int i6) {
        Weapon weaponVar = new Weapon(str, str2, i, i2, i3, i4);
        weaponVar.setHandedType(i5);
        weaponVar.setRangeType(i6);
        addWeapon(weaponVar);
    }

    public void addWeapon() {
        addWeapon(new Weapon());
    }

    public Weapon getWeapon(int i) {
        if (i < 0 || this.weaponList.size() <= i) {
            return null;
        }
        return this.weaponList.get(i);
    }

    public void removeWeapon(int i) {
        if (i < 0 || this.weaponList.size() <= i) {
            return;
        }
        this.weaponList.remove(i);
        this.weaponCount--;
        this.saveData = true;
    }

    public int getWeaponCount() {
        return this.weaponCount;
    }

    public String getWeaponName(int i) {
        if (i < 0 || this.weaponList.size() <= i) {
            return "";
        }
        return this.weaponList.get(i).name;
    }

    public void setWeaponName(int i, String str) {
        if (i < 0 || this.weaponList.size() <= i) {
            return;
        }
        this.weaponList.get(i).name = str;
        this.saveData = true;
    }

    public void setWeaponRange(int i, String str) {
        if (i < 0 || this.weaponList.size() <= i) {
            return;
        }
        this.weaponList.get(i).range = str;
        this.saveData = true;
    }

    public void setWeaponDamageType(int i, int i2) {
        if (i < 0 || this.weaponList.size() <= i) {
            return;
        }
        this.weaponList.get(i).setDamageType(i2);
        this.saveData = true;
    }

    public void setWeaponRangeType(int i, int i2) {
        if (i < 0 || this.weaponList.size() <= i) {
            return;
        }
        this.weaponList.get(i).setRangeType(i2);
        this.saveData = true;
    }

    public void setWeaponHandedType(int i, int i2) {
        if (i < 0 || this.weaponList.size() <= i) {
            return;
        }
        this.weaponList.get(i).setHandedType(i2);
        this.saveData = true;
    }

    public void setWeaponAbility(int i, int i2) {
        if (i < 0 || this.weaponList.size() <= i) {
            return;
        }
        this.weaponList.get(i).abilityCode = i2;
        this.saveData = true;
    }

    public void setWeaponAttackBonus(int i, int i2, int i3) {
        if (i < 0 || this.weaponList.size() <= i) {
            return;
        }
        this.saveData = true;
        if (i2 == 0) {
            this.weaponList.get(i).attackMagicBonus = i3;
        } else {
            this.weaponList.get(i).attackMiscBonus = i3;
        }
    }

    public void setWeaponDamageBonus(int i, int i2, int i3) {
        if (i < 0 || this.weaponList.size() <= i) {
            return;
        }
        this.saveData = true;
        if (i2 == 0) {
            this.weaponList.get(i).damageMagicBonus = i3;
        } else {
            this.weaponList.get(i).damageMiscBonus = i3;
        }
    }

    public boolean setWeaponDice(int i, int i2, int i3, int i4) {
        if (i < 0 || this.weaponList.size() <= i) {
            return false;
        }
        this.saveData = true;
        return this.weaponList.get(i).setDie(i2, i3, i4);
    }

    public int getWeaponDieNumber(int i) {
        if (i < 0 || this.weaponList.size() <= i) {
            return 0;
        }
        return this.weaponList.get(i).getDieNumber(0);
    }

    public void setWeaponDieNumber(int i, int i2) {
        if (i < 0 || this.weaponList.size() <= i) {
            return;
        }
        this.saveData = true;
        this.weaponList.get(i).setDieNumber(0, i2);
    }

    public int getWeaponDieSize(int i) {
        if (i < 0 || this.weaponList.size() <= i) {
            return 0;
        }
        return this.weaponList.get(i).getDieSize(0);
    }

    public void setWeaponDieSize(int i, int i2) {
        if (i < 0 || this.weaponList.size() <= i) {
            return;
        }
        this.saveData = true;
        this.weaponList.get(i).setDieSize(0, i2);
    }

    public boolean addWeaponDie(int i, int i2, int i3) {
        if (i < 0 || this.weaponList.size() <= i) {
            return false;
        }
        this.saveData = true;
        this.weaponList.get(i).addDie(i2, i3);
        return true;
    }

    public void resetWeaponDice(int i) {
        if (i < 0 || this.weaponList.size() <= i) {
            return;
        }
        this.saveData = true;
        this.weaponList.get(i).resetDice();
    }

    public void setWeaponProficient(int i, boolean z) {
        if (i < 0 || this.weaponList.size() <= i) {
            return;
        }
        this.saveData = true;
        this.weaponList.get(i).proficient = z;
    }

    public void setWeaponAbilityToDamage(int i, boolean z) {
        if (i < 0 || this.weaponList.size() <= i) {
            return;
        }
        this.saveData = true;
        this.weaponList.get(i).damageAddAbility = z;
    }

    public String print(boolean z) {
        if (z) {
            this.saveData = false;
        }
        StringBuilder string = new StringBuilder(Integer.toString(this.weaponCount));
        for (int i = 0; i < this.weaponCount; i++) {
            string.append(this.separator).append(this.weaponList.get(i).print(this.separator));
        }
        return string.toString();
    }
}
