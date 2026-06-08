package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationRowPrimitivesKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ long f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        DrawScope drawScope = (DrawScope) obj;
        float f = 100;
        DrawScope.m500drawRoundRectuAw5IA$default(drawScope, j, 0L, 0L, (((long) Float.floatToRawIntBits(drawScope.mo58toPx0680j_4(Dp.m739constructorimpl(f)))) << 32) | (((long) Float.floatToRawIntBits(drawScope.mo58toPx0680j_4(Dp.m739constructorimpl(f)))) & 4294967295L), null, 0.0f, 246);
        return Unit.INSTANCE;
    }
}
