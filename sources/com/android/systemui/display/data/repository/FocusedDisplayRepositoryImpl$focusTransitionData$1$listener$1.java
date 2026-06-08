package com.android.systemui.display.data.repository;

import android.app.ActivityManager;
import com.android.wm.shell.shared.FocusTransitionListener;
import kotlin.Pair;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FocusedDisplayRepositoryImpl$focusTransitionData$1$listener$1 implements FocusTransitionListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public int displayId;
    public ActivityManager.RunningTaskInfo taskInfo;

    @Override // com.android.wm.shell.shared.FocusTransitionListener
    public final void onFocusedDisplayChanged(int i) {
        this.displayId = i;
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(new Pair(Integer.valueOf(i), this.taskInfo));
    }

    @Override // com.android.wm.shell.shared.FocusTransitionListener
    public final void onFocusedTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
        if (z2) {
            this.taskInfo = runningTaskInfo;
            ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(new Pair(Integer.valueOf(this.displayId), runningTaskInfo));
        }
    }
}
