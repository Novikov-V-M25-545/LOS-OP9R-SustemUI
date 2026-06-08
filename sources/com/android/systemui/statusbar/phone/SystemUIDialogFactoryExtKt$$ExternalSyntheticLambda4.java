package com.android.systemui.statusbar.phone;

import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.ui.unit.IntSize;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ SystemUIDialog f$0;
    public /* synthetic */ AnchoredDraggableState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SystemUIDialog systemUIDialog = this.f$0;
        AnchoredDraggableState anchoredDraggableState = this.f$1;
        int height = ((int) (((IntSize) obj).packedValue & 4294967295L)) - systemUIDialog.getHeight();
        SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda11 systemUIDialogFactoryExtKt$$ExternalSyntheticLambda11 = new SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda11();
        systemUIDialogFactoryExtKt$$ExternalSyntheticLambda11.f$0 = height;
        VarHandle.storeStoreFence();
        AnchoredDraggableState.updateAnchors$default(anchoredDraggableState, AnchoredDraggableKt.DraggableAnchors(systemUIDialogFactoryExtKt$$ExternalSyntheticLambda11));
        return Unit.INSTANCE;
    }
}
