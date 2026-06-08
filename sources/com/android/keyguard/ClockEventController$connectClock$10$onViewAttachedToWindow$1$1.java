package com.android.keyguard;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.android.systemui.shared.regionsampling.RegionSampler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockEventController$connectClock$10$onViewAttachedToWindow$1$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ ViewGroup $frame;
    public /* synthetic */ ClockEventController$connectClock$10 this$0;
    public /* synthetic */ ClockEventController this$1;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int visibility = this.$frame.getVisibility();
        Integer num = this.this$0.pastVisibility;
        if (num != null && num.intValue() == visibility) {
            return;
        }
        this.this$0.pastVisibility = Integer.valueOf(visibility);
        if (visibility == 0) {
            RegionSampler regionSampler = this.this$1.smallRegionSampler;
            if (regionSampler != null) {
                regionSampler.stopRegionSampler();
            }
            RegionSampler regionSampler2 = this.this$1.smallRegionSampler;
            if (regionSampler2 != null) {
                regionSampler2.startRegionSampler();
            }
        }
    }
}
