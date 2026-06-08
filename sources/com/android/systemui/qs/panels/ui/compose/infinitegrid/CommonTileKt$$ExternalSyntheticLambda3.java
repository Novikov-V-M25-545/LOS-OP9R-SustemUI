package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CommonTileKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function0 function0 = this.f$0;
        long j = this.f$1;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        reusableGraphicsLayerScope.setScaleY(fFloatValue);
        reusableGraphicsLayerScope.setScaleX(fFloatValue);
        reusableGraphicsLayerScope.m461setTransformOrigin__ExYCQ(j);
        return Unit.INSTANCE;
    }
}
