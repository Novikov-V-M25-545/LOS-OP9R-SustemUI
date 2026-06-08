package com.android.app.displaylib;

import android.util.Log;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface PerDisplayRepository {
    Object get(int i);

    String getDebugName();

    default Object getOrDefault(int i) {
        Object obj = get(i);
        if (obj != null) {
            return obj;
        }
        Log.e("PerDisplayRepository", StringsKt__IndentKt.trimMargin$default("<" + getDebugName() + "> getOrDefault: instance for display with id " + i + " returned \n                    |null. The display likely doesn't exist anymore. Returning an instance for the \n                    |default display."));
        Object obj2 = get(0);
        obj2.getClass();
        return obj2;
    }
}
