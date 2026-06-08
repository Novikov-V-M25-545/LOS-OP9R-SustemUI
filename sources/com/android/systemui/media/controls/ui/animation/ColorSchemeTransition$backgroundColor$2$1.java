package com.android.systemui.media.controls.ui.animation;

import com.android.systemui.monet.ColorScheme;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.dynamiccolor.MaterialDynamicColors;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class ColorSchemeTransition$backgroundColor$2$1 extends FunctionReferenceImpl implements Function1 {
    public static final ColorSchemeTransition$backgroundColor$2$1 INSTANCE = new ColorSchemeTransition$backgroundColor$2$1();

    public ColorSchemeTransition$backgroundColor$2$1() {
        super(1, MediaColorSchemesKt.class, "backgroundFromScheme", "backgroundFromScheme(Lcom/android/systemui/monet/ColorScheme;)I", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DynamicScheme dynamicScheme = ((ColorScheme) obj).mMaterialScheme;
        dynamicScheme.getClass();
        return Integer.valueOf(MaterialDynamicColors.colorSpec.onSurface().getArgb(dynamicScheme));
    }
}
