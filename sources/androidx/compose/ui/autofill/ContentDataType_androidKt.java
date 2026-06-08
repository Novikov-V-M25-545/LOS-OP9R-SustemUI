package androidx.compose.ui.autofill;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ContentDataType_androidKt {
    public static final AndroidContentDataType ContentDataType(int i) {
        AndroidContentDataType androidContentDataType = new AndroidContentDataType();
        androidContentDataType.androidAutofillType = i;
        VarHandle.storeStoreFence();
        return androidContentDataType;
    }
}
