package com.android.wm.shell.desktopmode;

import android.hardware.display.DisplayTopology;
import com.android.wm.shell.common.DisplayController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VisualIndicatorUpdateScheduler$displayTopologyListener$1 implements DisplayController.OnDisplaysChangedListener {
    public /* synthetic */ VisualIndicatorUpdateScheduler this$0;

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onTopologyChanged(DisplayTopology displayTopology) {
        this.this$0.displayTopologyGraph = displayTopology != null ? displayTopology.getGraph() : null;
    }
}
