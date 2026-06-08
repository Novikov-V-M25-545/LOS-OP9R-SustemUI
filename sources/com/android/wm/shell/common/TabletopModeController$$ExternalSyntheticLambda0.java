package com.android.wm.shell.common;

import com.android.wm.shell.common.TabletopModeController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TabletopModeController$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ boolean f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((TabletopModeController.OnTabletopModeChangedListener) obj).onTabletopModeChanged(this.f$0);
    }
}
