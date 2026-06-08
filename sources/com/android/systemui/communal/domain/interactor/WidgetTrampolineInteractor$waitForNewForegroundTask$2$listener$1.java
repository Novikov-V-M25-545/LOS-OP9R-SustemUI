package com.android.systemui.communal.domain.interactor;

import android.app.ActivityManager;
import com.android.systemui.shared.system.TaskStackChangeListener;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WidgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1 implements TaskStackChangeListener {
    public /* synthetic */ CancellableContinuationImpl $cont;

    @Override // com.android.systemui.shared.system.TaskStackChangeListener
    public final void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        CancellableContinuationImpl cancellableContinuationImpl = this.$cont;
        if (cancellableContinuationImpl.isCompleted()) {
            return;
        }
        cancellableContinuationImpl.resume(null);
    }
}
