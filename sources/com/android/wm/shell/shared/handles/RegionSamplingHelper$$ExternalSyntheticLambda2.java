package com.android.wm.shell.shared.handles;

import android.view.CompositionSamplingListener;
import android.view.SurfaceControl;
import com.android.wm.shell.shared.handles.RegionSamplingHelper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RegionSamplingHelper$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ RegionSamplingHelper f$0;
    public /* synthetic */ SurfaceControl f$1;

    @Override // java.lang.Runnable
    public final void run() {
        RegionSamplingHelper regionSamplingHelper = this.f$0;
        SurfaceControl surfaceControl = this.f$1;
        RegionSamplingHelper.SysuiCompositionSamplingListener sysuiCompositionSamplingListener = regionSamplingHelper.mCompositionSamplingListener;
        RegionSamplingHelper.AnonymousClass3 anonymousClass3 = regionSamplingHelper.mSamplingListener;
        sysuiCompositionSamplingListener.getClass();
        CompositionSamplingListener.unregister(anonymousClass3);
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        surfaceControl.release();
    }
}
