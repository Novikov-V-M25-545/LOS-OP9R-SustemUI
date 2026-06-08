package com.android.systemui.statusbar.phone;

import androidx.compose.foundation.gestures.DraggableAnchorsConfig;
import kotlin.Unit;
import kotlin.collections.AbstractList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda11 implements Function1 {
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        DraggableAnchorsConfig draggableAnchorsConfig = (DraggableAnchorsConfig) obj;
        for (DragAnchors dragAnchors : (AbstractList) DragAnchors.$ENTRIES) {
            draggableAnchorsConfig.at(dragAnchors, i * dragAnchors.getFraction());
        }
        return Unit.INSTANCE;
    }
}
