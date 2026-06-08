package com.android.compose.animation;

import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda11 implements Function1 {
    public /* synthetic */ GraphicsLayer f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GraphicsLayer graphicsLayer = this.f$0;
        boolean z = this.f$1;
        ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
        ExpandableKt$$ExternalSyntheticLambda14 expandableKt$$ExternalSyntheticLambda14 = new ExpandableKt$$ExternalSyntheticLambda14(1);
        expandableKt$$ExternalSyntheticLambda14.f$0 = contentDrawScope;
        VarHandle.storeStoreFence();
        DrawScope.m502recordJVtK1S4$default(contentDrawScope, graphicsLayer, expandableKt$$ExternalSyntheticLambda14);
        if (z) {
            GraphicsLayerKt.drawLayer(contentDrawScope, graphicsLayer);
        }
        return Unit.INSTANCE;
    }
}
