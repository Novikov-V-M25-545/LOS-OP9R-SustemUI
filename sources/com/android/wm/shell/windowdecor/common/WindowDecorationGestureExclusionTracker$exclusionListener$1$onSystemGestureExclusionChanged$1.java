package com.android.wm.shell.windowdecor.common;

import android.graphics.Region;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$1 implements Runnable {
    public /* synthetic */ int $displayId;
    public /* synthetic */ DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda2 $exclusionRegionChangedCallback;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Region $systemGestureExclusion;
    public /* synthetic */ WindowDecorationGestureExclusionTracker this$0;

    public /* synthetic */ WindowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((Region) this.this$0.exclusionRegions.get(Integer.valueOf(this.$displayId))).set(this.$systemGestureExclusion);
                this.$exclusionRegionChangedCallback.invoke(Integer.valueOf(this.$displayId), this.this$0.exclusionRegions.get(Integer.valueOf(this.$displayId)));
                break;
            default:
                this.this$0.exclusionRegion.set(this.$systemGestureExclusion);
                this.$exclusionRegionChangedCallback.invoke(Integer.valueOf(this.$displayId), this.this$0.exclusionRegion);
                break;
        }
    }
}
