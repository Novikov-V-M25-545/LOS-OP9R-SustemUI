package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.foundation.gestures.DraggableAnchorsConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ResizingState$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        float f2 = this.f$1;
        DraggableAnchorsConfig draggableAnchorsConfig = (DraggableAnchorsConfig) obj;
        draggableAnchorsConfig.at(QSDragAnchor.Icon, f);
        draggableAnchorsConfig.at(QSDragAnchor.Large, f2);
        return Unit.INSTANCE;
    }
}
