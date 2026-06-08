package com.android.wm.shell.windowdecor;

import android.graphics.Region;
import com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CaptionWindowDecorViewModel$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ CaptionWindowDecorViewModel.AnonymousClass1 f$0;
    public /* synthetic */ Region f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        CaptionWindowDecorViewModel.AnonymousClass1 anonymousClass1 = this.f$0;
        Region region = this.f$1;
        int i = this.f$2;
        CaptionWindowDecorViewModel.this.mExclusionRegion.set(region);
        CaptionWindowDecorViewModel captionWindowDecorViewModel = CaptionWindowDecorViewModel.this;
        Region region2 = captionWindowDecorViewModel.mExclusionRegion;
        int size = captionWindowDecorViewModel.mWindowDecorByTaskId.size();
        for (int i2 = 0; i2 < size; i2++) {
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) captionWindowDecorViewModel.mWindowDecorByTaskId.valueAt(i2);
            if (windowDecorationWrapper.getTaskInfo().displayId == i) {
                windowDecorationWrapper.onExclusionRegionChanged(region2);
            }
        }
    }
}
