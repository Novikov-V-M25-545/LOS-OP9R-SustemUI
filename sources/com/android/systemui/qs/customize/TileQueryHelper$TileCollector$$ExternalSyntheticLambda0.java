package com.android.systemui.qs.customize;

import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.customize.TileQueryHelper;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileQueryHelper$TileCollector$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ TileQueryHelper.TileCollector f$0;

    @Override // java.lang.Runnable
    public final void run() {
        TileQueryHelper.TileCollector tileCollector = this.f$0;
        TileQueryHelper tileQueryHelper = tileCollector.this$0;
        tileQueryHelper.getClass();
        ArrayList arrayList = new ArrayList(tileQueryHelper.mTiles);
        Executor executor = tileQueryHelper.mMainExecutor;
        TileQueryHelper$$ExternalSyntheticLambda1 tileQueryHelper$$ExternalSyntheticLambda1 = new TileQueryHelper$$ExternalSyntheticLambda1();
        tileQueryHelper$$ExternalSyntheticLambda1.f$0 = tileQueryHelper;
        tileQueryHelper$$ExternalSyntheticLambda1.f$1 = arrayList;
        tileQueryHelper$$ExternalSyntheticLambda1.f$2 = false;
        VarHandle.storeStoreFence();
        executor.execute(tileQueryHelper$$ExternalSyntheticLambda1);
        QSHostAdapter qSHostAdapter = tileCollector.mQSHost;
        Executor executor2 = tileQueryHelper.mBgExecutor;
        TileQueryHelper$$ExternalSyntheticLambda0 tileQueryHelper$$ExternalSyntheticLambda0 = new TileQueryHelper$$ExternalSyntheticLambda0();
        tileQueryHelper$$ExternalSyntheticLambda0.f$0 = tileQueryHelper;
        tileQueryHelper$$ExternalSyntheticLambda0.f$1 = qSHostAdapter;
        VarHandle.storeStoreFence();
        executor2.execute(tileQueryHelper$$ExternalSyntheticLambda0);
    }
}
