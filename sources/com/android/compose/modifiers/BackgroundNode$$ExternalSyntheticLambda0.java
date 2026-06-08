package com.android.compose.modifiers;

import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BackgroundNode$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ BackgroundNode f$0;
    public /* synthetic */ LayoutNodeDrawScope f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BackgroundNode backgroundNode = this.f$0;
        LayoutNodeDrawScope layoutNodeDrawScope = this.f$1;
        backgroundNode.tmpOutline = backgroundNode.shape.mo45createOutlinePq9zytI(layoutNodeDrawScope.canvasDrawScope.mo504getSizeNHjbRc(), layoutNodeDrawScope.getLayoutDirection(), layoutNodeDrawScope);
        return Unit.INSTANCE;
    }
}
