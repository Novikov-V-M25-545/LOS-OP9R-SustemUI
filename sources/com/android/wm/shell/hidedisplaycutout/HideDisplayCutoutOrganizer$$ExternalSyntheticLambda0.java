package com.android.wm.shell.hidedisplaycutout;

import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HideDisplayCutoutOrganizer$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ HideDisplayCutoutOrganizer f$0;
    public /* synthetic */ WindowContainerTransaction f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        this.f$0.applyBoundsAndOffsets((WindowContainerToken) obj, (SurfaceControl) obj2, this.f$1, this.f$2);
    }
}
