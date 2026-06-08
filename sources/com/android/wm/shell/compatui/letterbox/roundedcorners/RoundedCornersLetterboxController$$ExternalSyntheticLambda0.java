package com.android.wm.shell.compatui.letterbox.roundedcorners;

import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import com.android.wm.shell.common.SyncTransactionQueue;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RoundedCornersLetterboxController$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RoundedCornersSurface roundedCornersSurface = (RoundedCornersSurface) obj;
        SurfaceControlViewHost surfaceControlViewHost = roundedCornersSurface.viewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
            roundedCornersSurface.viewHost = null;
        }
        SurfaceControl surfaceControl = roundedCornersSurface.leash;
        if (surfaceControl != null) {
            SyncTransactionQueue syncTransactionQueue = roundedCornersSurface.syncQueue;
            RoundedCornersSurface$release$2$1 roundedCornersSurface$release$2$1 = new RoundedCornersSurface$release$2$1();
            roundedCornersSurface$release$2$1.$currentLeash = surfaceControl;
            VarHandle.storeStoreFence();
            syncTransactionQueue.runInSync(roundedCornersSurface$release$2$1);
            roundedCornersSurface.leash = null;
        }
        return Unit.INSTANCE;
    }
}
