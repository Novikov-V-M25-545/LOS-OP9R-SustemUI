package androidx.compose.foundation.pager;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.Orientation;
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
public final /* synthetic */ class LazyLayoutPagerKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ PagerState f$1;
    public /* synthetic */ PageSize$Fill f$10;
    public /* synthetic */ NestedScrollConnection f$11;
    public /* synthetic */ Function1 f$12;
    public /* synthetic */ Alignment.Horizontal f$13;
    public /* synthetic */ Alignment.Vertical f$14;
    public /* synthetic */ SnapPosition$Start f$15;
    public /* synthetic */ Function4 f$16;
    public /* synthetic */ int f$17;
    public /* synthetic */ int f$18;
    public /* synthetic */ PaddingValues f$2;
    public /* synthetic */ SnapFlingBehavior f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ OverscrollEffect f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ float f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        PagerState pagerState = this.f$1;
        PaddingValues paddingValues = this.f$2;
        Orientation orientation = Orientation.Vertical;
        SnapFlingBehavior snapFlingBehavior = this.f$5;
        boolean z = this.f$6;
        OverscrollEffect overscrollEffect = this.f$7;
        int i = this.f$8;
        float f = this.f$9;
        PageSize$Fill pageSize$Fill = this.f$10;
        NestedScrollConnection nestedScrollConnection = this.f$11;
        Function1 function1 = this.f$12;
        Alignment.Horizontal horizontal = this.f$13;
        Alignment.Vertical vertical = this.f$14;
        SnapPosition$Start snapPosition$Start = this.f$15;
        Function4 function4 = this.f$16;
        int i2 = this.f$17;
        int i3 = this.f$18;
        ((Integer) obj2).getClass();
        LazyLayoutPagerKt.m172PagereLwUrMk(modifier, pagerState, paddingValues, snapFlingBehavior, z, overscrollEffect, i, f, pageSize$Fill, nestedScrollConnection, function1, horizontal, vertical, snapPosition$Start, function4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3));
        return Unit.INSTANCE;
    }
}
