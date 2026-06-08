package com.android.systemui.animation;

import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TypefaceVariantCache$Companion$createVariantTypeface$1 implements Predicate {
    public /* synthetic */ Typeface $baseTypeface;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return !this.$baseTypeface.isSupportedAxes(((FontVariationAxis) obj).getOpenTypeTagValue());
    }
}
