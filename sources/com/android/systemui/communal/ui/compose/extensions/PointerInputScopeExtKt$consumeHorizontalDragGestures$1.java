package com.android.systemui.communal.ui.compose.extensions;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PointerInputScopeExtKt$consumeHorizontalDragGestures$1 implements PointerInputEventHandler {
    public /* synthetic */ Rect $swipeableRegion;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Rect rect = this.$swipeableRegion;
        PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda0 pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda0 = new PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda0();
        pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
        pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda0.f$1 = rect;
        VarHandle.storeStoreFence();
        PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda1 pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda1 = new PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda1(0);
        pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda1.f$0 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda1 pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda12 = new PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda1(1);
        pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda12.f$0 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda3 pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda3 = new PointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda3();
        pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda3.f$0 = ref$BooleanRef;
        pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda3.f$1 = pointerInputScope;
        VarHandle.storeStoreFence();
        Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures(pointerInputScope, pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda0, pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda1, pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda12, pointerInputScopeExtKt$consumeHorizontalDragGestures$1$$ExternalSyntheticLambda3, continuation);
        return objDetectHorizontalDragGestures == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectHorizontalDragGestures : Unit.INSTANCE;
    }
}
