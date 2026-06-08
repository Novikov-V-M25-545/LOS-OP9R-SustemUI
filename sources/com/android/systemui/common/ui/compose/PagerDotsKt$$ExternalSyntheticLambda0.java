package com.android.systemui.common.ui.compose;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PagerDotsKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PagerState f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                PagerState pagerState = this.f$0;
                long j = this.f$1;
                long j2 = this.f$2;
                Modifier modifier = this.f$3;
                float f = this.f$4;
                float f2 = this.f$5;
                boolean z = this.f$6;
                int i = this.f$7;
                int i2 = this.f$8;
                ((Integer) obj2).getClass();
                PagerDotsKt.m948PagerDotsJ90Ylzc(pagerState, j, j2, modifier, f, f2, z, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                PagerState pagerState2 = this.f$0;
                long j3 = this.f$1;
                long j4 = this.f$2;
                Modifier modifier2 = this.f$3;
                float f3 = this.f$4;
                float f4 = this.f$5;
                boolean z2 = this.f$6;
                int i3 = this.f$7;
                int i4 = this.f$8;
                ((Integer) obj2).getClass();
                PagerDotsKt.m948PagerDotsJ90Ylzc(pagerState2, j3, j4, modifier2, f3, f4, z2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
