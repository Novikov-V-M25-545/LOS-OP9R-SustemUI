package com.android.wm.shell.windowdecor;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MaximizeButtonView$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f$0;
        int i2 = this.f$1;
        FrameLayout frameLayout = (FrameLayout) obj;
        ProgressBar progressBar = (ProgressBar) obj2;
        int i3 = MaximizeButtonView.$r8$clinit;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        frameLayout.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = progressBar.getLayoutParams();
        layoutParams2.width = i;
        layoutParams2.height = i2;
        progressBar.setLayoutParams(layoutParams2);
        return Unit.INSTANCE;
    }
}
