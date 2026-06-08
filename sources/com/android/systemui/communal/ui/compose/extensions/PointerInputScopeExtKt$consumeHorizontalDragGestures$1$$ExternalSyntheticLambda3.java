package com.android.systemui.communal.ui.compose.extensions;

import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ PointerInputScope f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Ref$BooleanRef ref$BooleanRef = this.f$0;
        PointerInputScope pointerInputScope = this.f$1;
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        if (!ref$BooleanRef.element && Math.abs(fFloatValue) > pointerInputScope.getViewConfiguration().getTouchSlop()) {
            pointerInputChange.consume();
        }
        return Unit.INSTANCE;
    }
}
