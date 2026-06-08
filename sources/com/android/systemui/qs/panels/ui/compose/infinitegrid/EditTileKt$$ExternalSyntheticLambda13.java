package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda13 implements Function1 {
    public /* synthetic */ long f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        DrawScope drawScope = (DrawScope) obj;
        float fMo58toPx0680j_4 = drawScope.mo58toPx0680j_4(EditModeTileDefaults.GridBackgroundCornerRadius);
        DrawScope.m500drawRoundRectuAw5IA$default(drawScope, j, 0L, 0L, (((long) Float.floatToRawIntBits(fMo58toPx0680j_4)) << 32) | (((long) Float.floatToRawIntBits(fMo58toPx0680j_4)) & 4294967295L), null, 0.15f, 214);
        return Unit.INSTANCE;
    }
}
