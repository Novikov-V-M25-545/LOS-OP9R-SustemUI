package com.android.systemui.flags;

import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlagsFactory {
    public static final FlagsFactory INSTANCE = null;
    public static final Map flagMap = new LinkedHashMap();

    public static void checkForDupesAndAdd(Flag flag) {
        Map map = flagMap;
        if (!map.containsKey(flag.getName())) {
            map.put(flag.getName(), flag);
            return;
        }
        throw new IllegalArgumentException("Name {" + flag + ".name} is already registered");
    }

    public static ReleasedFlag releasedFlag$default(String str) {
        ReleasedFlag releasedFlag = new ReleasedFlag(str, "systemui", false);
        checkForDupesAndAdd(releasedFlag);
        return releasedFlag;
    }

    public static ResourceBooleanFlag resourceBooleanFlag$default(int i, String str) {
        ResourceBooleanFlag resourceBooleanFlag = new ResourceBooleanFlag();
        resourceBooleanFlag.name = str;
        resourceBooleanFlag.resourceId = i;
        VarHandle.storeStoreFence();
        checkForDupesAndAdd(resourceBooleanFlag);
        return resourceBooleanFlag;
    }

    public static SysPropBooleanFlag sysPropBooleanFlag$default(String str, boolean z) {
        SysPropBooleanFlag sysPropBooleanFlag = new SysPropBooleanFlag();
        sysPropBooleanFlag.name = str;
        sysPropBooleanFlag.f26default = z;
        VarHandle.storeStoreFence();
        checkForDupesAndAdd(sysPropBooleanFlag);
        return sysPropBooleanFlag;
    }

    public static UnreleasedFlag unreleasedFlag$default(int i, String str) {
        UnreleasedFlag unreleasedFlag = new UnreleasedFlag(str, "systemui", false, false);
        checkForDupesAndAdd(unreleasedFlag);
        return unreleasedFlag;
    }
}
