package io.github.arhor.dnd.companion.domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;

@SuppressWarnings({"unused", "ArraysAsListWithZeroOrOneArgument"})
public class AttackPane {
    public boolean saveData;
    public char separator;
    public int weaponCount;
    public List<Weapon> weaponList;

    public class Weapon {
        public int abilityCode;
        public int attackMagicBonus;
        public int attackMiscBonus;
        public boolean damageAddAbility;
        public List<DamageDie> damageDice;
        public int damageMagicBonus;
        public int damageMiscBonus;
        public String name;
        public boolean proficient;
        public String range;
        public int totalDamageDice;
        public int type;

        public class DamageDie {
            public int number;
            public int size;

            public DamageDie() {
                this.number = 1;
                this.size = 6;
            }

            public DamageDie(int number, int size) {
                this.number = number;
                this.size = size;
            }

            public String print(char c) {
                return Integer.toString(this.number) + c + this.size;
            }
        }

        public Weapon() {
            this.name = "";
            this.range = "";
            this.type = 0;
            this.abilityCode = 0;
            this.attackMagicBonus = 0;
            this.attackMiscBonus = 0;
            this.damageMagicBonus = 0;
            this.damageMiscBonus = 0;
            this.proficient = true;
            this.damageAddAbility = true;
            this.totalDamageDice = 1;
            this.damageDice = new ArrayList<>(Arrays.asList(new DamageDie()));
        }

        public Weapon(String name, String range, int type, int abilityCode, int dieNumber, int dieSize) {
            this.name = name;
            this.range = range;
            setType(type);
            this.abilityCode = abilityCode;
            this.attackMagicBonus = 0;
            this.attackMiscBonus = 0;
            this.damageMagicBonus = 0;
            this.damageMiscBonus = 0;
            this.proficient = true;
            this.damageAddAbility = true;
            this.totalDamageDice = 1;
            this.damageDice = new ArrayList<>(Arrays.asList(new DamageDie(dieNumber, dieSize)));
        }

        public Weapon(List<String> list) throws NumberFormatException {
            if (list.size() < 10) {
                throw new NumberFormatException();
            }
            this.totalDamageDice = Integer.parseInt(list.get(10));
            if (list.size() == (this.totalDamageDice * 2) + 11) {
                this.name = list.get(0);
                this.range = list.get(1);
                setType(Integer.parseInt(list.get(2)));
                this.abilityCode = Integer.parseInt(list.get(3));
                this.attackMagicBonus = Integer.parseInt(list.get(4));
                this.attackMiscBonus = Integer.parseInt(list.get(5));
                this.damageMagicBonus = Integer.parseInt(list.get(6));
                this.damageMiscBonus = Integer.parseInt(list.get(7));
                this.proficient = AttackPane.this.fullParseBoolean(list.get(8));
                this.damageAddAbility = AttackPane.this.fullParseBoolean(list.get(9));
                this.damageDice = new ArrayList<>();
                for (int i = 0; i < this.totalDamageDice; i++) {
                    int i2 = i * 2;
                    this.damageDice.add(new DamageDie(Integer.parseInt(list.get(i2 + 11)), Integer.parseInt(list.get(i2 + 12))));
                }
            }
        }

        public void addDie(int i, int i2) {
            this.damageDice.add(new DamageDie(i, i2));
            this.totalDamageDice++;
        }

        public boolean setDie(int i, int i2, int i3) {
            if (i < 0 || this.damageDice.size() <= i) {
                return false;
            }
            this.damageDice.get(i).number = i2;
            this.damageDice.get(i).size = i3;
            return true;
        }

        public void resetDice() {
            this.damageDice = new ArrayList<>();
            this.totalDamageDice = 0;
        }

        public boolean removeDie(int i) {
            if (i < 0 || this.damageDice.size() <= i) {
                return false;
            }
            this.damageDice.remove(i);
            this.totalDamageDice--;
            return true;
        }

        public int getDieNumber(int i) {
            if (i < 0 || this.damageDice.size() <= i) {
                return -1;
            }
            return this.damageDice.get(i).number;
        }

        public void setDieNumber(int i, int i2) {
            if (i < 0 || this.damageDice.size() <= i) {
                return;
            }
            this.damageDice.get(i).number = i2;
        }

        public int getDieSize(int i) {
            if (i < 0 || this.damageDice.size() <= i) {
                return -1;
            }
            return this.damageDice.get(i).size;
        }

        public void setDieSize(int i, int i2) {
            if (i < 0 || this.damageDice.size() <= i) {
                return;
            }
            this.damageDice.get(i).size = i2;
        }

        public void setType(int i) {
            if (i < 0) {
                i = 0;
            }
            this.type = i;
        }

        public int getDamageType() {
            int i = this.type % 100;
            if (i < 99) {
                return i;
            }
            return -1;
        }

        public void setDamageType(int i) {
            if (i < 0) {
                i = 99;
            } else if (i > 98) {
                i = 98;
            }
            this.type = ((this.type / 100) * 100) + i;
        }

        public int getHandedType() {
            return (this.type % 1000) / 100;
        }

        public void setHandedType(int i) {
            if (i < 0) {
                i = 0;
            } else if (i > 9) {
                i = 9;
            }
            this.type = (getRangeType() * 1000) + (i * 100) + getDamageType();
        }

        public int getRangeType() {
            return this.type / 1000;
        }

        public void setRangeType(int i) {
            if (i < 0) {
                i = 0;
            } else if (i > 9) {
                i = 9;
            }
            this.type = (i * 1000) + (this.type % 1000);
        }

        public String print(char c) {
            StringJoiner result =
                    new StringJoiner(String.valueOf(c))
                            .add(this.name)
                            .add(this.range)
                            .add(String.valueOf(this.type))
                            .add(String.valueOf(this.abilityCode))
                            .add(String.valueOf(this.attackMagicBonus))
                            .add(String.valueOf(this.attackMiscBonus))
                            .add(String.valueOf(this.damageMagicBonus))
                            .add(String.valueOf(this.damageMiscBonus))
                            .add(String.valueOf(this.proficient))
                            .add(String.valueOf(this.damageAddAbility))
                            .add(String.valueOf(this.totalDamageDice));

            for (int i = 0; i < this.totalDamageDice; i++) {
                result.add(this.damageDice.get(i).print(c));
            }
            return result.toString();
        }
    }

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

    public void addWeapon(Weapon weaponVar) {
        this.weaponList.add(weaponVar);
        this.weaponCount++;
        this.saveData = true;
    }

    public void addWeapon(String str, String str2, int i, int i2, int i3, int i4) {
        addWeapon(new Weapon(str, str2, i, i2, i3, i4));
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

    private int safeParseInt(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public boolean fullParseBoolean(String str) {
        return Boolean.parseBoolean(str) || safeParseInt(str) > 0;
    }
}
