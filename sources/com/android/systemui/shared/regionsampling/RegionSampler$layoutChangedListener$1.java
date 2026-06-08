package com.android.systemui.shared.regionsampling;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RegionSampler$layoutChangedListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ RegionSampler this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.this$0.sampledView.getLocationOnScreen()[0] < 0 || this.this$0.sampledView.getLocationOnScreen()[1] < 0 || new Rect(i, i2, i3, i4).equals(new Rect(i5, i6, i7, i8))) {
            return;
        }
        this.this$0.stopRegionSampler();
        this.this$0.startRegionSampler();
    }
}
