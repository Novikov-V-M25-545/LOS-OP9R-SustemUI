package com.android.keyguard;

import android.view.ViewTreeObserver;
import com.android.keyguard.ClockEventController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockEventController$TimeListener$predrawListener$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ ClockEventController.TimeListener this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.this$0.clockFace.getEvents().onTimeTick();
        return true;
    }
}
