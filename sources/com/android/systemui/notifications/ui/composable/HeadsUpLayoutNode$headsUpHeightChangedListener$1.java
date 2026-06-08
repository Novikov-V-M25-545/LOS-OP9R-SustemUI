package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.node.LayoutModifierNodeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpLayoutNode$headsUpHeightChangedListener$1 implements Runnable {
    public /* synthetic */ HeadsUpLayoutNode this$0;

    @Override // java.lang.Runnable
    public final void run() {
        HeadsUpLayoutNode headsUpLayoutNode = this.this$0;
        if (headsUpLayoutNode.isAttached) {
            LayoutModifierNodeKt.invalidateMeasurement(headsUpLayoutNode);
        }
    }
}
