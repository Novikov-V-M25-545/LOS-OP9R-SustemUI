package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.SolidColor;
import com.android.systemui.communal.ui.viewmodel.DragHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ DragHandle f$1;
    public /* synthetic */ AnchoredDraggableState f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ SolidColor f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Modifier f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DragHandle dragHandle = this.f$1;
        AnchoredDraggableState anchoredDraggableState = this.f$2;
        float f = this.f$3;
        float f2 = this.f$4;
        SolidColor solidColor = this.f$5;
        Function0 function0 = this.f$6;
        Modifier modifier = this.f$7;
        int i = this.f$8;
        ((Integer) obj2).getClass();
        ResizeableItemFrameKt.m956DragHandlexfWV6H8(dragHandle, anchoredDraggableState, f, f2, solidColor, function0, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
