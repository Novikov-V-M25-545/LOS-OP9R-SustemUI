package com.android.systemui.accessibility;

import android.content.Context;
import android.view.SurfaceControlViewHost;
import android.window.InputTransferToken;
import com.android.systemui.accessibility.MagnificationImpl;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DisplayIdIndexSupplier f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.$r8$classId;
        DisplayIdIndexSupplier displayIdIndexSupplier = this.f$0;
        switch (i) {
            case 0:
                MagnificationImpl.WindowMagnificationControllerSupplier windowMagnificationControllerSupplier = (MagnificationImpl.WindowMagnificationControllerSupplier) displayIdIndexSupplier;
                windowMagnificationControllerSupplier.getClass();
                Context context = windowMagnificationControllerSupplier.mContext;
                return new SurfaceControlViewHost(context, context.getDisplay(), new InputTransferToken(), "Magnification");
            default:
                MagnificationImpl.FullscreenMagnificationControllerSupplier fullscreenMagnificationControllerSupplier = (MagnificationImpl.FullscreenMagnificationControllerSupplier) displayIdIndexSupplier;
                fullscreenMagnificationControllerSupplier.getClass();
                Context context2 = fullscreenMagnificationControllerSupplier.mContext;
                return new SurfaceControlViewHost(context2, context2.getDisplay(), new InputTransferToken(), "Magnification");
        }
    }
}
