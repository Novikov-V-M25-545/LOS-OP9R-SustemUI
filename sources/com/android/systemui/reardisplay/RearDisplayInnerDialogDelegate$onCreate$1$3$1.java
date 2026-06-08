package com.android.systemui.reardisplay;

import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.haptics.slider.HapticSliderPlugin;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RearDisplayInnerDialogDelegate$onCreate$1$3$1 implements View.OnTouchListener {
    public /* synthetic */ HapticSliderPlugin $hapticSliderPlugin;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.$hapticSliderPlugin.onTouchEvent(motionEvent);
        return false;
    }
}
