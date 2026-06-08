package com.android.systemui.accessibility.floatingmenu;

import android.graphics.drawable.GradientDrawable;
import android.util.IntProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DragToInteractView$GRADIENT_ALPHA$1 extends IntProperty {
    @Override // android.util.Property
    public final Integer get(Object obj) {
        return Integer.valueOf(((GradientDrawable) obj).getAlpha());
    }

    @Override // android.util.IntProperty
    public final void setValue(Object obj, int i) {
        ((GradientDrawable) obj).setAlpha(i);
    }
}
