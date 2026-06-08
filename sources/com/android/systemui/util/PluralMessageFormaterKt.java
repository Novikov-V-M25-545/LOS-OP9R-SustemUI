package com.android.systemui.util;

import android.content.res.Resources;
import android.util.PluralsMessageFormatter;
import java.util.Collections;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PluralMessageFormaterKt {
    public static final String icuMessageFormat(Resources resources, int i, int i2) {
        Pair pair = new Pair("count", Integer.valueOf(i2));
        return PluralsMessageFormatter.format(resources, Collections.singletonMap(pair.getFirst(), pair.getSecond()), i);
    }
}
