package com.android.systemui.qs.customize;

import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileQueryHelper$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ TileQueryHelper f$0;
    public /* synthetic */ ArrayList f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        TileQueryHelper tileQueryHelper = this.f$0;
        ArrayList arrayList = this.f$1;
        boolean z = this.f$2;
        TileAdapter tileAdapter = tileQueryHelper.mListener;
        if (tileAdapter != null) {
            tileAdapter.mAllTiles = arrayList;
            tileAdapter.recalcSpecs();
        }
        tileQueryHelper.mFinished = z;
    }
}
