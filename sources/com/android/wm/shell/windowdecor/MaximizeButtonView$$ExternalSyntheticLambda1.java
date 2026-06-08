package com.android.wm.shell.windowdecor;

import android.content.res.ColorStateList;
import android.widget.ProgressBar;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MaximizeButtonView$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                ProgressBar progressBar = (ProgressBar) obj2;
                int i2 = MaximizeButtonView.$r8$clinit;
                progressBar.setProgressTintList(ColorStateList.valueOf(((Integer) obj3).intValue()).withAlpha(38));
                progressBar.setProgressBackgroundTintList(ColorStateList.valueOf(0));
                break;
            default:
                int i3 = MaximizeButtonView.$r8$clinit;
                ((ProgressBar) obj2).setProgressTintList((ColorStateList) obj3);
                break;
        }
        return unit;
    }
}
