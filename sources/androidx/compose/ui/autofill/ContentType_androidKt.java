package androidx.compose.ui.autofill;

import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ContentType_androidKt {
    public static final AndroidContentType ContentType(String str) {
        Set setSingleton = Collections.singleton(str);
        AndroidContentType androidContentType = new AndroidContentType();
        androidContentType.androidAutofillHints = setSingleton;
        VarHandle.storeStoreFence();
        return androidContentType;
    }
}
