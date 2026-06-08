package androidx.compose.foundation.pager;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapPosition$Start;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PagerKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ PagerState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function1 f$10;
    public /* synthetic */ NestedScrollConnection f$11;
    public /* synthetic */ SnapPosition$Start f$12;
    public /* synthetic */ OverscrollEffect f$13;
    public /* synthetic */ Function4 f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ int f$16;
    public /* synthetic */ int f$17;
    public /* synthetic */ PaddingValues f$2;
    public /* synthetic */ PageSize$Fill f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ Alignment.Vertical f$6;
    public /* synthetic */ SnapFlingBehavior f$7;
    public /* synthetic */ boolean f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PagerState pagerState = this.f$0;
        Modifier modifier = this.f$1;
        PaddingValues paddingValues = this.f$2;
        PageSize$Fill pageSize$Fill = this.f$3;
        int i = this.f$4;
        float f = this.f$5;
        Alignment.Vertical vertical = this.f$6;
        SnapFlingBehavior snapFlingBehavior = this.f$7;
        boolean z = this.f$8;
        Function1 function1 = this.f$10;
        NestedScrollConnection nestedScrollConnection = this.f$11;
        SnapPosition$Start snapPosition$Start = this.f$12;
        OverscrollEffect overscrollEffect = this.f$13;
        Function4 function4 = this.f$14;
        int i2 = this.f$15;
        int i3 = this.f$16;
        int i4 = this.f$17;
        ((Integer) obj2).getClass();
        PagerKt.m173HorizontalPager8jOkeI(pagerState, modifier, paddingValues, pageSize$Fill, i, f, vertical, snapFlingBehavior, z, function1, nestedScrollConnection, snapPosition$Start, overscrollEffect, function4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }
}
