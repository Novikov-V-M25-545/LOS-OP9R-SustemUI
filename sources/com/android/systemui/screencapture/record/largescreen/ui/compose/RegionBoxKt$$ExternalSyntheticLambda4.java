package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ RegionBoxState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        RegionBoxState regionBoxState = this.f$1;
        DrawScope drawScope = (DrawScope) obj;
        DrawScope.m498drawRectnJ9OG0$default(drawScope, j, 0L, 0L, 0.0f, null, 0, 126);
        Rect rect = regionBoxState.getRect();
        if (rect != null) {
            DrawScope.m498drawRectnJ9OG0$default(drawScope, Color.Transparent, rect.m393getTopLeftF1C5BW0(), rect.m392getSizeNHjbRc(), 0.0f, null, 0, 56);
        }
        return Unit.INSTANCE;
    }
}
