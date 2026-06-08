package com.android.systemui.qs;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSPanel$$ExternalSyntheticLambda1 implements View.OnLayoutChangeListener {
    public /* synthetic */ QSPanel f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        QSPanel qSPanel = this.f$0;
        int i9 = QSPanel.$r8$clinit;
        qSPanel.getClass();
        int i10 = i3 - i;
        if (i10 == i7 - i5 && i4 - i2 == i8 - i6) {
            return;
        }
        Rect rect = qSPanel.mClippingRect;
        rect.right = i10;
        rect.bottom = i4 - i2;
        qSPanel.mHorizontalContentContainer.setClipBounds(rect);
    }
}
