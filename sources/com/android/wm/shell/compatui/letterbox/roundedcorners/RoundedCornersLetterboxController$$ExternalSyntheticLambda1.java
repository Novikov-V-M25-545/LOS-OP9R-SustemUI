package com.android.wm.shell.compatui.letterbox.roundedcorners;

import android.graphics.Rect;
import android.view.SurfaceControlViewHost;
import com.android.wm.shell.common.SyncTransactionQueue;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RoundedCornersLetterboxController$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Rect f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Rect rect = this.f$0;
        RoundedCornersSurface roundedCornersSurface = (RoundedCornersSurface) obj;
        if (roundedCornersSurface.leash != null) {
            roundedCornersSurface.letterboxBounds.set(rect);
            SyncTransactionQueue syncTransactionQueue = roundedCornersSurface.syncQueue;
            RoundedCornersSurface$updateSurfaceBounds$1 roundedCornersSurface$updateSurfaceBounds$1 = new RoundedCornersSurface$updateSurfaceBounds$1();
            roundedCornersSurface$updateSurfaceBounds$1.this$0 = roundedCornersSurface;
            roundedCornersSurface$updateSurfaceBounds$1.$bounds = rect;
            VarHandle.storeStoreFence();
            syncTransactionQueue.runInSync(roundedCornersSurface$updateSurfaceBounds$1);
            SurfaceControlViewHost surfaceControlViewHost = roundedCornersSurface.viewHost;
            if (surfaceControlViewHost != null) {
                surfaceControlViewHost.relayout(roundedCornersSurface.getRoundedCornersViewWindowLayoutParams());
            }
        }
        return Unit.INSTANCE;
    }
}
