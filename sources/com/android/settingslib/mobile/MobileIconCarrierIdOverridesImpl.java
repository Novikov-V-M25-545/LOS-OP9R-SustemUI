package com.android.settingslib.mobile;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Log;
import com.android.wm.shell.R;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MobileIconCarrierIdOverridesImpl {
    public static final Companion Companion = new Companion();
    public static final Map MAPPING;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public final Map parseNetworkIconOverrideTypedArray(TypedArray typedArray) {
            if (typedArray.length() % 2 != 0) {
                Log.w("MobileIconOverrides", "override must contain an even number of (key, value) entries. skipping");
                return MapsKt.emptyMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, typedArray.length()), 2);
            int i = intProgressionStep.first;
            int i2 = intProgressionStep.last;
            int i3 = intProgressionStep.step;
            if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
                while (true) {
                    String string = typedArray.getString(i);
                    int resourceId = typedArray.getResourceId(i + 1, 0);
                    if (string == null || resourceId == 0) {
                        Log.w("MobileIconOverrides", "Invalid override found. Skipping");
                    } else {
                        linkedHashMap.put(string, Integer.valueOf(resourceId));
                    }
                    if (i == i2) {
                        break;
                    }
                    i += i3;
                }
            }
            return linkedHashMap;
        }
    }

    static {
        Pair pair = new Pair(2032, Integer.valueOf(R.array.carrierId_2032_iconOverrides));
        MAPPING = Collections.singletonMap(pair.getFirst(), pair.getSecond());
    }

    public static int getOverrideFor(int i, Resources resources, String str) {
        Integer num = (Integer) MAPPING.get(Integer.valueOf(i));
        if (num == null) {
            return 0;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(num.intValue());
        Map networkIconOverrideTypedArray = Companion.parseNetworkIconOverrideTypedArray(typedArrayObtainTypedArray);
        typedArrayObtainTypedArray.recycle();
        Integer num2 = (Integer) networkIconOverrideTypedArray.get(str);
        if (num2 != null) {
            return num2.intValue();
        }
        return 0;
    }

    public static final Map parseNetworkIconOverrideTypedArray(TypedArray typedArray) {
        return Companion.parseNetworkIconOverrideTypedArray(typedArray);
    }
}
