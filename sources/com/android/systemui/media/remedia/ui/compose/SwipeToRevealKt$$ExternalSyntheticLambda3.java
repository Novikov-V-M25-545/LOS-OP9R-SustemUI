package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.gesture.effect.OffsetOverscrollEffect;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SwipeToRevealKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ Function3 f$0;
    public /* synthetic */ OffsetOverscrollEffect f$1;
    public /* synthetic */ Function4 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Modifier f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        SwipeToRevealKt.SwipeToReveal(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(391));
        return Unit.INSTANCE;
    }
}
