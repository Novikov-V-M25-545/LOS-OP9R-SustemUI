package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditModeButtonKt$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        long j = this.f$1;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        DrawScope.m496drawPathLG529CI$default(layoutNodeDrawScope, (AndroidPath) mutableState.getValue(), j, null, 60);
        return Unit.INSTANCE;
    }
}
