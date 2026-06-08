package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.interaction.DragInteraction$Cancel;
import androidx.compose.foundation.interaction.DragInteraction$Start;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.indirect.AndroidIndirectTouchEvent;
import androidx.compose.ui.input.indirect.IndirectTouchInputModifierNode;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.VelocityKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DragGestureNode extends DelegatingNode implements PointerInputModifierNode, IndirectTouchInputModifierNode, CompositionLocalConsumerModifierNode {
    public Function1 canDrag;
    public BufferedChannel channel;
    public DragInteraction$Start dragInteraction;
    public boolean enabled;
    public IndirectTouchEventProcessor indirectTouchEventProcessor;
    public MutableInteractionSource interactionSource;
    public boolean isListeningForEvents;
    public long nodeOffset = 0;
    public Orientation orientationLock;
    public SuspendingPointerInputModifierNodeImpl pointerInputNode;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00021 extends SuspendLambda implements Function2 {
            final /* synthetic */ Ref$ObjectRef $event;
            /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ DragGestureNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00021(Ref$ObjectRef ref$ObjectRef, DragGestureNode dragGestureNode, Continuation continuation) {
                super(2, continuation);
                this.$event = ref$ObjectRef;
                this.this$0 = dragGestureNode;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00021 c00021 = new C00021(this.$event, this.this$0, continuation);
                c00021.L$0 = obj;
                return c00021;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00021) create((Function1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0045 -> B:25:0x0057). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0051 -> B:24:0x0054). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
                /*
                    r5 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r5.label
                    r2 = 1
                    if (r1 == 0) goto L1d
                    if (r1 != r2) goto L15
                    java.lang.Object r1 = r5.L$1
                    kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
                    java.lang.Object r3 = r5.L$0
                    kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L54
                L15:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L1d:
                    kotlin.ResultKt.throwOnFailure(r6)
                    java.lang.Object r6 = r5.L$0
                    kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
                    r3 = r6
                L25:
                    kotlin.jvm.internal.Ref$ObjectRef r6 = r5.$event
                    java.lang.Object r6 = r6.element
                    boolean r1 = r6 instanceof androidx.compose.foundation.gestures.DragEvent.DragStopped
                    if (r1 != 0) goto L5a
                    boolean r1 = r6 instanceof androidx.compose.foundation.gestures.DragEvent.DragCancelled
                    if (r1 != 0) goto L5a
                    boolean r1 = r6 instanceof androidx.compose.foundation.gestures.DragEvent.DragDelta
                    r4 = 0
                    if (r1 == 0) goto L39
                    androidx.compose.foundation.gestures.DragEvent$DragDelta r6 = (androidx.compose.foundation.gestures.DragEvent.DragDelta) r6
                    goto L3a
                L39:
                    r6 = r4
                L3a:
                    if (r6 == 0) goto L3f
                    r3.invoke(r6)
                L3f:
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r5.$event
                    androidx.compose.foundation.gestures.DragGestureNode r6 = r5.this$0
                    kotlinx.coroutines.channels.BufferedChannel r6 = r6.channel
                    if (r6 == 0) goto L57
                    r5.L$0 = r3
                    r5.L$1 = r1
                    r5.label = r2
                    java.lang.Object r6 = r6.receive(r5)
                    if (r6 != r0) goto L54
                    return r0
                L54:
                    r4 = r6
                    androidx.compose.foundation.gestures.DragEvent r4 = (androidx.compose.foundation.gestures.DragEvent) r4
                L57:
                    r1.element = r4
                    goto L25
                L5a:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureNode.AnonymousClass1.C00021.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DragGestureNode.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x00f2, code lost:
        
            if (androidx.compose.foundation.gestures.DragGestureNode.access$processDragCancel(r7, r6) != r0) goto L11;
         */
        /* JADX WARN: Path cross not found for [B:44:0x00d1, B:40:0x00bd], limit reached: 56 */
        /* JADX WARN: Path cross not found for [B:46:0x00d5, B:19:0x005c], limit reached: 56 */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0032 A[PHI: r1 r3
  0x0032: PHI (r1v14 kotlin.jvm.internal.Ref$ObjectRef) = (r1v6 kotlin.jvm.internal.Ref$ObjectRef), (r1v19 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:13:0x002f, B:36:0x00b4] A[DONT_GENERATE, DONT_INLINE]
  0x0032: PHI (r3v8 kotlinx.coroutines.CoroutineScope) = (r3v5 kotlinx.coroutines.CoroutineScope), (r3v10 kotlinx.coroutines.CoroutineScope) binds: [B:13:0x002f, B:36:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x005c A[PHI: r4
  0x005c: PHI (r4v7 kotlinx.coroutines.CoroutineScope) = 
  (r4v0 kotlinx.coroutines.CoroutineScope)
  (r4v3 kotlinx.coroutines.CoroutineScope)
  (r4v3 kotlinx.coroutines.CoroutineScope)
  (r4v3 kotlinx.coroutines.CoroutineScope)
  (r4v5 kotlinx.coroutines.CoroutineScope)
  (r4v8 kotlinx.coroutines.CoroutineScope)
 binds: [B:18:0x0054, B:45:0x00d3, B:47:0x00e2, B:41:0x00cc, B:30:0x008a, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00bd A[Catch: CancellationException -> 0x00cf, TryCatch #0 {CancellationException -> 0x00cf, blocks: (B:38:0x00b7, B:40:0x00bd, B:44:0x00d1, B:46:0x00d5), top: B:55:0x00b7 }] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00d1 A[Catch: CancellationException -> 0x00cf, TryCatch #0 {CancellationException -> 0x00cf, blocks: (B:38:0x00b7, B:40:0x00bd, B:44:0x00d1, B:46:0x00d5), top: B:55:0x00b7 }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00f5  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008a -> B:19:0x005c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00cc -> B:19:0x005c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00d3 -> B:19:0x005c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00e2 -> B:19:0x005c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00f2 -> B:11:0x0025). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 266
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureNode.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public DragGestureNode(Function1 function1, boolean z, MutableInteractionSource mutableInteractionSource, Orientation orientation) {
        this.orientationLock = orientation;
        this.canDrag = function1;
        this.enabled = z;
        this.interactionSource = mutableInteractionSource;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$processDragCancel(androidx.compose.foundation.gestures.DragGestureNode r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1
            if (r0 == 0) goto L16
            r0 = r6
            androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1 r0 = (androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1 r0 = new androidx.compose.foundation.gestures.DragGestureNode$processDragCancel$1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.foundation.interaction.DragInteraction$Start r6 = r5.dragInteraction
            if (r6 == 0) goto L50
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r5.interactionSource
            if (r2 == 0) goto L4d
            androidx.compose.foundation.interaction.DragInteraction$Cancel r4 = new androidx.compose.foundation.interaction.DragInteraction$Cancel
            r4.<init>(r6)
            r0.label = r3
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r2 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r2
            java.lang.Object r6 = r2.emit(r4, r0)
            if (r6 != r1) goto L4d
            return r1
        L4d:
            r6 = 0
            r5.dragInteraction = r6
        L50:
            r0 = 0
            r5.mo63onDragStoppedTH1AsA0(r0)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureNode.access$processDragCancel(androidx.compose.foundation.gestures.DragGestureNode, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$processDragStart(androidx.compose.foundation.gestures.DragGestureNode r6, androidx.compose.foundation.gestures.DragEvent.DragStarted r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1
            if (r0 == 0) goto L16
            r0 = r8
            androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1 r0 = (androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1 r0 = new androidx.compose.foundation.gestures.DragGestureNode$processDragStart$1
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r7 = r0.L$1
            androidx.compose.foundation.interaction.DragInteraction$Start r7 = (androidx.compose.foundation.interaction.DragInteraction$Start) r7
            java.lang.Object r0 = r0.L$0
            androidx.compose.foundation.gestures.DragEvent$DragStarted r0 = (androidx.compose.foundation.gestures.DragEvent.DragStarted) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7c
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            java.lang.Object r7 = r0.L$0
            androidx.compose.foundation.gestures.DragEvent$DragStarted r7 = (androidx.compose.foundation.gestures.DragEvent.DragStarted) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L62
        L45:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.interaction.DragInteraction$Start r8 = r6.dragInteraction
            if (r8 == 0) goto L62
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r6.interactionSource
            if (r2 == 0) goto L62
            androidx.compose.foundation.interaction.DragInteraction$Cancel r5 = new androidx.compose.foundation.interaction.DragInteraction$Cancel
            r5.<init>(r8)
            r0.L$0 = r7
            r0.label = r4
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r2 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r2
            java.lang.Object r8 = r2.emit(r5, r0)
            if (r8 != r1) goto L62
            goto L79
        L62:
            androidx.compose.foundation.interaction.DragInteraction$Start r8 = new androidx.compose.foundation.interaction.DragInteraction$Start
            r8.<init>()
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r6.interactionSource
            if (r2 == 0) goto L7e
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r3
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r2 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r2
            java.lang.Object r0 = r2.emit(r8, r0)
            if (r0 != r1) goto L7a
        L79:
            return r1
        L7a:
            r0 = r7
            r7 = r8
        L7c:
            r8 = r7
            r7 = r0
        L7e:
            r6.dragInteraction = r8
            long r7 = r7.startPoint
            r6.mo62onDragStartedk4lQ0M(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureNode.access$processDragStart(androidx.compose.foundation.gestures.DragGestureNode, androidx.compose.foundation.gestures.DragEvent$DragStarted, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$processDragStop(androidx.compose.foundation.gestures.DragGestureNode r5, androidx.compose.foundation.gestures.DragEvent.DragStopped r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1
            if (r0 == 0) goto L16
            r0 = r7
            androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1 r0 = (androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1 r0 = new androidx.compose.foundation.gestures.DragGestureNode$processDragStop$1
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.L$0
            androidx.compose.foundation.gestures.DragEvent$DragStopped r6 = (androidx.compose.foundation.gestures.DragEvent.DragStopped) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L58
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.foundation.interaction.DragInteraction$Start r7 = r5.dragInteraction
            if (r7 == 0) goto L5b
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r5.interactionSource
            if (r2 == 0) goto L58
            androidx.compose.foundation.interaction.DragInteraction$Stop r4 = new androidx.compose.foundation.interaction.DragInteraction$Stop
            r4.<init>()
            r4.start = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.L$0 = r6
            r0.label = r3
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r2 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r2
            java.lang.Object r7 = r2.emit(r4, r0)
            if (r7 != r1) goto L58
            return r1
        L58:
            r7 = 0
            r5.dragInteraction = r7
        L5b:
            long r6 = r6.velocity
            r5.mo63onDragStoppedTH1AsA0(r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureNode.access$processDragStop(androidx.compose.foundation.gestures.DragGestureNode, androidx.compose.foundation.gestures.DragEvent$DragStopped, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void disposeInteractionSource$1() {
        DragInteraction$Start dragInteraction$Start = this.dragInteraction;
        if (dragInteraction$Start != null) {
            MutableInteractionSource mutableInteractionSource = this.interactionSource;
            if (mutableInteractionSource != null) {
                ((MutableInteractionSourceImpl) mutableInteractionSource).tryEmit(new DragInteraction$Cancel(dragInteraction$Start));
            }
            this.dragInteraction = null;
        }
    }

    public abstract Object drag(Continuation continuation, Function2 function2);

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void onCancelPointerInput() {
        IndirectTouchEventProcessor indirectTouchEventProcessor = this.indirectTouchEventProcessor;
        if (indirectTouchEventProcessor != null) {
            indirectTouchEventProcessor.resetProcessor();
        }
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = this.pointerInputNode;
        if (suspendingPointerInputModifierNodeImpl != null) {
            suspendingPointerInputModifierNodeImpl.onCancelPointerInput();
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.isListeningForEvents = false;
        disposeInteractionSource$1();
        this.nodeOffset = 0L;
    }

    /* JADX INFO: renamed from: onDragStarted-k-4lQ0M */
    public abstract void mo62onDragStartedk4lQ0M(long j);

    /* JADX INFO: renamed from: onDragStopped-TH1AsA0 */
    public abstract void mo63onDragStoppedTH1AsA0(long j);

    /* JADX WARN: Failed to inline method: androidx.compose.foundation.gestures.DraggableKt.access$toFloat-3MmeM6k(long, androidx.compose.foundation.gestures.Orientation):float */
    /* JADX WARN: Not passed register '(r0v1 androidx.compose.foundation.gestures.Orientation)' in method call: androidx.compose.foundation.gestures.DraggableKt.access$toFloat-3MmeM6k(long, androidx.compose.foundation.gestures.Orientation):float */
    @Override // androidx.compose.ui.input.indirect.IndirectTouchInputModifierNode
    public final boolean onIndirectTouchEvent(AndroidIndirectTouchEvent androidIndirectTouchEvent) {
        Orientation orientation;
        long jFloatToRawIntBits;
        boolean z = false;
        z = false;
        boolean z2 = false;
        if (!this.enabled || (orientation = this.orientationLock) == null) {
            return false;
        }
        if (this.indirectTouchEventProcessor == null) {
            DragGestureNode$$ExternalSyntheticLambda0 dragGestureNode$$ExternalSyntheticLambda0 = new DragGestureNode$$ExternalSyntheticLambda0(z ? 1 : 0);
            dragGestureNode$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            DragGestureNode$$ExternalSyntheticLambda1 dragGestureNode$$ExternalSyntheticLambda1 = new DragGestureNode$$ExternalSyntheticLambda1();
            dragGestureNode$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            IndirectTouchEventProcessor indirectTouchEventProcessor = new IndirectTouchEventProcessor();
            indirectTouchEventProcessor.startGestureTrigger = dragGestureNode$$ExternalSyntheticLambda0;
            indirectTouchEventProcessor.onDragEvent = dragGestureNode$$ExternalSyntheticLambda1;
            indirectTouchEventProcessor.previousIndirectTouchPosition = 0L;
            indirectTouchEventProcessor.positionAccumulator = 0L;
            indirectTouchEventProcessor.startEventPosition = 0L;
            indirectTouchEventProcessor.touchInputEventSmoother = new TouchInputEventSmoother();
            VarHandle.storeStoreFence();
            this.indirectTouchEventProcessor = indirectTouchEventProcessor;
        }
        IndirectTouchEventProcessor indirectTouchEventProcessor2 = this.indirectTouchEventProcessor;
        indirectTouchEventProcessor2.getClass();
        ViewConfiguration viewConfiguration = (ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.LocalViewConfiguration);
        DragGestureNode$$ExternalSyntheticLambda1 dragGestureNode$$ExternalSyntheticLambda12 = indirectTouchEventProcessor2.onDragEvent;
        if (indirectTouchEventProcessor2.velocityTracker == null) {
            indirectTouchEventProcessor2.velocityTracker = new VelocityTracker();
        }
        long jM90smoothEventPositiondBAh8RU = indirectTouchEventProcessor2.touchInputEventSmoother.m90smoothEventPositiondBAh8RU(androidIndirectTouchEvent, orientation);
        long j = androidIndirectTouchEvent.uptimeMillis;
        int i = androidIndirectTouchEvent.type;
        boolean z3 = true;
        if (i == 1) {
            indirectTouchEventProcessor2.resetProcessor();
            VelocityTracker velocityTracker = indirectTouchEventProcessor2.velocityTracker;
            if (velocityTracker == null) {
                throw new IllegalArgumentException("VelocityTracker was not initialized.");
            }
            velocityTracker.m540addPositionUv8p0NA(j, jM90smoothEventPositiondBAh8RU);
            indirectTouchEventProcessor2.previousIndirectTouchPosition = jM90smoothEventPositiondBAh8RU;
            indirectTouchEventProcessor2.startEventPosition = jM90smoothEventPositiondBAh8RU;
            return false;
        }
        if (i != 3) {
            if (i != 2) {
                dragGestureNode$$ExternalSyntheticLambda12.invoke(DragEvent.DragCancelled.INSTANCE);
                indirectTouchEventProcessor2.resetProcessor();
                return false;
            }
            if (indirectTouchEventProcessor2.hasCrossedTouchSlop) {
                float maximumFlingVelocity = viewConfiguration.getMaximumFlingVelocity();
                VelocityTracker velocityTracker2 = indirectTouchEventProcessor2.velocityTracker;
                if (velocityTracker2 == null) {
                    throw new IllegalArgumentException("VelocityTracker was not initialized.");
                }
                dragGestureNode$$ExternalSyntheticLambda12.invoke(new DragEvent.DragStopped(velocityTracker2.m541calculateVelocityAH228Gc(VelocityKt.Velocity(maximumFlingVelocity, maximumFlingVelocity))));
                z = true;
            }
            indirectTouchEventProcessor2.resetProcessor();
            return z;
        }
        long jM383minusMKHz9U = Offset.m383minusMKHz9U(jM90smoothEventPositiondBAh8RU, indirectTouchEventProcessor2.previousIndirectTouchPosition);
        long jM384plusMKHz9U = Offset.m384plusMKHz9U(indirectTouchEventProcessor2.positionAccumulator, jM383minusMKHz9U);
        indirectTouchEventProcessor2.positionAccumulator = jM384plusMKHz9U;
        if (!indirectTouchEventProcessor2.hasCrossedTouchSlop && Math.abs(Float.intBitsToFloat((int) (orientation == Orientation.Vertical ? jM384plusMKHz9U & 4294967295L : jM384plusMKHz9U >> 32))) > viewConfiguration.getTouchSlop()) {
            indirectTouchEventProcessor2.hasCrossedTouchSlop = true;
            indirectTouchEventProcessor2.startGestureTrigger.invoke();
            float fSignum = Math.signum(DraggableKt.m78access$toFloat3MmeM6k(indirectTouchEventProcessor2.positionAccumulator, orientation)) * (Math.abs(DraggableKt.m78access$toFloat3MmeM6k(indirectTouchEventProcessor2.positionAccumulator, orientation)) - viewConfiguration.getTouchSlop());
            if (orientation == Orientation.Horizontal) {
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fSignum)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(0.0f)));
            } else {
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fSignum)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32);
            }
            jM383minusMKHz9U = jFloatToRawIntBits;
            dragGestureNode$$ExternalSyntheticLambda12.invoke(new DragEvent.DragStarted(indirectTouchEventProcessor2.startEventPosition));
            z2 = true;
        }
        if (!indirectTouchEventProcessor2.hasCrossedTouchSlop || Math.abs(DraggableKt.m78access$toFloat3MmeM6k(jM383minusMKHz9U, orientation)) <= 2.0f) {
            z3 = z2;
        } else {
            VelocityTracker velocityTracker3 = indirectTouchEventProcessor2.velocityTracker;
            if (velocityTracker3 == null) {
                throw new IllegalArgumentException("VelocityTracker was not initialized.");
            }
            velocityTracker3.m540addPositionUv8p0NA(j, jM90smoothEventPositiondBAh8RU);
            dragGestureNode$$ExternalSyntheticLambda12.invoke(new DragEvent.DragDelta(jM383minusMKHz9U));
        }
        indirectTouchEventProcessor2.previousIndirectTouchPosition = jM90smoothEventPositiondBAh8RU;
        return z3;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public void mo21onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        if (this.enabled && this.pointerInputNode == null) {
            DragGestureNode$initializePointerInputNode$1 dragGestureNode$initializePointerInputNode$1 = new DragGestureNode$initializePointerInputNode$1();
            dragGestureNode$initializePointerInputNode$1.this$0 = this;
            VarHandle.storeStoreFence();
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode = SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(dragGestureNode$initializePointerInputNode$1);
            delegate(suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode);
            this.pointerInputNode = suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode;
        }
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = this.pointerInputNode;
        if (suspendingPointerInputModifierNodeImpl != null) {
            suspendingPointerInputModifierNodeImpl.mo21onPointerEventH0pRuoY(pointerEvent, pointerEventPass, j);
        }
    }

    public abstract boolean startDragImmediately();

    public final void startListeningForEvents() {
        this.isListeningForEvents = true;
        if (this.channel == null) {
            this.channel = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
        }
        BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(null), 3);
    }

    public final void update(Function1 function1, boolean z, MutableInteractionSource mutableInteractionSource, Orientation orientation, boolean z2) {
        this.canDrag = function1;
        boolean z3 = true;
        if (this.enabled != z) {
            this.enabled = z;
            if (!z) {
                disposeInteractionSource$1();
                SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = this.pointerInputNode;
                if (suspendingPointerInputModifierNodeImpl != null) {
                    undelegate(suspendingPointerInputModifierNodeImpl);
                }
                this.pointerInputNode = null;
            }
            z2 = true;
        }
        if (!Intrinsics.areEqual(this.interactionSource, mutableInteractionSource)) {
            disposeInteractionSource$1();
            this.interactionSource = mutableInteractionSource;
        }
        if (this.orientationLock != orientation) {
            this.orientationLock = orientation;
        } else {
            z3 = z2;
        }
        if (z3) {
            IndirectTouchEventProcessor indirectTouchEventProcessor = this.indirectTouchEventProcessor;
            if (indirectTouchEventProcessor != null) {
                indirectTouchEventProcessor.resetProcessor();
            }
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl2 = this.pointerInputNode;
            if (suspendingPointerInputModifierNodeImpl2 != null) {
                suspendingPointerInputModifierNodeImpl2.resetPointerInputHandler();
            }
        }
    }
}
