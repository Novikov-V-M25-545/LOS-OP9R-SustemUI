package com.android.systemui.volume.dialog;

import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogPlugin$showCsdWarningDialog$2$dialog$1 implements Runnable {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ VolumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0 $onDismissed;

    @Override // java.lang.Runnable
    public final void run() {
        this.$onDismissed.invoke();
        if (this.$continuation.isCompleted()) {
            return;
        }
        this.$continuation.resumeWith(Unit.INSTANCE);
    }
}
