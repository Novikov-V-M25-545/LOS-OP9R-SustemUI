package com.android.systemui.shade;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        int i2 = this.f$1;
        int i3 = this.f$2;
        int i4 = this.f$3;
        ConstraintSet constraintSet = (ConstraintSet) obj;
        constraintSet.setGuidelineBegin(R.id.begin_guide, Math.max(i - i2, 0));
        constraintSet.setGuidelineEnd(R.id.end_guide, Math.max(i3 - i4, 0));
        return Unit.INSTANCE;
    }
}
