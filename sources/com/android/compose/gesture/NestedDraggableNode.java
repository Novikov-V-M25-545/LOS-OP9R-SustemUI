package com.android.compose.gesture;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTrackerKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import com.android.compose.gesture.NestedDraggable;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NestedDraggableNode extends DelegatingNode implements PointerInputModifierNode, NestedScrollConnection, CompositionLocalConsumerModifierNode {
    public SuspendingPointerInputModifierNodeImpl detectDragsDelegate;
    public NestedDraggable draggable;
    public boolean ignoreNextDrag;
    public boolean lastEventWasScrollWheel;
    public Offset lastFirstDown;
    public boolean nestedDragsEnabled;
    public NestedScrollController nestedScrollController;
    public NestedScrollDispatcher nestedScrollDispatcher;
    public Orientation orientation;
    public OverscrollEffect overscrollEffect;
    public LinkedHashMap pointersDown;
    public SuspendingPointerInputModifierNodeImpl trackDownPositionDelegate;
    public SuspendingPointerInputModifierNodeImpl trackWheelScroll;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NestedScrollController {
        public NestedDraggable.Controller controller;
        public OverscrollEffect overscrollEffect;
        public /* synthetic */ NestedDraggableNode this$0;

        public final void ensureOnDragStoppedIsCalled() {
            BuildersKt.launch$default(this.this$0.nestedScrollDispatcher.getCoroutineScope(), null, null, new NestedDraggableNode$NestedScrollController$ensureOnDragStoppedIsCalled$1(this, null), 3);
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        /* JADX INFO: renamed from: flingWithOverscroll-QWom1Mo, reason: not valid java name */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object m851flingWithOverscrollQWom1Mo(long r10, kotlin.coroutines.jvm.internal.ContinuationImpl r12) throws java.lang.Throwable {
            /*
                r9 = this;
                boolean r0 = r12 instanceof com.android.compose.gesture.NestedDraggableNode$NestedScrollController$flingWithOverscroll$1
                if (r0 == 0) goto L14
                r0 = r12
                com.android.compose.gesture.NestedDraggableNode$NestedScrollController$flingWithOverscroll$1 r0 = (com.android.compose.gesture.NestedDraggableNode$NestedScrollController$flingWithOverscroll$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L14
                int r1 = r1 - r2
                r0.label = r1
            L12:
                r6 = r0
                goto L1a
            L14:
                com.android.compose.gesture.NestedDraggableNode$NestedScrollController$flingWithOverscroll$1 r0 = new com.android.compose.gesture.NestedDraggableNode$NestedScrollController$flingWithOverscroll$1
                r0.<init>(r9, r12)
                goto L12
            L1a:
                java.lang.Object r12 = r6.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r6.label
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                r2 = 1
                if (r1 == 0) goto L3a
                if (r1 != r2) goto L32
                java.lang.Object r9 = r6.L$0
                kotlinx.coroutines.CompletableDeferred r9 = (kotlinx.coroutines.CompletableDeferred) r9
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L2f
                goto L5d
            L2f:
                r0 = move-exception
                r10 = r0
                goto L6e
            L32:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L3a:
                kotlin.ResultKt.throwOnFailure(r12)
                kotlinx.coroutines.CompletableDeferredImpl r12 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default()
                com.android.compose.gesture.NestedDraggableNode r1 = r9.this$0     // Catch: java.lang.Throwable -> L6b
                r3 = r2
                androidx.compose.foundation.OverscrollEffect r2 = r9.overscrollEffect     // Catch: java.lang.Throwable -> L6b
                com.android.compose.gesture.NestedDraggableNode$NestedScrollController$flingWithOverscroll$2 r5 = new com.android.compose.gesture.NestedDraggableNode$NestedScrollController$flingWithOverscroll$2     // Catch: java.lang.Throwable -> L6b
                r4 = 0
                r5.<init>(r1, r9, r12, r4)     // Catch: java.lang.Throwable -> L6b
                r6.L$0 = r12     // Catch: java.lang.Throwable -> L6b
                r6.J$0 = r10     // Catch: java.lang.Throwable -> L6b
                r6.label = r3     // Catch: java.lang.Throwable -> L6b
                r3 = r10
                java.lang.Object r9 = r1.m845flingWithOverscrollxgHb9do(r2, r3, r5, r6)     // Catch: java.lang.Throwable -> L6b
                if (r9 != r0) goto L5a
                return r0
            L5a:
                r8 = r12
                r12 = r9
                r9 = r8
            L5d:
                androidx.compose.ui.unit.Velocity r12 = (androidx.compose.ui.unit.Velocity) r12     // Catch: java.lang.Throwable -> L2f
                long r10 = r12.packedValue     // Catch: java.lang.Throwable -> L2f
                kotlinx.coroutines.CompletableDeferredImpl r9 = (kotlinx.coroutines.CompletableDeferredImpl) r9
                r9.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(r7)
                androidx.compose.ui.unit.Velocity r9 = androidx.compose.ui.unit.Velocity.m775boximpl(r10)
                return r9
            L6b:
                r0 = move-exception
                r10 = r0
                r9 = r12
            L6e:
                kotlinx.coroutines.CompletableDeferredImpl r9 = (kotlinx.coroutines.CompletableDeferredImpl) r9
                r9.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(r7)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.compose.gesture.NestedDraggableNode.NestedScrollController.m851flingWithOverscrollQWom1Mo(long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX INFO: renamed from: access$flingWithNestedScroll-TK7Wm2c, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m843access$flingWithNestedScrollTK7Wm2c(com.android.compose.gesture.NestedDraggableNode r17, long r18, kotlin.jvm.functions.Function2 r20, kotlin.coroutines.jvm.internal.ContinuationImpl r21) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.gesture.NestedDraggableNode.m843access$flingWithNestedScrollTK7Wm2c(com.android.compose.gesture.NestedDraggableNode, long, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$onDrag(NestedDraggableNode nestedDraggableNode, NestedDraggable.Controller controller, PointerInputChange pointerInputChange, float f, VelocityTracker velocityTracker) {
        nestedDraggableNode.getClass();
        VelocityTrackerKt.m542addPointerInputChange0AR0LA0(velocityTracker, pointerInputChange, 0L);
        int i = 1;
        if (!controller.isReadyToDrag()) {
            nestedDraggableNode.ignoreNextDrag = true;
            return;
        }
        if (nestedDraggableNode.ignoreNextDrag) {
            nestedDraggableNode.ignoreNextDrag = false;
            return;
        }
        long jM849toOffsettuRUvjQ$1 = nestedDraggableNode.m849toOffsettuRUvjQ$1(f);
        NestedDraggableNode$$ExternalSyntheticLambda2 nestedDraggableNode$$ExternalSyntheticLambda2 = new NestedDraggableNode$$ExternalSyntheticLambda2(i);
        nestedDraggableNode$$ExternalSyntheticLambda2.f$0 = nestedDraggableNode;
        nestedDraggableNode$$ExternalSyntheticLambda2.f$1 = controller;
        VarHandle.storeStoreFence();
        nestedDraggableNode.m846scrollWithOverscroll8S9VItk(jM849toOffsettuRUvjQ$1, nestedDraggableNode$$ExternalSyntheticLambda2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        if (r8.mo24applyToFlingBMRW4eQ(r5, r12, r0) == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: flingWithOverscroll-xgHb9do, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m845flingWithOverscrollxgHb9do(androidx.compose.foundation.OverscrollEffect r8, long r9, kotlin.jvm.functions.Function2 r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof com.android.compose.gesture.NestedDraggableNode$flingWithOverscroll$2
            if (r0 == 0) goto L13
            r0 = r12
            com.android.compose.gesture.NestedDraggableNode$flingWithOverscroll$2 r0 = (com.android.compose.gesture.NestedDraggableNode$flingWithOverscroll$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.compose.gesture.NestedDraggableNode$flingWithOverscroll$2 r0 = new com.android.compose.gesture.NestedDraggableNode$flingWithOverscroll$2
            r0.<init>(r7, r12)
        L18:
            java.lang.Object r12 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L48
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r7 = r0.L$1
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r7 = r0.L$0
            androidx.compose.foundation.OverscrollEffect r7 = (androidx.compose.foundation.OverscrollEffect) r7
            kotlin.ResultKt.throwOnFailure(r12)
            return r12
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            long r9 = r0.J$0
            java.lang.Object r7 = r0.L$1
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r7 = r0.L$0
            androidx.compose.foundation.OverscrollEffect r7 = (androidx.compose.foundation.OverscrollEffect) r7
            kotlin.ResultKt.throwOnFailure(r12)
            goto L6c
        L48:
            kotlin.ResultKt.throwOnFailure(r12)
            float r12 = r7.m847toFloatTH1AsA0$1(r9)
            long r5 = r7.m850toVelocityadjELrA$1(r12)
            r7 = 0
            if (r8 == 0) goto L71
            com.android.compose.gesture.NestedDraggableNode$flingWithOverscroll$3 r12 = new com.android.compose.gesture.NestedDraggableNode$flingWithOverscroll$3
            r12.<init>(r7, r11)
            r0.L$0 = r7
            r0.L$1 = r7
            r0.J$0 = r9
            r0.J$1 = r5
            r0.label = r4
            java.lang.Object r7 = r8.mo24applyToFlingBMRW4eQ(r5, r12, r0)
            if (r7 != r1) goto L6c
            goto L85
        L6c:
            androidx.compose.ui.unit.Velocity r7 = androidx.compose.ui.unit.Velocity.m775boximpl(r9)
            return r7
        L71:
            androidx.compose.ui.unit.Velocity r8 = androidx.compose.ui.unit.Velocity.m775boximpl(r5)
            r0.L$0 = r7
            r0.L$1 = r7
            r0.J$0 = r9
            r0.J$1 = r5
            r0.label = r3
            java.lang.Object r7 = r11.invoke(r8, r0)
            if (r7 != r1) goto L86
        L85:
            return r1
        L86:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.gesture.NestedDraggableNode.m845flingWithOverscrollxgHb9do(androidx.compose.foundation.OverscrollEffect, long, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void maybeCreateNewController(float f, Function0 function0) {
        if (this.nestedDragsEnabled && this.nestedScrollController == null && !this.lastEventWasScrollWheel && this.lastFirstDown != null && ((Boolean) function0.invoke()).booleanValue()) {
            int size = this.pointersDown.size();
            int i = size < 1 ? 1 : size;
            Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(this.pointersDown.entrySet());
            PointerType pointerType = entry != null ? (PointerType) entry.getValue() : null;
            Offset offset = this.lastFirstDown;
            if (offset == null) {
                throw new IllegalStateException("Required value was null.");
            }
            long j = offset.packedValue;
            OverscrollEffect overscrollEffect = this.overscrollEffect;
            NestedDraggable.Controller controllerMo829onDragStartedw4f02Oo = this.draggable.mo829onDragStartedw4f02Oo(j, f, i, pointerType);
            NestedScrollController nestedScrollController = new NestedScrollController();
            nestedScrollController.this$0 = this;
            nestedScrollController.overscrollEffect = overscrollEffect;
            nestedScrollController.controller = controllerMo829onDragStartedw4f02Oo;
            VarHandle.storeStoreFence();
            this.nestedScrollController = nestedScrollController;
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void onCancelPointerInput() {
        this.trackWheelScroll.onCancelPointerInput();
        this.trackDownPositionDelegate.onCancelPointerInput();
        this.detectDragsDelegate.onCancelPointerInput();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        NestedScrollController nestedScrollController = this.nestedScrollController;
        if (nestedScrollController != null) {
            nestedScrollController.ensureOnDragStoppedIsCalled();
        }
        this.nestedScrollController = null;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public final void mo21onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        this.trackWheelScroll.mo21onPointerEventH0pRuoY(pointerEvent, pointerEventPass, j);
        this.trackDownPositionDelegate.mo21onPointerEventH0pRuoY(pointerEvent, pointerEventPass, j);
        this.detectDragsDelegate.mo21onPointerEventH0pRuoY(pointerEvent, pointerEventPass, j);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public final long mo81onPostScrollDzOQY0M(int i, long j, long j2) {
        if (i == 2) {
            if (this.nestedScrollController == null) {
                return 0L;
            }
            throw new IllegalStateException("Check failed.");
        }
        float fM848toFloatk4lQ0M$1 = m848toFloatk4lQ0M$1(j2);
        if (fM848toFloatk4lQ0M$1 == 0.0f) {
            return 0L;
        }
        float fSignum = Math.signum(fM848toFloatk4lQ0M$1);
        NestedDraggableNode$$ExternalSyntheticLambda0 nestedDraggableNode$$ExternalSyntheticLambda0 = new NestedDraggableNode$$ExternalSyntheticLambda0();
        nestedDraggableNode$$ExternalSyntheticLambda0.f$0 = this;
        nestedDraggableNode$$ExternalSyntheticLambda0.f$1 = fSignum;
        VarHandle.storeStoreFence();
        maybeCreateNewController(fSignum, nestedDraggableNode$$ExternalSyntheticLambda0);
        NestedScrollController nestedScrollController = this.nestedScrollController;
        if (nestedScrollController == null) {
            return 0L;
        }
        if (!nestedScrollController.controller.isReadyToDrag()) {
            this.ignoreNextDrag = true;
            return j2;
        }
        int i2 = 0;
        if (this.ignoreNextDrag) {
            this.ignoreNextDrag = false;
            return j2;
        }
        NestedDraggableNode$$ExternalSyntheticLambda2 nestedDraggableNode$$ExternalSyntheticLambda2 = new NestedDraggableNode$$ExternalSyntheticLambda2(i2);
        nestedDraggableNode$$ExternalSyntheticLambda2.f$0 = this;
        nestedDraggableNode$$ExternalSyntheticLambda2.f$1 = nestedScrollController;
        VarHandle.storeStoreFence();
        return m846scrollWithOverscroll8S9VItk(j2, nestedDraggableNode$$ExternalSyntheticLambda2);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    public final Object mo289onPreFlingQWom1Mo(long j, Continuation continuation) throws Throwable {
        NestedScrollController nestedScrollController = this.nestedScrollController;
        if (nestedScrollController == null) {
            return Velocity.m775boximpl(0L);
        }
        this.nestedScrollController = null;
        Object objAwaitInternal = BuildersKt.async(this.nestedScrollDispatcher.getCoroutineScope(), EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, new NestedDraggableNode$onPreFling$2(nestedScrollController, j, null)).awaitInternal(continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objAwaitInternal;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public final long mo171onPreScrollOzD1aCk(int i, long j) {
        float fSignum = Math.signum(m848toFloatk4lQ0M$1(j));
        NestedDraggableNode$$ExternalSyntheticLambda1 nestedDraggableNode$$ExternalSyntheticLambda1 = new NestedDraggableNode$$ExternalSyntheticLambda1();
        nestedDraggableNode$$ExternalSyntheticLambda1.f$0 = i;
        nestedDraggableNode$$ExternalSyntheticLambda1.f$1 = this;
        nestedDraggableNode$$ExternalSyntheticLambda1.f$2 = fSignum;
        VarHandle.storeStoreFence();
        maybeCreateNewController(fSignum, nestedDraggableNode$$ExternalSyntheticLambda1);
        NestedScrollController nestedScrollController = this.nestedScrollController;
        if (nestedScrollController == null) {
            return 0L;
        }
        if (!nestedScrollController.controller.isReadyToDrag()) {
            this.ignoreNextDrag = true;
            return j;
        }
        int i2 = 0;
        if (this.ignoreNextDrag) {
            this.ignoreNextDrag = false;
            return j;
        }
        NestedDraggableNode$$ExternalSyntheticLambda2 nestedDraggableNode$$ExternalSyntheticLambda2 = new NestedDraggableNode$$ExternalSyntheticLambda2(i2);
        nestedDraggableNode$$ExternalSyntheticLambda2.f$0 = this;
        nestedDraggableNode$$ExternalSyntheticLambda2.f$1 = nestedScrollController;
        VarHandle.storeStoreFence();
        return m846scrollWithOverscroll8S9VItk(j, nestedDraggableNode$$ExternalSyntheticLambda2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: scrollWithOverscroll-8S9VItk, reason: not valid java name */
    public final long m846scrollWithOverscroll8S9VItk(long j, Function1 function1) {
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        if (overscrollEffect == null) {
            return ((Offset) function1.invoke(Offset.m379boximpl(j))).packedValue;
        }
        NestedDraggableNode$$ExternalSyntheticLambda4 nestedDraggableNode$$ExternalSyntheticLambda4 = new NestedDraggableNode$$ExternalSyntheticLambda4();
        nestedDraggableNode$$ExternalSyntheticLambda4.f$0 = function1;
        VarHandle.storeStoreFence();
        return overscrollEffect.mo25applyToScrollRhakbz0(j, 1, nestedDraggableNode$$ExternalSyntheticLambda4);
    }

    /* JADX INFO: renamed from: toFloat-TH1AsA0$1, reason: not valid java name */
    public final float m847toFloatTH1AsA0$1(long j) {
        int iOrdinal = this.orientation.ordinal();
        if (iOrdinal == 0) {
            return Velocity.m778getYimpl(j);
        }
        if (iOrdinal == 1) {
            return Velocity.m777getXimpl(j);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: toFloat-k-4lQ0M$1, reason: not valid java name */
    public final float m848toFloatk4lQ0M$1(long j) {
        int iOrdinal = this.orientation.ordinal();
        if (iOrdinal == 0) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        if (iOrdinal == 1) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: toOffset-tuRUvjQ$1, reason: not valid java name */
    public final long m849toOffsettuRUvjQ$1(float f) {
        int iOrdinal = this.orientation.ordinal();
        if (iOrdinal == 0) {
            return (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
        }
        if (iOrdinal != 1) {
            throw new NoWhenBranchMatchedException();
        }
        return (((long) Float.floatToRawIntBits(f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(0.0f)));
    }

    /* JADX INFO: renamed from: toVelocity-adjELrA$1, reason: not valid java name */
    public final long m850toVelocityadjELrA$1(float f) {
        int iOrdinal = this.orientation.ordinal();
        if (iOrdinal == 0) {
            return VelocityKt.Velocity(0.0f, f);
        }
        if (iOrdinal == 1) {
            return VelocityKt.Velocity(f, 0.0f);
        }
        throw new NoWhenBranchMatchedException();
    }
}
