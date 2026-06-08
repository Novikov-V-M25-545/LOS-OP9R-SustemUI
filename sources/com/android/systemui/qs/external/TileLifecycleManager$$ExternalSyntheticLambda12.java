package com.android.systemui.qs.external;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileLifecycleManager$$ExternalSyntheticLambda12 implements Consumer {
    public /* synthetic */ TileLifecycleManager f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        TileLifecycleManager tileLifecycleManager = this.f$0;
        tileLifecycleManager.getClass();
        ((QSTileServiceWrapper) obj).mService.asBinder().unlinkToDeath(tileLifecycleManager, 0);
    }
}
