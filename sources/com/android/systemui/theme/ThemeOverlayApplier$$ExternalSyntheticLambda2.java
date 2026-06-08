package com.android.systemui.theme;

import android.os.UserHandle;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ThemeOverlayApplier$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ ThemeOverlayApplier f$0;
    public /* synthetic */ List f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ThemeOverlayApplier themeOverlayApplier = this.f$0;
        this.f$1.addAll(themeOverlayApplier.mOverlayManager.getOverlayInfosForTarget((String) obj, UserHandle.SYSTEM));
    }
}
