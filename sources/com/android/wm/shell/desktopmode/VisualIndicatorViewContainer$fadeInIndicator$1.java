package com.android.wm.shell.desktopmode;

import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.DesktopModeVisualIndicator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VisualIndicatorViewContainer$fadeInIndicator$1 implements Runnable {
    public /* synthetic */ int $displayId;
    public /* synthetic */ DisplayLayout $layout;
    public /* synthetic */ DesktopModeVisualIndicator.IndicatorType $type;
    public /* synthetic */ VisualIndicatorViewContainer this$0;

    @Override // java.lang.Runnable
    public final void run() {
        VisualIndicatorViewContainer visualIndicatorViewContainer = this.this$0;
        visualIndicatorViewContainer.fadeInIndicatorInternal(this.$layout, this.$type, this.$displayId, visualIndicatorViewContainer.snapEventHandler);
    }
}
