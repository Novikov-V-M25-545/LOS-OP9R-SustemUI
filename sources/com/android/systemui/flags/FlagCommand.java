package com.android.systemui.flags;

import androidx.activity.result.ActivityResultRegistry$register$3$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.commandline.Command;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlagCommand implements Command {
    public Map mAllFlags;
    public FeatureFlagsClassicDebug mFeatureFlags;
    public List mOffCommands;
    public List mOnCommands;
    public List mSetCommands;

    @Override // com.android.systemui.statusbar.commandline.Command
    public final void execute(PrintWriter printWriter, List list) {
        FeatureFlagsClassicDebug featureFlagsClassicDebug = this.mFeatureFlags;
        if (list.size() == 0) {
            printWriter.println("Error: no flag name supplied");
            help(printWriter);
            printWriter.println();
            printKnownFlags(printWriter);
            return;
        }
        boolean z = false;
        String str = (String) list.get(0);
        if (!this.mAllFlags.containsKey(str)) {
            printWriter.println("Unknown flag name: " + str);
            printWriter.println();
            printKnownFlags(printWriter);
            return;
        }
        Flag flag = (Flag) this.mAllFlags.get(str);
        String lowerCase = list.size() > 1 ? ((String) list.get(1)).toLowerCase() : "";
        if ("erase".equals(lowerCase) || "reset".equals(lowerCase)) {
            if (list.size() <= 2) {
                featureFlagsClassicDebug.eraseFlag(flag);
                return;
            } else {
                printWriter.println("Invalid number of arguments to reset a flag.");
                help(printWriter);
                return;
            }
        }
        boolean z2 = list.size() != 1;
        if ((flag instanceof BooleanFlag) || (flag instanceof ResourceBooleanFlag) || (flag instanceof SysPropBooleanFlag)) {
            if (list.size() > 2) {
                printWriter.println("Invalid number of arguments for a boolean flag.");
                help(printWriter);
                return;
            }
            boolean zIsBooleanFlagEnabled = isBooleanFlagEnabled(flag);
            if ("toggle".equals(lowerCase)) {
                z = !zIsBooleanFlagEnabled;
            } else if (this.mOnCommands.contains(lowerCase)) {
                z = true;
            } else if (!this.mOffCommands.contains(lowerCase)) {
                if (z2) {
                    printWriter.println("Invalid on/off argument supplied");
                    help(printWriter);
                    return;
                }
                z = zIsBooleanFlagEnabled;
            }
            printWriter.println("Flag " + str + " is " + z);
            printWriter.flush();
            if (z2) {
                featureFlagsClassicDebug.setBooleanFlagInternal(flag, z);
                return;
            }
            return;
        }
        boolean z3 = flag instanceof StringFlag;
        if (z3) {
            if (!z2) {
                StringBuilder sbM = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("Flag ", str, " is ");
                sbM.append(getStringFlag(flag));
                printWriter.println(sbM.toString());
                return;
            }
            if (list.size() != 3) {
                printWriter.println("Invalid number of arguments a StringFlag.");
                help(printWriter);
                return;
            }
            if (!this.mSetCommands.contains(lowerCase)) {
                printWriter.println("Unknown command: " + lowerCase);
                help(printWriter);
                return;
            }
            printWriter.println("Setting Flag " + str + " to " + ((String) list.get(2)));
            printWriter.flush();
            String str2 = (String) list.get(2);
            featureFlagsClassicDebug.getClass();
            if (!z3) {
                throw new IllegalArgumentException("Unknown flag type");
            }
            featureFlagsClassicDebug.setFlagValue(((StringFlag) flag).name, str2, StringFlagSerializer.INSTANCE);
            return;
        }
        boolean z4 = flag instanceof IntFlag;
        if (z4) {
            if (!z2) {
                StringBuilder sbM2 = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("Flag ", str, " is ");
                sbM2.append(getIntFlag(flag));
                printWriter.println(sbM2.toString());
                return;
            }
            if (list.size() != 3) {
                printWriter.println("Invalid number of arguments for an IntFlag.");
                help(printWriter);
                return;
            }
            if (!this.mSetCommands.contains(lowerCase)) {
                printWriter.println("Unknown command: " + lowerCase);
                help(printWriter);
                return;
            }
            int i = Integer.parseInt((String) list.get(2));
            printWriter.println("Setting Flag " + str + " to " + i);
            printWriter.flush();
            featureFlagsClassicDebug.getClass();
            if (!z4) {
                throw new IllegalArgumentException("Unknown flag type");
            }
            featureFlagsClassicDebug.setFlagValue(((IntFlag) flag).name, Integer.valueOf(i), IntFlagSerializer.INSTANCE);
        }
    }

    public final int getIntFlag(Flag flag) {
        Object flagValue;
        if (!(flag instanceof IntFlag)) {
            return 0;
        }
        FeatureFlagsClassicDebug featureFlagsClassicDebug = this.mFeatureFlags;
        IntFlag intFlag = (IntFlag) flag;
        featureFlagsClassicDebug.getClass();
        String str = intFlag.name;
        Integer num = (Integer) featureFlagsClassicDebug.mIntFlagCache.get(str);
        if (num == null) {
            Object objValueOf = Integer.valueOf(intFlag.f24default);
            try {
                flagValue = featureFlagsClassicDebug.mFlagManager.readFlagValue(str, IntFlagSerializer.INSTANCE);
            } catch (Exception unused) {
                featureFlagsClassicDebug.eraseInternal(str);
                flagValue = null;
            }
            if (flagValue != null) {
                objValueOf = flagValue;
            }
            num = (Integer) objValueOf;
            featureFlagsClassicDebug.mIntFlagCache.put(str, num);
        }
        return num.intValue();
    }

    public final String getStringFlag(Flag flag) {
        Object flagValue;
        if (!(flag instanceof StringFlag)) {
            return "";
        }
        FeatureFlagsClassicDebug featureFlagsClassicDebug = this.mFeatureFlags;
        StringFlag stringFlag = (StringFlag) flag;
        featureFlagsClassicDebug.getClass();
        String str = stringFlag.name;
        String str2 = (String) featureFlagsClassicDebug.mStringFlagCache.get(str);
        if (str2 != null) {
            return str2;
        }
        Object obj = stringFlag.f25default;
        try {
            flagValue = featureFlagsClassicDebug.mFlagManager.readFlagValue(str, StringFlagSerializer.INSTANCE);
        } catch (Exception unused) {
            featureFlagsClassicDebug.eraseInternal(str);
            flagValue = null;
        }
        if (flagValue != null) {
            obj = flagValue;
        }
        String str3 = (String) obj;
        featureFlagsClassicDebug.mStringFlagCache.put(str, str3);
        return str3;
    }

    public final void help(PrintWriter printWriter) {
        printWriter.println("Usage: adb shell cmd statusbar flag <id> [options]");
        printWriter.println();
        printWriter.println("  Boolean Flag Options: [true|false|1|0|on|off|enable|disable|toggle|erase|reset]");
        printWriter.println("  String Flag Options: [set|put \"<value>\"]");
        printWriter.println("  Int Flag Options: [set|put <value>]");
        printWriter.println();
        printWriter.println("The id can either be a numeric integer or the corresponding field name");
        printWriter.println("If no argument is supplied after the id, the flags runtime value is output");
    }

    public final boolean isBooleanFlagEnabled(Flag flag) {
        FeatureFlagsClassicDebug featureFlagsClassicDebug = this.mFeatureFlags;
        if (flag instanceof ReleasedFlag) {
            return featureFlagsClassicDebug.isEnabledInternal((ReleasedFlag) flag);
        }
        if (flag instanceof UnreleasedFlag) {
            return featureFlagsClassicDebug.isEnabledInternal((UnreleasedFlag) flag);
        }
        if (flag instanceof ResourceBooleanFlag) {
            return featureFlagsClassicDebug.isEnabled((ResourceBooleanFlag) flag);
        }
        if (flag instanceof SysPropBooleanFlag) {
            return featureFlagsClassicDebug.isEnabled((SysPropBooleanFlag) flag);
        }
        return false;
    }

    public final void printKnownFlags(PrintWriter printWriter) {
        FlagsFactory flagsFactory = FlagsFactory.INSTANCE;
        Map map = FlagsFactory.flagMap;
        map.containsKey(Flags.NULL_FLAG.name);
        Iterator it = map.keySet().iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((String) it.next()).length());
        }
        printWriter.println("Known Flags:");
        printWriter.print("Flag Name");
        for (int i = 0; i < iMax - 8; i++) {
            printWriter.print(" ");
        }
        printWriter.print(" Value  ");
        printWriter.println(" Teamfood?");
        for (int i2 = 0; i2 < iMax; i2++) {
            printWriter.print("=");
        }
        printWriter.println(" ======= ===========");
        for (String str : map.keySet()) {
            Flag flag = (Flag) map.get(str);
            if (this.mAllFlags.containsKey(flag.getName())) {
                printWriter.print(str);
                int length = str.length();
                for (int i3 = 0; i3 < (iMax - length) + 1; i3++) {
                    printWriter.print(" ");
                }
                printWriter.print(" ");
                boolean z = flag instanceof BooleanFlag;
                if (z || (flag instanceof ResourceBooleanFlag) || (flag instanceof SysPropBooleanFlag)) {
                    boolean zIsBooleanFlagEnabled = isBooleanFlagEnabled(flag);
                    printWriter.print(zIsBooleanFlagEnabled);
                    if (zIsBooleanFlagEnabled) {
                        printWriter.print("    ");
                    } else {
                        printWriter.print("   ");
                    }
                    Boolean boolValueOf = !z ? null : Boolean.valueOf(flag.getTeamfood());
                    if (boolValueOf != null) {
                        printWriter.print(boolValueOf);
                    }
                    printWriter.println();
                } else if (flag instanceof StringFlag) {
                    printWriter.println(getStringFlag(flag));
                } else if (flag instanceof IntFlag) {
                    printWriter.println(getIntFlag(flag));
                } else {
                    printWriter.println("<unknown flag type>");
                }
            }
        }
    }
}
