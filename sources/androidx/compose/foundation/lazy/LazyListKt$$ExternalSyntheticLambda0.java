package androidx.compose.foundation.lazy;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyListKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ LazyListState f$1;
    public /* synthetic */ Arrangement.Vertical f$10;
    public /* synthetic */ Function1 f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ PaddingValues f$2;
    public /* synthetic */ FlingBehavior f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ OverscrollEffect f$7;
    public /* synthetic */ Alignment.Horizontal f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        LazyListState lazyListState = this.f$1;
        PaddingValues paddingValues = this.f$2;
        FlingBehavior flingBehavior = this.f$5;
        boolean z = this.f$6;
        OverscrollEffect overscrollEffect = this.f$7;
        Alignment.Horizontal horizontal = this.f$9;
        Arrangement.Vertical vertical = this.f$10;
        Function1 function1 = this.f$13;
        int i = this.f$14;
        int i2 = this.f$15;
        ((Integer) obj2).getClass();
        LazyListKt.LazyList(RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), overscrollEffect, flingBehavior, vertical, paddingValues, lazyListState, (Composer) obj, horizontal, modifier, function1, z);
        return Unit.INSTANCE;
    }
}
