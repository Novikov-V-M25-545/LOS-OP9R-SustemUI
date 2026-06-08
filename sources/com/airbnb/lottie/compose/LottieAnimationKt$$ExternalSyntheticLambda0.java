package com.airbnb.lottie.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.RenderMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LottieAnimationKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ LottieComposition f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ ContentScale f$10;
    public /* synthetic */ int f$16;
    public /* synthetic */ int f$17;
    public /* synthetic */ int f$18;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ LottieDynamicProperties f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LottieComposition lottieComposition = this.f$0;
        Function0 function0 = this.f$1;
        Modifier modifier = this.f$2;
        LottieDynamicProperties lottieDynamicProperties = this.f$8;
        ContentScale contentScale = this.f$10;
        int i = this.f$16;
        int i2 = this.f$17;
        int i3 = this.f$18;
        ((Integer) obj2).getClass();
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags(i | 1);
        int iUpdateChangedFlags2 = RecomposeScopeImplKt.updateChangedFlags(i2);
        LottieAnimationKt.LottieAnimation(lottieComposition, function0, modifier, RenderMode.AUTOMATIC, lottieDynamicProperties, Alignment.Companion.Center, contentScale, true, AsyncUpdates.AUTOMATIC, (Composer) obj, iUpdateChangedFlags, iUpdateChangedFlags2, i3);
        return Unit.INSTANCE;
    }
}
