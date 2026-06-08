package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyGridKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ LazyGridState f$1;
    public /* synthetic */ Arrangement.Horizontal f$10;
    public /* synthetic */ Function1 f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ GridSlotCache f$2;
    public /* synthetic */ PaddingValues f$3;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ FlingBehavior f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ OverscrollEffect f$8;
    public /* synthetic */ Arrangement.Vertical f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        LazyGridState lazyGridState = this.f$1;
        GridSlotCache gridSlotCache = this.f$2;
        PaddingValues paddingValues = this.f$3;
        boolean z = this.f$5;
        FlingBehavior flingBehavior = this.f$6;
        boolean z2 = this.f$7;
        OverscrollEffect overscrollEffect = this.f$8;
        Arrangement.Vertical vertical = this.f$9;
        Arrangement.Horizontal horizontal = this.f$10;
        Function1 function1 = this.f$11;
        int i = this.f$12;
        int i2 = this.f$13;
        ((Integer) obj2).getClass();
        LazyGridKt.LazyGrid(modifier, lazyGridState, gridSlotCache, paddingValues, z, flingBehavior, z2, overscrollEffect, vertical, horizontal, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }
}
