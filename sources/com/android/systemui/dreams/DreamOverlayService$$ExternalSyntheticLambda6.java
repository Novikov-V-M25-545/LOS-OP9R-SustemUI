package com.android.systemui.dreams;

import android.view.WindowManager;
import com.android.systemui.dreams.DreamOverlayService;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DreamOverlayService$$ExternalSyntheticLambda6 implements DreamOverlayService.ResetHandler.Callback {
    public /* synthetic */ DreamOverlayService f$0;
    public /* synthetic */ WindowManager.LayoutParams f$1;

    @Override // com.android.systemui.dreams.DreamOverlayService.ResetHandler.Callback
    public final void onComplete() {
        DreamOverlayService dreamOverlayService = this.f$0;
        WindowManager.LayoutParams layoutParams = this.f$1;
        boolean z = DreamOverlayService.DEBUG;
        dreamOverlayService.onStartDream(layoutParams);
    }
}
