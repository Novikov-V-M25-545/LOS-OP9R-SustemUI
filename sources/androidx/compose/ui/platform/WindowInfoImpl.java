package androidx.compose.ui.platform;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.input.pointer.PointerKeyboardModifiers;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class WindowInfoImpl implements WindowInfo {
    public static final ParcelableSnapshotMutableState GlobalKeyboardModifiers;

    static {
        PointerKeyboardModifiers pointerKeyboardModifiers = new PointerKeyboardModifiers();
        pointerKeyboardModifiers.packedValue = 0;
        VarHandle.storeStoreFence();
        GlobalKeyboardModifiers = SnapshotStateKt.mutableStateOf$default(pointerKeyboardModifiers);
    }
}
