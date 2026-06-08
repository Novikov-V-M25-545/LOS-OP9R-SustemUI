package com.android.wm.shell.appzoomout;

import android.view.SurfaceControl;
import com.android.wm.shell.common.DisplayLayout;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppZoomOutDisplayAreaOrganizer$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ AppZoomOutDisplayAreaOrganizer f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ float f$2;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        AppZoomOutDisplayAreaOrganizer appZoomOutDisplayAreaOrganizer = this.f$0;
        SurfaceControl.Transaction transaction = this.f$1;
        float f = this.f$2;
        SurfaceControl surfaceControl = (SurfaceControl) obj2;
        if (f == 0.0f) {
            appZoomOutDisplayAreaOrganizer.getClass();
            transaction.setCrop(surfaceControl, null).setScale(surfaceControl, 1.0f, 1.0f).setPosition(surfaceControl, 0.0f, 0.0f).setCornerRadius(surfaceControl, 0.0f);
            return;
        }
        DisplayLayout displayLayout = appZoomOutDisplayAreaOrganizer.mDisplayLayout;
        float f2 = 1.0f - f;
        SurfaceControl.Transaction scale = transaction.setCrop(surfaceControl, 0.0f, 0.0f, displayLayout.mWidth, displayLayout.mHeight).setScale(surfaceControl, f2, f2);
        DisplayLayout displayLayout2 = appZoomOutDisplayAreaOrganizer.mDisplayLayout;
        scale.setPosition(surfaceControl, displayLayout2.mWidth * f * 0.5f, f * displayLayout2.mHeight * 0.5f).setCornerRadius(surfaceControl, appZoomOutDisplayAreaOrganizer.mCornerRadius * f2);
    }
}
