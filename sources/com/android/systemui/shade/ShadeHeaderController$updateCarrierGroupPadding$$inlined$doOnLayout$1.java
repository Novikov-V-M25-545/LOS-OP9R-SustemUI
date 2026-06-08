package com.android.systemui.shade;

import android.view.View;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeHeaderController$updateCarrierGroupPadding$$inlined$doOnLayout$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ ShadeHeaderController this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        this.this$0.mShadeCarrierGroup.setPaddingRelative((int) (this.this$0.mView.getResources().getFloat(R.dimen.qqs_expand_clock_scale) * this.this$0.clock.getWidth()), 0, 0, 0);
    }
}
