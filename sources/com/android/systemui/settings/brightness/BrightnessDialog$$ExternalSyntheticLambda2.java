package com.android.systemui.settings.brightness;

import android.graphics.Rect;
import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BrightnessDialog$$ExternalSyntheticLambda2 implements View.OnLayoutChangeListener {
    public /* synthetic */ Rect f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.f$0;
        int i9 = BrightnessDialog.DIALOG_TIMEOUT_MILLIS;
        rect.set(0, 0, i3 - i, i4 - i2);
        view.setSystemGestureExclusionRects(List.of(rect));
    }
}
