package com.android.systemui.classifier;

import android.view.InputEvent;
import android.view.MotionEvent;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FalsingCollectorImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ FalsingDataProvider f$0;

    @Override // java.lang.Runnable
    public final void run() {
        FalsingDataProvider falsingDataProvider = this.f$0;
        if (falsingDataProvider.mRecentMotionEvents.mInputEvents.isEmpty()) {
            return;
        }
        TimeLimitedInputEventBuffer timeLimitedInputEventBuffer = falsingDataProvider.mRecentMotionEvents;
        int actionMasked = ((MotionEvent) ((InputEvent) ((ArrayList) timeLimitedInputEventBuffer.mInputEvents).get(timeLimitedInputEventBuffer.size() - 1))).getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            falsingDataProvider.completePriorGesture();
        }
    }
}
