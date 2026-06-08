package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RegionBoxKt$RegionBox$3$1 implements PointerInputEventHandler {
    public /* synthetic */ RegionBoxState $state;

    /* JADX INFO: renamed from: com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxKt$RegionBox$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ RegionBoxState $state;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RegionBoxState regionBoxState, Continuation continuation) {
            super(continuation);
            this.$state = regionBoxState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$state, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0028 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:12:0x0029). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = r9.L$0
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r9.label
                r3 = 1
                if (r2 == 0) goto L19
                if (r2 != r3) goto L11
                kotlin.ResultKt.throwOnFailure(r10)
                goto L29
            L11:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L19:
                kotlin.ResultKt.throwOnFailure(r10)
            L1c:
                androidx.compose.ui.input.pointer.PointerEventPass r10 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                r9.L$0 = r0
                r9.label = r3
                java.lang.Object r10 = r0.awaitPointerEvent(r10, r9)
                if (r10 != r1) goto L29
                return r1
            L29:
                androidx.compose.ui.input.pointer.PointerEvent r10 = (androidx.compose.ui.input.pointer.PointerEvent) r10
                int r2 = r10.type
                r4 = 3
                if (r2 != r4) goto L1c
                java.util.List r10 = r10.changes
                java.lang.Object r10 = kotlin.collections.CollectionsKt.first(r10)
                androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
                boolean r2 = r10.pressed
                if (r2 == 0) goto L3d
                goto L1c
            L3d:
                com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxState r2 = r9.$state
                int r4 = r10.type
                long r5 = r10.position
                androidx.compose.ui.geometry.Rect r10 = r2.getRect()
                if (r10 != 0) goto L4a
                goto L1c
            L4a:
                com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone r4 = r2.m2547getResizeZone9oZHULk(r4, r5)
                androidx.compose.runtime.ParcelableSnapshotMutableState r7 = r2.hoveredZone$delegate
                r7.setValue(r4)
                boolean r4 = r10.m388containsk4lQ0M(r5)
                androidx.compose.runtime.ParcelableSnapshotMutableState r7 = r2.isHoveringBox$delegate
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
                r7.setValue(r4)
                androidx.compose.runtime.ParcelableSnapshotMutableState r4 = r2.captureButtonBounds$delegate
                java.lang.Object r4 = r4.getValue()
                androidx.compose.ui.geometry.Rect r4 = (androidx.compose.ui.geometry.Rect) r4
                if (r4 == 0) goto L1c
                long r7 = r10.m393getTopLeftF1C5BW0()
                androidx.compose.ui.geometry.Rect r10 = r4.m394translatek4lQ0M(r7)
                boolean r10 = r10.m388containsk4lQ0M(r5)
                androidx.compose.runtime.ParcelableSnapshotMutableState r2 = r2.isHoveringButton$delegate
                java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
                r2.setValue(r10)
                goto L1c
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxKt$RegionBox$3$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        Object objAwaitPointerEventScope = pointerInputScope.awaitPointerEventScope(continuation, new AnonymousClass1(this.$state, null));
        return objAwaitPointerEventScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objAwaitPointerEventScope : Unit.INSTANCE;
    }
}
