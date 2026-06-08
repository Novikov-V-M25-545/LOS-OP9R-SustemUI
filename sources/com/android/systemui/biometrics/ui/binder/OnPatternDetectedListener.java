package com.android.systemui.biometrics.ui.binder;

import com.android.internal.widget.LockPatternView;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OnPatternDetectedListener implements LockPatternView.OnPatternListener {
    public CredentialPatternViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 onDetected;

    public final void onPatternDetected(List list, byte b) {
        this.onDetected.invoke(list, Byte.valueOf(b));
    }

    public final void onPatternCellAdded(List list) {
    }

    public final void onPatternCleared() {
    }

    public final void onPatternStart() {
    }
}
