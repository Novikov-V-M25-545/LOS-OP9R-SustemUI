package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda12 implements Function1 {
    public /* synthetic */ long f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DrawScope drawScope = (DrawScope) obj;
        DrawScope.m492drawCircleVaOC9Bg$default(drawScope, this.f$0, drawScope.mo58toPx0680j_4(SelectionDefaults.BadgeSize) / 2, 0L, 0.0f, null, 0, 124);
        return Unit.INSTANCE;
    }
}
