package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RegionBoxKt$RegionBox$4$1 implements PointerInputEventHandler {
    public /* synthetic */ Function1 $onRegionSelected;
    public /* synthetic */ RegionBoxState $state;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        RegionBoxState regionBoxState = this.$state;
        RegionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda0 regionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda0 = new RegionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda0();
        regionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda0.f$0 = regionBoxState;
        VarHandle.storeStoreFence();
        Function1 function1 = this.$onRegionSelected;
        RegionBoxKt$$ExternalSyntheticLambda1 regionBoxKt$$ExternalSyntheticLambda1 = new RegionBoxKt$$ExternalSyntheticLambda1(1);
        regionBoxKt$$ExternalSyntheticLambda1.f$0 = regionBoxState;
        regionBoxKt$$ExternalSyntheticLambda1.f$1 = function1;
        VarHandle.storeStoreFence();
        RegionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda2 regionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda2 = new RegionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda2();
        regionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda2.f$0 = regionBoxState;
        VarHandle.storeStoreFence();
        RegionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda3 regionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda3 = new RegionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda3();
        regionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda3.f$0 = regionBoxState;
        VarHandle.storeStoreFence();
        Object objDetectDragGestures = DragGestureDetectorKt.detectDragGestures(pointerInputScope, null, regionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda0, regionBoxKt$$ExternalSyntheticLambda1, regionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda2, new DragGestureDetectorKt$$ExternalSyntheticLambda0(0), regionBoxKt$RegionBox$4$1$$ExternalSyntheticLambda3, continuation);
        return objDetectDragGestures == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectDragGestures : Unit.INSTANCE;
    }
}
