package com.android.compose.grid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GridsKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                int i = this.f$0;
                Modifier modifier = this.f$1;
                float f = this.f$2;
                float f2 = this.f$3;
                Function2 function2 = this.f$4;
                int i2 = this.f$5;
                ((Integer) obj2).getClass();
                GridsKt.m853VerticalGridvz2T9sI(i, modifier, f, f2, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            default:
                int i3 = this.f$0;
                Modifier modifier2 = this.f$1;
                float f3 = this.f$2;
                float f4 = this.f$3;
                Function2 function22 = this.f$4;
                int i4 = this.f$5;
                ((Integer) obj2).getClass();
                GridsKt.m852GridnSlTg7c(i3, modifier2, f3, f4, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
