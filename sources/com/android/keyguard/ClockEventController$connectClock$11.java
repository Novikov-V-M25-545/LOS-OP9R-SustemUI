package com.android.keyguard;

import android.view.View;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockEventController$connectClock$11 implements View.OnAttachStateChangeListener {
    public /* synthetic */ ClockController $clock;
    public /* synthetic */ ClockEventController this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.$clock.getEvents().onTimeFormatChanged(ClockEventController.getTimeFormatKind$default(this.this$0));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
