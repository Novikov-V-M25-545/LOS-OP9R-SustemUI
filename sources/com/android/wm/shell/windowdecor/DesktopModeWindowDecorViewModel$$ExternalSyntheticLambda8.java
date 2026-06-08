package com.android.wm.shell.windowdecor;

import android.graphics.Region;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda8 implements Consumer {
    public /* synthetic */ int f$0;
    public /* synthetic */ Region f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f$0;
        Region region = this.f$1;
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) obj;
        if (windowDecorationWrapper.getTaskInfo().displayId == i) {
            windowDecorationWrapper.onExclusionRegionChanged(region);
        }
    }
}
