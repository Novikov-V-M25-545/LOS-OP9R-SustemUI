package com.android.systemui.shade;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ConstraintSet constraintSet = (ConstraintSet) obj;
        constraintSet.connect(R.id.date, 7, R.id.barrier, 6);
        constraintSet.createBarrier(R.id.barrier, 6, 0, R.id.shade_header_system_icons, R.id.privacy_container);
        constraintSet.connect(R.id.shade_header_system_icons, 6, R.id.date, 7);
        constraintSet.connect(R.id.privacy_container, 6, R.id.date, 7);
        constraintSet.constrainWidth(R.id.shade_header_system_icons, -2);
        constraintSet.constrainedWidth(R.id.date, true);
        constraintSet.constrainedWidth(R.id.shade_header_system_icons, true);
        return Unit.INSTANCE;
    }
}
