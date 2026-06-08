package com.android.systemui.theme;

import android.content.om.FabricatedOverlay;
import android.util.Pair;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ThemeOverlayController$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ ThemeOverlayController f$0;
    public /* synthetic */ Boolean f$1;
    public /* synthetic */ FabricatedOverlay f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ThemeOverlayController themeOverlayController = this.f$0;
        Boolean bool = this.f$1;
        FabricatedOverlay fabricatedOverlay = this.f$2;
        Pair pair = (Pair) obj;
        themeOverlayController.getClass();
        String str = "android:color/system_" + ((String) pair.first);
        if (bool.booleanValue()) {
            fabricatedOverlay.setResourceValue(str, 28, ((DynamicColor) pair.second).getArgb(themeOverlayController.mLightColorScheme.mMaterialScheme), (String) null);
        } else {
            fabricatedOverlay.setResourceValue(str.concat("_light"), 28, ((DynamicColor) pair.second).getArgb(themeOverlayController.mLightColorScheme.mMaterialScheme), (String) null);
            fabricatedOverlay.setResourceValue(str.concat("_dark"), 28, ((DynamicColor) pair.second).getArgb(themeOverlayController.mDarkColorScheme.mMaterialScheme), (String) null);
        }
    }
}
