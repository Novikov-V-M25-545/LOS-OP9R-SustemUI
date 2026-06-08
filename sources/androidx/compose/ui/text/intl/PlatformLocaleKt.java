package androidx.compose.ui.text.intl;

import androidx.compose.ui.text.platform.SynchronizedObject;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PlatformLocaleKt {
    public static final AndroidLocaleDelegateAPI24 platformLocaleDelegate;

    static {
        AndroidLocaleDelegateAPI24 androidLocaleDelegateAPI24 = new AndroidLocaleDelegateAPI24();
        androidLocaleDelegateAPI24.lock = new SynchronizedObject();
        VarHandle.storeStoreFence();
        platformLocaleDelegate = androidLocaleDelegateAPI24;
    }
}
