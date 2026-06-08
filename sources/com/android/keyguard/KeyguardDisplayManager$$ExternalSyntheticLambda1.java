package com.android.keyguard;

import android.app.Presentation;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardDisplayManager$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ KeyguardDisplayManager f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Presentation presentation;
        KeyguardDisplayManager keyguardDisplayManager = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        if (keyguardDisplayManager.mShowing) {
            if (!keyguardDisplayManager.mIsCentralizedWallpaperPresentationEnabled.booleanValue() && (presentation = (Presentation) keyguardDisplayManager.mPresentations.get(iIntValue)) != null) {
                presentation.dismiss();
                keyguardDisplayManager.mPresentations.remove(iIntValue);
            }
            keyguardDisplayManager.updateDisplays(true);
        }
    }
}
