package com.android.systemui.qs.shared.ui;

import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.ElementKey$Companion$withIdentity$1;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class QuickSettings$Elements {
    public static final ElementKey QuickQuickSettingsAndMedia = null;
    public static final ElementKey SplitShadeQuickSettings = null;
    public static final ElementKey$Companion$withIdentity$1 TileElementMatcher;
    public static final ElementKey QuickSettingsContent = new ElementKey("QuickSettingsContent", null, null, false, 14, null);
    public static final ElementKey GridAnchor = new ElementKey("QuickSettingsGridAnchor", null, null, false, 14, null);
    public static final ElementKey FooterActions = new ElementKey("QuickSettingsFooterActions", null, null, false, 14, null);
    public static final ElementKey BrightnessSlider = new ElementKey("BrightnessSlider", null, null, false, 14, null);

    static {
        QuickSettings$Elements$$ExternalSyntheticLambda0 quickSettings$Elements$$ExternalSyntheticLambda0 = new QuickSettings$Elements$$ExternalSyntheticLambda0();
        ElementKey$Companion$withIdentity$1 elementKey$Companion$withIdentity$1 = new ElementKey$Companion$withIdentity$1();
        elementKey$Companion$withIdentity$1.$predicate = quickSettings$Elements$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        TileElementMatcher = elementKey$Companion$withIdentity$1;
        new ElementKey("QuickQuickSettingsAndMedia", null, null, false, 14, null);
        new ElementKey("SplitShadeQuickSettings", null, null, false, 14, null);
    }

    public static ElementKey toElementKey(TileSpec tileSpec) {
        String spec = tileSpec.getSpec();
        TileIdentity tileIdentity = new TileIdentity();
        tileIdentity.spec = tileSpec;
        VarHandle.storeStoreFence();
        return new ElementKey(spec, tileIdentity, null, false, 12, null);
    }
}
