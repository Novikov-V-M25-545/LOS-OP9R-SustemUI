package com.android.wm.shell.compatui.letterbox;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxUtils$Maps {
    public static final LetterboxUtils$Maps INSTANCE = null;

    public static void runOnItem$default(Map map, Object obj, Function1 function1, Function2 function2, int i) {
        if ((i & 2) != 0) {
            function1 = new LetterboxUtils$Maps$$ExternalSyntheticLambda0();
        }
        if ((i & 4) != 0) {
            function2 = new LetterboxUtils$Maps$$ExternalSyntheticLambda1();
        }
        Object obj2 = map.get(obj);
        if (obj2 != null) {
            function1.invoke(obj2);
        } else {
            function2.invoke(obj, map);
        }
    }
}
