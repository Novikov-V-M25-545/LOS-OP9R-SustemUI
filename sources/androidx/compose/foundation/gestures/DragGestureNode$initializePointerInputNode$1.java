package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.node.DelegatableNodeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DragGestureNode$initializePointerInputNode$1 implements PointerInputEventHandler {
    public /* synthetic */ DragGestureNode this$0;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $onDrag;
        final /* synthetic */ Function0 $onDragCancel;
        final /* synthetic */ Function1 $onDragEnd;
        final /* synthetic */ Function3 $onDragStart;
        final /* synthetic */ Function0 $shouldAwaitTouchSlop;
        final /* synthetic */ PointerInputScope $this_SuspendingPointerInputModifierNode;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DragGestureNode this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PointerInputScope pointerInputScope, DragGestureNode dragGestureNode, Function3 function3, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$this_SuspendingPointerInputModifierNode = pointerInputScope;
            this.this$0 = dragGestureNode;
            this.$onDragStart = function3;
            this.$onDragEnd = function1;
            this.$onDragCancel = function0;
            this.$shouldAwaitTouchSlop = function02;
            this.$onDrag = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_SuspendingPointerInputModifierNode, this.this$0, this.$onDragStart, this.$onDragEnd, this.$onDragCancel, this.$shouldAwaitTouchSlop, this.$onDrag, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r11.label
                r2 = 1
                if (r1 == 0) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r0 = r11.L$0
                r1 = r0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.util.concurrent.CancellationException -> L12
                goto L5d
            L12:
                r0 = move-exception
                r12 = r0
                r10 = r11
                goto L48
            L16:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1e:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.L$0
                r1 = r12
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                androidx.compose.ui.input.pointer.PointerInputScope r3 = r11.$this_SuspendingPointerInputModifierNode     // Catch: java.util.concurrent.CancellationException -> L45
                androidx.compose.foundation.gestures.DragGestureNode r12 = r11.this$0     // Catch: java.util.concurrent.CancellationException -> L45
                androidx.compose.foundation.gestures.Orientation r4 = r12.orientationLock     // Catch: java.util.concurrent.CancellationException -> L45
                kotlin.jvm.functions.Function3 r5 = r11.$onDragStart     // Catch: java.util.concurrent.CancellationException -> L45
                kotlin.jvm.functions.Function1 r6 = r11.$onDragEnd     // Catch: java.util.concurrent.CancellationException -> L45
                kotlin.jvm.functions.Function0 r7 = r11.$onDragCancel     // Catch: java.util.concurrent.CancellationException -> L45
                kotlin.jvm.functions.Function0 r8 = r11.$shouldAwaitTouchSlop     // Catch: java.util.concurrent.CancellationException -> L45
                kotlin.jvm.functions.Function2 r9 = r11.$onDrag     // Catch: java.util.concurrent.CancellationException -> L45
                r11.L$0 = r1     // Catch: java.util.concurrent.CancellationException -> L45
                r11.label = r2     // Catch: java.util.concurrent.CancellationException -> L45
                r10 = r11
                java.lang.Object r11 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.util.concurrent.CancellationException -> L42
                if (r11 != r0) goto L5d
                return r0
            L42:
                r0 = move-exception
            L43:
                r12 = r0
                goto L48
            L45:
                r0 = move-exception
                r10 = r11
                goto L43
            L48:
                androidx.compose.foundation.gestures.DragGestureNode r11 = r10.this$0
                kotlinx.coroutines.channels.BufferedChannel r11 = r11.channel
                if (r11 == 0) goto L57
                androidx.compose.foundation.gestures.DragEvent$DragCancelled r0 = androidx.compose.foundation.gestures.DragEvent.DragCancelled.INSTANCE
                java.lang.Object r11 = r11.mo2676trySendJP2dKIU(r0)
                kotlinx.coroutines.channels.ChannelResult.m2677boximpl(r11)
            L57:
                boolean r11 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
                if (r11 == 0) goto L60
            L5d:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            L60:
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        VelocityTracker velocityTracker = new VelocityTracker();
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        DragGestureNode dragGestureNode = this.this$0;
        ref$LongRef.element = DelegatableNodeKt.requireLayoutCoordinates(dragGestureNode).mo555localToScreenMKHz9U(0L);
        DragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda0 dragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda0 = new DragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda0();
        dragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda0.f$0 = dragGestureNode;
        dragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda0.f$1 = velocityTracker;
        VarHandle.storeStoreFence();
        DragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda1 dragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda1 = new DragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda1();
        dragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda1.f$0 = velocityTracker;
        dragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda1.f$1 = pointerInputScope;
        dragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda1.f$2 = dragGestureNode;
        VarHandle.storeStoreFence();
        DragGestureNode$$ExternalSyntheticLambda0 dragGestureNode$$ExternalSyntheticLambda0 = new DragGestureNode$$ExternalSyntheticLambda0(1);
        dragGestureNode$$ExternalSyntheticLambda0.f$0 = dragGestureNode;
        VarHandle.storeStoreFence();
        DragGestureNode$$ExternalSyntheticLambda0 dragGestureNode$$ExternalSyntheticLambda02 = new DragGestureNode$$ExternalSyntheticLambda0(2);
        dragGestureNode$$ExternalSyntheticLambda02.f$0 = dragGestureNode;
        VarHandle.storeStoreFence();
        DragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda4 dragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda4 = new DragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda4();
        dragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda4.f$0 = dragGestureNode;
        dragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda4.f$1 = ref$LongRef;
        dragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda4.f$2 = velocityTracker;
        VarHandle.storeStoreFence();
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new AnonymousClass1(pointerInputScope, dragGestureNode, dragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda0, dragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda1, dragGestureNode$$ExternalSyntheticLambda0, dragGestureNode$$ExternalSyntheticLambda02, dragGestureNode$initializePointerInputNode$1$$ExternalSyntheticLambda4, null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }
}
