package androidx.compose.ui.platform;

import androidx.compose.runtime.collection.MutableVector;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InputMethodSession {
    public MutableVector connections;
    public boolean disposed;
    public Object lock;
    public Function0 onAllConnectionsClosed;
    public PlatformTextInputMethodRequest request;
}
