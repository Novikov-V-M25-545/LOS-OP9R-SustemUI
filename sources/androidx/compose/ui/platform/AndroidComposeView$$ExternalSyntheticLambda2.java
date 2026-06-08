package androidx.compose.ui.platform;

import android.view.ViewTreeObserver;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.input.InputMode;
import androidx.compose.ui.input.InputModeManagerImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidComposeView$$ExternalSyntheticLambda2 implements ViewTreeObserver.OnTouchModeChangeListener {
    public /* synthetic */ AndroidComposeView f$0;

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        InputModeManagerImpl inputModeManagerImpl = this.f$0._inputModeManager;
        int i = z ? 1 : 2;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = inputModeManagerImpl.inputMode$delegate;
        InputMode inputMode = new InputMode();
        inputMode.value = i;
        VarHandle.storeStoreFence();
        parcelableSnapshotMutableState.setValue(inputMode);
    }
}
