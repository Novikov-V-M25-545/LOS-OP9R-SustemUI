package androidx.compose.ui.platform;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyWindowInfo implements WindowInfo {
    public final ParcelableSnapshotMutableState _containerSize;
    public ParcelableSnapshotMutableState isWindowFocused$delegate;
    public Function0 onInitializeContainerSize;

    public final boolean isWindowFocused() {
        return ((Boolean) this.isWindowFocused$delegate.getValue()).booleanValue();
    }
}
