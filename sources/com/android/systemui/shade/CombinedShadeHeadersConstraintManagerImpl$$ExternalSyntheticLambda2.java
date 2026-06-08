package com.android.systemui.shade;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                int i2 = this.f$0;
                int i3 = this.f$1;
                int i4 = this.f$2;
                ConstraintSet constraintSet = (ConstraintSet) obj;
                constraintSet.setGuidelineBegin(i2, i3);
                constraintSet.setGuidelineEnd(i4, i3);
                constraintSet.connect(R.id.date, 7, i2, 6);
                constraintSet.connect(R.id.shade_header_system_icons, 6, i4, 7);
                constraintSet.connect(R.id.privacy_container, 6, i4, 7);
                constraintSet.constrainedWidth(R.id.date, true);
                constraintSet.constrainedWidth(R.id.shade_header_system_icons, true);
                break;
            default:
                int i5 = this.f$0;
                int i6 = this.f$1;
                int i7 = this.f$2;
                ConstraintSet constraintSet2 = (ConstraintSet) obj;
                constraintSet2.setGuidelineBegin(i5, i6);
                constraintSet2.setGuidelineEnd(i7, i6);
                constraintSet2.connect(R.id.privacy_container, 6, i7, 7);
                break;
        }
        return unit;
    }
}
