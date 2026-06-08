package com.android.wm.shell.windowdecor.viewholder;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHeaderViewHolder$runOnAppChipGlobalLayout$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $runnable;

    public /* synthetic */ AppHeaderViewHolder$runOnAppChipGlobalLayout$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((Function0) this.$runnable).invoke();
                break;
            default:
                ((AppHeaderViewHolder) this.$runnable).maximizeWindowButton.sendAccessibilityEvent(8);
                break;
        }
    }
}
