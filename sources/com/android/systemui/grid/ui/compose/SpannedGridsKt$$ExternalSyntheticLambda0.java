package com.android.systemui.grid.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function7;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SpannedGridsKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ List f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Function7 f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                int i = this.f$0;
                float f = this.f$1;
                float f2 = this.f$2;
                List list = this.f$3;
                Modifier modifier = this.f$4;
                Function1 function1 = this.f$5;
                Function7 function7 = this.f$6;
                int i2 = this.f$7;
                ((Integer) obj2).getClass();
                SpannedGridsKt.m2296VerticalSpannedGridKhTvWYU(i, f, f2, list, modifier, function1, function7, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            default:
                int i3 = this.f$0;
                float f3 = this.f$1;
                float f4 = this.f$2;
                List list2 = this.f$3;
                Modifier modifier2 = this.f$4;
                Function1 function12 = this.f$5;
                Function7 function72 = this.f$6;
                int i4 = this.f$7;
                ((Integer) obj2).getClass();
                SpannedGridsKt.m2295SpannedGrideWuZFaY(i3, f3, f4, list2, modifier2, function12, function72, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
