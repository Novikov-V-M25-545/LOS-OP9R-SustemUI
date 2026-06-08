package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DragGestureDetectorKt {
    public static final float mouseToTouchSlopRatio = Dp.m739constructorimpl((float) 0.125d) / Dp.m739constructorimpl(18);

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$13, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass13 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Function2 $onDrag;
        final /* synthetic */ Function0 $onDragCancel;
        final /* synthetic */ Function1 $onDragEnd;
        final /* synthetic */ Function3 $onDragStart;
        final /* synthetic */ Orientation $orientationLock;
        final /* synthetic */ Ref$LongRef $overSlop;
        final /* synthetic */ Function0 $shouldAwaitTouchSlop;
        float F$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass13(Function0 function0, Ref$LongRef ref$LongRef, Orientation orientation, Function3 function3, Function2 function2, Function0 function02, Function1 function1, Continuation continuation) {
            super(continuation);
            this.$shouldAwaitTouchSlop = function0;
            this.$overSlop = ref$LongRef;
            this.$orientationLock = orientation;
            this.$onDragStart = function3;
            this.$onDrag = function2;
            this.$onDragCancel = function02;
            this.$onDragEnd = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass13 anonymousClass13 = new AnonymousClass13(this.$shouldAwaitTouchSlop, this.$overSlop, this.$orientationLock, this.$onDragStart, this.$onDrag, this.$onDragCancel, this.$onDragEnd, continuation);
            anonymousClass13.L$0 = obj;
            return anonymousClass13;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass13) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:149:0x042f, code lost:
        
            if (r4.awaitPointerEvent(r6, r23) == r1) goto L165;
         */
        /* JADX WARN: Code restructure failed: missing block: B:164:0x049e, code lost:
        
            if (r8 == r1) goto L165;
         */
        /* JADX WARN: Code restructure failed: missing block: B:199:0x0520, code lost:
        
            if (r9 == 0.0f) goto L163;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x018a, code lost:
        
            if (r5 != r1) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0194, code lost:
        
            if (r2 != false) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x02dc, code lost:
        
            if (r5 == r1) goto L165;
         */
        /* JADX WARN: Removed duplicated region for block: B:115:0x0384 A[PHI: r2 r3 r4 r5 r6 r7 r10 r11 r16 r18
  0x0384: PHI (r2v39 float) = (r2v24 float), (r2v40 float) binds: [B:8:0x0069, B:113:0x0380] A[DONT_GENERATE, DONT_INLINE]
  0x0384: PHI (r3v37 androidx.compose.ui.input.pointer.PointerInputChange) = 
  (r3v28 androidx.compose.ui.input.pointer.PointerInputChange)
  (r3v39 androidx.compose.ui.input.pointer.PointerInputChange)
 binds: [B:8:0x0069, B:113:0x0380] A[DONT_GENERATE, DONT_INLINE]
  0x0384: PHI (r4v28 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine) = 
  (r4v23 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
  (r4v31 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
 binds: [B:8:0x0069, B:113:0x0380] A[DONT_GENERATE, DONT_INLINE]
  0x0384: PHI (r5v36 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine) = 
  (r5v20 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
  (r5v38 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
 binds: [B:8:0x0069, B:113:0x0380] A[DONT_GENERATE, DONT_INLINE]
  0x0384: PHI (r6v28 java.lang.Object) = (r6v14 java.lang.Object), (r6v43 java.lang.Object) binds: [B:8:0x0069, B:113:0x0380] A[DONT_GENERATE, DONT_INLINE]
  0x0384: PHI (r7v29 androidx.compose.foundation.gestures.TouchSlopDetector) = 
  (r7v17 androidx.compose.foundation.gestures.TouchSlopDetector)
  (r7v30 androidx.compose.foundation.gestures.TouchSlopDetector)
 binds: [B:8:0x0069, B:113:0x0380] A[DONT_GENERATE, DONT_INLINE]
  0x0384: PHI (r10v16 kotlin.jvm.internal.Ref$LongRef) = (r10v14 kotlin.jvm.internal.Ref$LongRef), (r10v17 kotlin.jvm.internal.Ref$LongRef) binds: [B:8:0x0069, B:113:0x0380] A[DONT_GENERATE, DONT_INLINE]
  0x0384: PHI (r11v20 kotlin.jvm.internal.Ref$LongRef) = (r11v14 kotlin.jvm.internal.Ref$LongRef), (r11v21 kotlin.jvm.internal.Ref$LongRef) binds: [B:8:0x0069, B:113:0x0380] A[DONT_GENERATE, DONT_INLINE]
  0x0384: PHI (r16v19 long) = (r16v14 long), (r16v20 long) binds: [B:8:0x0069, B:113:0x0380] A[DONT_GENERATE, DONT_INLINE]
  0x0384: PHI (r18v19 long) = (r18v14 long), (r18v20 long) binds: [B:8:0x0069, B:113:0x0380] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:117:0x038f  */
        /* JADX WARN: Removed duplicated region for block: B:131:0x03c6  */
        /* JADX WARN: Removed duplicated region for block: B:142:0x03ed  */
        /* JADX WARN: Removed duplicated region for block: B:158:0x044e  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x017a  */
        /* JADX WARN: Removed duplicated region for block: B:210:0x0539  */
        /* JADX WARN: Removed duplicated region for block: B:211:0x053f  */
        /* JADX WARN: Removed duplicated region for block: B:220:0x03ac A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:232:0x0205 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x01a8  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x01ab  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x01dd A[PHI: r2 r3 r4 r5 r6 r9 r12 r13 r14 r16 r18
  0x01dd: PHI (r2v14 androidx.compose.foundation.gestures.TouchSlopDetector) = 
  (r2v13 androidx.compose.foundation.gestures.TouchSlopDetector)
  (r2v15 androidx.compose.foundation.gestures.TouchSlopDetector)
 binds: [B:11:0x00ea, B:31:0x01d9] A[DONT_GENERATE, DONT_INLINE]
  0x01dd: PHI (r3v11 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine) = 
  (r3v10 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
  (r3v14 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
 binds: [B:11:0x00ea, B:31:0x01d9] A[DONT_GENERATE, DONT_INLINE]
  0x01dd: PHI (r4v7 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine) = 
  (r4v6 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
  (r4v10 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
 binds: [B:11:0x00ea, B:31:0x01d9] A[DONT_GENERATE, DONT_INLINE]
  0x01dd: PHI (r5v8 androidx.compose.ui.input.pointer.PointerInputChange) = 
  (r5v7 androidx.compose.ui.input.pointer.PointerInputChange)
  (r5v9 androidx.compose.ui.input.pointer.PointerInputChange)
 binds: [B:11:0x00ea, B:31:0x01d9] A[DONT_GENERATE, DONT_INLINE]
  0x01dd: PHI (r6v4 float) = (r6v3 float), (r6v5 float) binds: [B:11:0x00ea, B:31:0x01d9] A[DONT_GENERATE, DONT_INLINE]
  0x01dd: PHI (r9v1 int) = (r9v0 int), (r9v11 int) binds: [B:11:0x00ea, B:31:0x01d9] A[DONT_GENERATE, DONT_INLINE]
  0x01dd: PHI (r12v3 java.lang.Object) = (r12v2 java.lang.Object), (r12v7 java.lang.Object) binds: [B:11:0x00ea, B:31:0x01d9] A[DONT_GENERATE, DONT_INLINE]
  0x01dd: PHI (r13v3 kotlin.jvm.internal.Ref$LongRef) = (r13v2 kotlin.jvm.internal.Ref$LongRef), (r13v4 kotlin.jvm.internal.Ref$LongRef) binds: [B:11:0x00ea, B:31:0x01d9] A[DONT_GENERATE, DONT_INLINE]
  0x01dd: PHI (r14v1 kotlin.jvm.internal.Ref$LongRef) = (r14v0 kotlin.jvm.internal.Ref$LongRef), (r14v3 kotlin.jvm.internal.Ref$LongRef) binds: [B:11:0x00ea, B:31:0x01d9] A[DONT_GENERATE, DONT_INLINE]
  0x01dd: PHI (r16v6 long) = (r16v5 long), (r16v7 long) binds: [B:11:0x00ea, B:31:0x01d9] A[DONT_GENERATE, DONT_INLINE]
  0x01dd: PHI (r18v6 long) = (r18v5 long), (r18v7 long) binds: [B:11:0x00ea, B:31:0x01d9] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x01e7  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x021e  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0241  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x028d  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x0292  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x02a0  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x02ab  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x034b -> B:80:0x02a9). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:111:0x0351 -> B:112:0x0366). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:141:0x03e5 -> B:112:0x0366). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:147:0x040e -> B:112:0x0366). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:149:0x042f -> B:151:0x0433). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:155:0x0442 -> B:80:0x02a9). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:164:0x049e -> B:166:0x04a1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x01a8 -> B:74:0x0290). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x020d -> B:43:0x020e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0256 -> B:74:0x0290). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0281 -> B:71:0x0287). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x0308 -> B:86:0x02c4). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 1398
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.AnonymousClass13.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass5 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Function2 $onDrag;
        final /* synthetic */ Function0 $onDragCancel;
        final /* synthetic */ Function0 $onDragEnd;
        final /* synthetic */ Function1 $onDragStart;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(Continuation continuation, Function0 function0, Function0 function02, Function1 function1, Function2 function2) {
            super(continuation);
            this.$onDragStart = function1;
            this.$onDragEnd = function0;
            this.$onDragCancel = function02;
            this.$onDrag = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(continuation, this.$onDragEnd, this.$onDragCancel, this.$onDragStart, this.$onDrag);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0059 A[Catch: CancellationException -> 0x0017, TryCatch #0 {CancellationException -> 0x0017, blocks: (B:8:0x0013, B:33:0x007e, B:35:0x0086, B:37:0x0093, B:39:0x009f, B:40:0x00a2, B:41:0x00a5, B:42:0x00ab, B:15:0x0026, B:27:0x0055, B:29:0x0059, B:18:0x002e, B:24:0x0046, B:21:0x003a), top: B:47:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0086 A[Catch: CancellationException -> 0x0017, TryCatch #0 {CancellationException -> 0x0017, blocks: (B:8:0x0013, B:33:0x007e, B:35:0x0086, B:37:0x0093, B:39:0x009f, B:40:0x00a2, B:41:0x00a5, B:42:0x00ab, B:15:0x0026, B:27:0x0055, B:29:0x0059, B:18:0x002e, B:24:0x0046, B:21:0x003a), top: B:47:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00ab A[Catch: CancellationException -> 0x0017, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0017, blocks: (B:8:0x0013, B:33:0x007e, B:35:0x0086, B:37:0x0093, B:39:0x009f, B:40:0x00a2, B:41:0x00a5, B:42:0x00ab, B:15:0x0026, B:27:0x0055, B:29:0x0059, B:18:0x002e, B:24:0x0046, B:21:0x003a), top: B:47:0x0007 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L32
                if (r1 == r4) goto L2a
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r0 = r7.L$0
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r0
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.util.concurrent.CancellationException -> L17
                goto L7e
            L17:
                r8 = move-exception
                goto Lb3
            L1a:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L22:
                java.lang.Object r1 = r7.L$0
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r1
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.util.concurrent.CancellationException -> L17
                goto L55
            L2a:
                java.lang.Object r1 = r7.L$0
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r1
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.util.concurrent.CancellationException -> L17
                goto L46
            L32:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                r1 = r8
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r1
                r7.L$0 = r1     // Catch: java.util.concurrent.CancellationException -> L17
                r7.label = r4     // Catch: java.util.concurrent.CancellationException -> L17
                r8 = 0
                java.lang.Object r8 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r1, r8, r7, r3)     // Catch: java.util.concurrent.CancellationException -> L17
                if (r8 != r0) goto L46
                goto L7c
            L46:
                androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8     // Catch: java.util.concurrent.CancellationException -> L17
                long r5 = r8.id     // Catch: java.util.concurrent.CancellationException -> L17
                r7.L$0 = r1     // Catch: java.util.concurrent.CancellationException -> L17
                r7.label = r3     // Catch: java.util.concurrent.CancellationException -> L17
                java.lang.Object r8 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m71awaitLongPressOrCancellationrnUCldI(r1, r5, r7)     // Catch: java.util.concurrent.CancellationException -> L17
                if (r8 != r0) goto L55
                goto L7c
            L55:
                androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8     // Catch: java.util.concurrent.CancellationException -> L17
                if (r8 == 0) goto Lb0
                kotlin.jvm.functions.Function1 r3 = r7.$onDragStart     // Catch: java.util.concurrent.CancellationException -> L17
                long r5 = r8.position     // Catch: java.util.concurrent.CancellationException -> L17
                androidx.compose.ui.geometry.Offset r5 = androidx.compose.ui.geometry.Offset.m379boximpl(r5)     // Catch: java.util.concurrent.CancellationException -> L17
                r3.invoke(r5)     // Catch: java.util.concurrent.CancellationException -> L17
                long r5 = r8.id     // Catch: java.util.concurrent.CancellationException -> L17
                kotlin.jvm.functions.Function2 r8 = r7.$onDrag     // Catch: java.util.concurrent.CancellationException -> L17
                androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda4 r3 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda4     // Catch: java.util.concurrent.CancellationException -> L17
                r3.<init>(r4)     // Catch: java.util.concurrent.CancellationException -> L17
                r3.f$0 = r8     // Catch: java.util.concurrent.CancellationException -> L17
                java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.util.concurrent.CancellationException -> L17
                r7.L$0 = r1     // Catch: java.util.concurrent.CancellationException -> L17
                r7.label = r2     // Catch: java.util.concurrent.CancellationException -> L17
                java.lang.Object r8 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m73dragjO51t88(r1, r5, r3, r7)     // Catch: java.util.concurrent.CancellationException -> L17
                if (r8 != r0) goto L7d
            L7c:
                return r0
            L7d:
                r0 = r1
            L7e:
                java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.util.concurrent.CancellationException -> L17
                boolean r8 = r8.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L17
                if (r8 == 0) goto Lab
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r8 = r0.this$0     // Catch: java.util.concurrent.CancellationException -> L17
                androidx.compose.ui.input.pointer.PointerEvent r8 = r8.currentEvent     // Catch: java.util.concurrent.CancellationException -> L17
                java.util.List r8 = r8.changes     // Catch: java.util.concurrent.CancellationException -> L17
                int r0 = r8.size()     // Catch: java.util.concurrent.CancellationException -> L17
                r1 = 0
            L91:
                if (r1 >= r0) goto La5
                java.lang.Object r2 = r8.get(r1)     // Catch: java.util.concurrent.CancellationException -> L17
                androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2     // Catch: java.util.concurrent.CancellationException -> L17
                boolean r3 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUp(r2)     // Catch: java.util.concurrent.CancellationException -> L17
                if (r3 == 0) goto La2
                r2.consume()     // Catch: java.util.concurrent.CancellationException -> L17
            La2:
                int r1 = r1 + 1
                goto L91
            La5:
                kotlin.jvm.functions.Function0 r8 = r7.$onDragEnd     // Catch: java.util.concurrent.CancellationException -> L17
                r8.invoke()     // Catch: java.util.concurrent.CancellationException -> L17
                goto Lb0
            Lab:
                kotlin.jvm.functions.Function0 r8 = r7.$onDragCancel     // Catch: java.util.concurrent.CancellationException -> L17
                r8.invoke()     // Catch: java.util.concurrent.CancellationException -> L17
            Lb0:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            Lb3:
                kotlin.jvm.functions.Function0 r7 = r7.$onDragCancel
                r7.invoke()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.AnonymousClass5.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05245 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Function0 $onDragCancel;
        final /* synthetic */ Function0 $onDragEnd;
        final /* synthetic */ Function1 $onDragStart;
        final /* synthetic */ Function2 $onHorizontalDrag;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05245(Continuation continuation, Function0 function0, Function0 function02, Function1 function1, Function2 function2) {
            super(continuation);
            this.$onDragStart = function1;
            this.$onHorizontalDrag = function2;
            this.$onDragEnd = function0;
            this.$onDragCancel = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C05245 c05245 = new C05245(continuation, this.$onDragEnd, this.$onDragCancel, this.$onDragStart, this.$onHorizontalDrag);
            c05245.L$0 = obj;
            return c05245;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05245) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x009d, code lost:
        
            if (r12 == r0) goto L23;
         */
        /* JADX WARN: Removed duplicated region for block: B:21:0x006e  */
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
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L34
                if (r1 == r5) goto L2b
                if (r1 == r4) goto L1e
                if (r1 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r12)
                r10 = r11
                goto La0
            L16:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1e:
                java.lang.Object r1 = r11.L$1
                kotlin.jvm.internal.Ref$FloatRef r1 = (kotlin.jvm.internal.Ref$FloatRef) r1
                java.lang.Object r5 = r11.L$0
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r5 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r5
                kotlin.ResultKt.throwOnFailure(r12)
                r10 = r11
                goto L6a
            L2b:
                java.lang.Object r1 = r11.L$0
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r1
                kotlin.ResultKt.throwOnFailure(r12)
            L32:
                r5 = r1
                goto L47
            L34:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.L$0
                r1 = r12
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r1
                r11.L$0 = r1
                r11.label = r5
                java.lang.Object r12 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r1, r2, r11, r4)
                if (r12 != r0) goto L32
                goto L9f
            L47:
                androidx.compose.ui.input.pointer.PointerInputChange r12 = (androidx.compose.ui.input.pointer.PointerInputChange) r12
                kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
                r1.<init>()
                long r6 = r12.id
                int r8 = r12.type
                androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5$$ExternalSyntheticLambda0 r9 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5$$ExternalSyntheticLambda0
                r9.<init>()
                r9.f$0 = r1
                java.lang.invoke.VarHandle.storeStoreFence()
                r11.L$0 = r5
                r11.L$1 = r1
                r11.label = r4
                r10 = r11
                java.lang.Object r12 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m69awaitHorizontalPointerSlopOrCancellationgDDlDlE(r5, r6, r8, r9, r10)
                if (r12 != r0) goto L6a
                goto L9f
            L6a:
                androidx.compose.ui.input.pointer.PointerInputChange r12 = (androidx.compose.ui.input.pointer.PointerInputChange) r12
                if (r12 == 0) goto Lb3
                kotlin.jvm.functions.Function1 r11 = r10.$onDragStart
                long r6 = r12.position
                androidx.compose.ui.geometry.Offset r6 = androidx.compose.ui.geometry.Offset.m379boximpl(r6)
                r11.invoke(r6)
                kotlin.jvm.functions.Function2 r11 = r10.$onHorizontalDrag
                float r1 = r1.element
                java.lang.Float r6 = new java.lang.Float
                r6.<init>(r1)
                r11.invoke(r12, r6)
                long r11 = r12.id
                kotlin.jvm.functions.Function2 r1 = r10.$onHorizontalDrag
                androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda4 r6 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda4
                r6.<init>(r4)
                r6.f$0 = r1
                java.lang.invoke.VarHandle.storeStoreFence()
                r10.L$0 = r2
                r10.L$1 = r2
                r10.label = r3
                java.lang.Object r12 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m74horizontalDragjO51t88(r5, r11, r6, r10)
                if (r12 != r0) goto La0
            L9f:
                return r0
            La0:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r11 = r12.booleanValue()
                if (r11 == 0) goto Lae
                kotlin.jvm.functions.Function0 r11 = r10.$onDragEnd
                r11.invoke()
                goto Lb3
            Lae:
                kotlin.jvm.functions.Function0 r11 = r10.$onDragCancel
                r11.invoke()
            Lb3:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.C05245.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c3, code lost:
    
        if (androidx.compose.ui.geometry.Offset.m381equalsimpl0(androidx.compose.ui.input.pointer.PointerEventKt.positionChangeInternal(r11, true), 0) == false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0064 -> B:22:0x0069). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: awaitDragOrCancellation-rnUCldI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m68awaitDragOrCancellationrnUCldI(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine r17, long r18, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.m68awaitDragOrCancellationrnUCldI(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ba A[PHI: r0 r1 r2 r5 r10 r11 r12
  0x00ba: PHI (r0v3 kotlin.jvm.functions.Function2) = (r0v4 kotlin.jvm.functions.Function2), (r0v7 kotlin.jvm.functions.Function2) binds: [B:21:0x00b6, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00ba: PHI (r1v1 androidx.compose.foundation.gestures.TouchSlopDetector) = 
  (r1v3 androidx.compose.foundation.gestures.TouchSlopDetector)
  (r1v8 androidx.compose.foundation.gestures.TouchSlopDetector)
 binds: [B:21:0x00b6, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00ba: PHI (r2v3 java.lang.Object) = (r2v15 java.lang.Object), (r2v1 java.lang.Object) binds: [B:21:0x00b6, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00ba: PHI (r5v2 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine) = 
  (r5v4 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
  (r5v9 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
 binds: [B:21:0x00b6, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00ba: PHI (r10v1 java.lang.Object) = (r10v8 java.lang.Object), (r10v0 java.lang.Object) binds: [B:21:0x00b6, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00ba: PHI (r11v5 float) = (r11v6 float), (r11v10 float) binds: [B:21:0x00b6, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00ba: PHI (r12v2 kotlin.jvm.internal.Ref$LongRef) = (r12v4 kotlin.jvm.internal.Ref$LongRef), (r12v9 kotlin.jvm.internal.Ref$LongRef) binds: [B:21:0x00b6, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0173 -> B:60:0x0177). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: awaitHorizontalPointerSlopOrCancellation-gDDlDlE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m69awaitHorizontalPointerSlopOrCancellationgDDlDlE(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine r19, long r20, int r22, androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5$$ExternalSyntheticLambda0 r23, kotlin.coroutines.jvm.internal.BaseContinuationImpl r24) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.m69awaitHorizontalPointerSlopOrCancellationgDDlDlE(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine, long, int, androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5$$ExternalSyntheticLambda0, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8 A[PHI: r0 r1 r2 r5 r10 r11 r12
  0x00b8: PHI (r0v3 kotlin.jvm.functions.Function2) = (r0v4 kotlin.jvm.functions.Function2), (r0v7 kotlin.jvm.functions.Function2) binds: [B:21:0x00b4, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r1v1 androidx.compose.foundation.gestures.TouchSlopDetector) = 
  (r1v3 androidx.compose.foundation.gestures.TouchSlopDetector)
  (r1v8 androidx.compose.foundation.gestures.TouchSlopDetector)
 binds: [B:21:0x00b4, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r2v3 java.lang.Object) = (r2v15 java.lang.Object), (r2v1 java.lang.Object) binds: [B:21:0x00b4, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r5v2 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine) = 
  (r5v4 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
  (r5v9 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
 binds: [B:21:0x00b4, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r10v1 java.lang.Object) = (r10v8 java.lang.Object), (r10v0 java.lang.Object) binds: [B:21:0x00b4, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r11v5 float) = (r11v6 float), (r11v10 float) binds: [B:21:0x00b4, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r12v1 kotlin.jvm.internal.Ref$LongRef) = (r12v3 kotlin.jvm.internal.Ref$LongRef), (r12v8 kotlin.jvm.internal.Ref$LongRef) binds: [B:21:0x00b4, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0171 -> B:60:0x0175). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: awaitHorizontalTouchSlopOrCancellation-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m70awaitHorizontalTouchSlopOrCancellationjO51t88(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine r19, long r20, com.android.compose.gesture.NestedDraggableNode$detectDrags$2$$ExternalSyntheticLambda0 r22, kotlin.coroutines.jvm.internal.BaseContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.m70awaitHorizontalTouchSlopOrCancellationjO51t88(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine, long, com.android.compose.gesture.NestedDraggableNode$detectDrags$2$$ExternalSyntheticLambda0, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v3, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX INFO: renamed from: awaitLongPressOrCancellation-rnUCldI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m71awaitLongPressOrCancellationrnUCldI(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine r9, long r10, kotlin.coroutines.jvm.internal.BaseContinuationImpl r12) {
        /*
            boolean r0 = r12 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1
            if (r0 == 0) goto L13
            r0 = r12
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1 r0 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1 r0 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r9 = r0.L$2
            kotlin.jvm.internal.Ref$BooleanRef r9 = (kotlin.jvm.internal.Ref$BooleanRef) r9
            java.lang.Object r10 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref$ObjectRef) r10
            java.lang.Object r11 = r0.L$0
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            goto L9f
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3c:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r12 = r9.this$0
            androidx.compose.ui.input.pointer.PointerEvent r12 = r12.currentEvent
            boolean r12 = m75isPointerUpDmW0f2w(r12, r10)
            if (r12 == 0) goto L4a
            goto Lab
        L4a:
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r12 = r9.this$0
            androidx.compose.ui.input.pointer.PointerEvent r12 = r12.currentEvent
            java.util.List r12 = r12.changes
            int r2 = r12.size()
            r5 = 0
        L55:
            if (r5 >= r2) goto L6a
            java.lang.Object r6 = r12.get(r5)
            r7 = r6
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            long r7 = r7.id
            boolean r7 = androidx.compose.ui.input.pointer.PointerId.m533equalsimpl0(r7, r10)
            if (r7 == 0) goto L67
            goto L6b
        L67:
            int r5 = r5 + 1
            goto L55
        L6a:
            r6 = r4
        L6b:
            r11 = r6
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            if (r11 != 0) goto L71
            goto Lab
        L71:
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r12 = new kotlin.jvm.internal.Ref$ObjectRef
            r12.<init>()
            r12.element = r11
            androidx.compose.ui.platform.ViewConfiguration r2 = r9.getViewConfiguration()
            long r5 = r2.getLongPressTimeoutMillis()
            kotlin.jvm.internal.Ref$BooleanRef r2 = new kotlin.jvm.internal.Ref$BooleanRef     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            r2.<init>()     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2 r7 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            r7.<init>(r2, r12, r10, r4)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            r0.L$0 = r11     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            r0.L$1 = r10     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            r0.L$2 = r2     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            r0.label = r3     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            java.lang.Object r9 = r9.withTimeout(r5, r7, r0)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            if (r9 != r1) goto L9e
            return r1
        L9e:
            r9 = r2
        L9f:
            boolean r9 = r9.element     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            if (r9 == 0) goto Lab
            java.lang.Object r9 = r10.element     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            if (r9 != 0) goto Laa
            return r11
        Laa:
            return r9
        Lab:
            return r4
        Lac:
            java.lang.Object r9 = r10.element
            androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
            if (r9 != 0) goto Lb3
            goto Lb4
        Lb3:
            r11 = r9
        Lb4:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.m71awaitLongPressOrCancellationrnUCldI(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine, long, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8 A[PHI: r0 r1 r2 r5 r10 r11 r12
  0x00b8: PHI (r0v3 kotlin.jvm.functions.Function2) = (r0v4 kotlin.jvm.functions.Function2), (r0v7 kotlin.jvm.functions.Function2) binds: [B:21:0x00b4, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r1v1 androidx.compose.foundation.gestures.TouchSlopDetector) = 
  (r1v3 androidx.compose.foundation.gestures.TouchSlopDetector)
  (r1v8 androidx.compose.foundation.gestures.TouchSlopDetector)
 binds: [B:21:0x00b4, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r2v3 java.lang.Object) = (r2v14 java.lang.Object), (r2v1 java.lang.Object) binds: [B:21:0x00b4, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r5v2 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine) = 
  (r5v4 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
  (r5v9 androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine)
 binds: [B:21:0x00b4, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r10v1 java.lang.Object) = (r10v8 java.lang.Object), (r10v0 java.lang.Object) binds: [B:21:0x00b4, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r11v5 float) = (r11v6 float), (r11v10 float) binds: [B:21:0x00b4, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r12v1 kotlin.jvm.internal.Ref$LongRef) = (r12v3 kotlin.jvm.internal.Ref$LongRef), (r12v8 kotlin.jvm.internal.Ref$LongRef) binds: [B:21:0x00b4, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0174 -> B:60:0x0178). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: awaitVerticalTouchSlopOrCancellation-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m72awaitVerticalTouchSlopOrCancellationjO51t88(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine r19, long r20, com.android.compose.gesture.NestedDraggableNode$detectDrags$2$$ExternalSyntheticLambda0 r22, kotlin.coroutines.jvm.internal.BaseContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.m72awaitVerticalTouchSlopOrCancellationjO51t88(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine, long, com.android.compose.gesture.NestedDraggableNode$detectDrags$2$$ExternalSyntheticLambda0, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static final Object detectDragGestures(PointerInputScope pointerInputScope, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation) {
        DragGestureDetectorKt$$ExternalSyntheticLambda3 dragGestureDetectorKt$$ExternalSyntheticLambda3 = new DragGestureDetectorKt$$ExternalSyntheticLambda3();
        dragGestureDetectorKt$$ExternalSyntheticLambda3.f$0 = function1;
        VarHandle.storeStoreFence();
        DragGestureDetectorKt$$ExternalSyntheticLambda4 dragGestureDetectorKt$$ExternalSyntheticLambda4 = new DragGestureDetectorKt$$ExternalSyntheticLambda4(0);
        dragGestureDetectorKt$$ExternalSyntheticLambda4.f$0 = function0;
        VarHandle.storeStoreFence();
        Object objDetectDragGestures = detectDragGestures(pointerInputScope, null, dragGestureDetectorKt$$ExternalSyntheticLambda3, dragGestureDetectorKt$$ExternalSyntheticLambda4, function02, new DragGestureDetectorKt$$ExternalSyntheticLambda0(0), function2, continuation);
        return objDetectDragGestures == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectDragGestures : Unit.INSTANCE;
    }

    public static final Object detectDragGesturesAfterLongPress(PointerInputScope pointerInputScope, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation) {
        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new AnonymousClass5(null, function0, function02, function1, function2), continuation);
        return objAwaitEachGesture == CoroutineSingletons.COROUTINE_SUSPENDED ? objAwaitEachGesture : Unit.INSTANCE;
    }

    public static final Object detectHorizontalDragGestures(PointerInputScope pointerInputScope, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation) {
        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new C05245(null, function0, function02, function1, function2), continuation);
        return objAwaitEachGesture == CoroutineSingletons.COROUTINE_SUSPENDED ? objAwaitEachGesture : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0046 -> B:18:0x0049). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: drag-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m73dragjO51t88(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine r4, long r5, kotlin.jvm.functions.Function1 r7, kotlin.coroutines.jvm.internal.BaseContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1 r0 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1 r0 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r4 = r0.L$1
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            java.lang.Object r5 = r0.L$0
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r5 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r5
            kotlin.ResultKt.throwOnFailure(r8)
            r7 = r4
            r4 = r5
            goto L49
        L31:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L39:
            kotlin.ResultKt.throwOnFailure(r8)
        L3c:
            r0.L$0 = r4
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r8 = m68awaitDragOrCancellationrnUCldI(r4, r5, r0)
            if (r8 != r1) goto L49
            return r1
        L49:
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            if (r8 != 0) goto L50
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L50:
            boolean r5 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r8)
            if (r5 == 0) goto L59
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L59:
            r7.invoke(r8)
            long r5 = r8.id
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.m73dragjO51t88(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine, long, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0106, code lost:
    
        if (r0 == 0.0f) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0084 -> B:24:0x008a). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: horizontalDrag-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m74horizontalDragjO51t88(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine r17, long r18, kotlin.jvm.functions.Function1 r20, kotlin.coroutines.jvm.internal.BaseContinuationImpl r21) {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.m74horizontalDragjO51t88(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine, long, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    /* JADX INFO: renamed from: isPointerUp-DmW0f2w, reason: not valid java name */
    public static final boolean m75isPointerUpDmW0f2w(PointerEvent pointerEvent, long j) {
        Object obj;
        List list = pointerEvent.changes;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (PointerId.m533equalsimpl0(((PointerInputChange) obj).id, j)) {
                break;
            }
            i++;
        }
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        if (pointerInputChange != null && pointerInputChange.pressed) {
            z = true;
        }
        return true ^ z;
    }

    /* JADX INFO: renamed from: pointerSlop-E8SPZFQ, reason: not valid java name */
    public static final float m76pointerSlopE8SPZFQ(ViewConfiguration viewConfiguration, int i) {
        return i == 2 ? viewConfiguration.getTouchSlop() * mouseToTouchSlopRatio : viewConfiguration.getTouchSlop();
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0106, code lost:
    
        if (r0 == 0.0f) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0084 -> B:24:0x008a). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: verticalDrag-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m77verticalDragjO51t88(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine r17, long r18, com.android.compose.gesture.NestedDraggableNode$detectDrags$2$$ExternalSyntheticLambda1 r20, kotlin.coroutines.jvm.internal.BaseContinuationImpl r21) {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt.m77verticalDragjO51t88(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine, long, com.android.compose.gesture.NestedDraggableNode$detectDrags$2$$ExternalSyntheticLambda1, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static final Object detectDragGestures(PointerInputScope pointerInputScope, Orientation orientation, Function3 function3, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation) {
        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new AnonymousClass13(function02, new Ref$LongRef(), orientation, function3, function2, function0, function1, null), continuation);
        return objAwaitEachGesture == CoroutineSingletons.COROUTINE_SUSPENDED ? objAwaitEachGesture : Unit.INSTANCE;
    }
}
