package com.android.compose.animation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableControllerImpl f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ MutableInteractionSource f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ Function3 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    public /* synthetic */ ExpandableKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ExpandableControllerImpl expandableControllerImpl = this.f$0;
                Modifier modifier = this.f$1;
                Function1 function1 = this.f$2;
                String str = this.f$3;
                MutableInteractionSource mutableInteractionSource = this.f$4;
                boolean z = this.f$5;
                boolean z2 = this.f$6;
                Function3 function3 = this.f$7;
                int i = this.f$8;
                int i2 = this.f$9;
                ((Integer) obj2).getClass();
                ExpandableKt.Expandable(expandableControllerImpl, modifier, function1, str, mutableInteractionSource, z, z2, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                ExpandableControllerImpl expandableControllerImpl2 = this.f$0;
                Modifier modifier2 = this.f$1;
                Function1 function12 = this.f$2;
                String str2 = this.f$3;
                MutableInteractionSource mutableInteractionSource2 = this.f$4;
                boolean z3 = this.f$5;
                boolean z4 = this.f$6;
                Function3 function32 = this.f$7;
                int i3 = this.f$8;
                int i4 = this.f$9;
                ((Integer) obj2).getClass();
                ExpandableKt.Expandable(expandableControllerImpl2, modifier2, function12, str2, mutableInteractionSource2, z3, z4, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
