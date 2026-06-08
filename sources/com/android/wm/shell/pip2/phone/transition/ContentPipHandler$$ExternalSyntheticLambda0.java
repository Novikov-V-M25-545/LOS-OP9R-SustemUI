package com.android.wm.shell.pip2.phone.transition;

import android.content.Context;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipResizeAnimator;
import com.android.wm.shell.pip2.phone.transition.ContentPipHandler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ContentPipHandler$$ExternalSyntheticLambda0 implements ContentPipHandler.PipResizeAnimatorSupplier {
    @Override // com.android.wm.shell.pip2.phone.transition.ContentPipHandler.PipResizeAnimatorSupplier
    public final PipResizeAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, Rect rect2, Rect rect3, int i) {
        return new PipResizeAnimator(pipSurfaceTransactionHelper, surfaceControl, transaction, transaction2, rect, rect2, rect3, i, 0.0f);
    }
}
