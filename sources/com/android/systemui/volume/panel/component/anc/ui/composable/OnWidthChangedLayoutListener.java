package com.android.systemui.volume.panel.component.anc.ui.composable;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OnWidthChangedLayoutListener implements View.OnLayoutChangeListener {
    public Function1 widthChanged;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i3 - i;
        if (i7 - i5 != i9) {
            this.widthChanged.invoke(Integer.valueOf(i9));
        }
    }
}
