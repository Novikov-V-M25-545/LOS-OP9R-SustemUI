package com.android.compose.ui.graphics.painter;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DrawablePainter$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DrawablePainter f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DrawablePainter drawablePainter = this.f$0;
        DrawablePainter$callback$2$1 drawablePainter$callback$2$1 = new DrawablePainter$callback$2$1();
        drawablePainter$callback$2$1.this$0 = drawablePainter;
        VarHandle.storeStoreFence();
        return drawablePainter$callback$2$1;
    }
}
