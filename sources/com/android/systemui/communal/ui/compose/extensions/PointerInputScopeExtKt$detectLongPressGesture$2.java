package com.android.systemui.communal.ui.compose.extensions;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class PointerInputScopeExtKt$detectLongPressGesture$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $onLongPress;
    final /* synthetic */ PointerEventPass $pass;
    final /* synthetic */ PointerInputScope $this_detectLongPressGesture;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$detectLongPressGesture$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Function1 $onLongPress;
        final /* synthetic */ PointerEventPass $pass;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$detectLongPressGesture$2$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01061 extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ PointerEventPass $pass;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01061(PointerEventPass pointerEventPass, Continuation continuation) {
                super(continuation);
                this.$pass = pointerEventPass;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01061 c01061 = new C01061(this.$pass, continuation);
                c01061.L$0 = obj;
                return c01061;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01061) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                PointerEventPass pointerEventPass = this.$pass;
                this.L$0 = null;
                this.label = 1;
                Object objWaitForUpOrCancellation = TapGestureDetectorKt.waitForUpOrCancellation(pointerEventHandlerCoroutine, pointerEventPass, this);
                return objWaitForUpOrCancellation == coroutineSingletons ? coroutineSingletons : objWaitForUpOrCancellation;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PointerEventPass pointerEventPass, Function1 function1, Continuation continuation) {
            super(continuation);
            this.$pass = pointerEventPass;
            this.$onLongPress = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$pass, this.$onLongPress, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(7:0|2|(1:(3:(1:(1:7)(2:8|9))(3:10|28|11)|25|26)(1:13))(3:14|(0)|24)|17|30|18|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
        
            if (r0.withTimeout(r7, r10, r9) == r1) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
        
            r4 = r7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0083, code lost:
        
            if (com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt.access$consumeUntilUp(r0, r10, r9) == r1) goto L24;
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
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L36
                if (r2 == r5) goto L32
                if (r2 == r4) goto L28
                if (r2 != r3) goto L20
                java.lang.Object r0 = r9.L$2
                androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException r0 = (androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException) r0
                java.lang.Object r9 = r9.L$1
                androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto L86
            L20:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L28:
                long r4 = r9.J$0
                java.lang.Object r2 = r9.L$1
                androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L68
                goto L86
            L32:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L46
            L36:
                kotlin.ResultKt.throwOnFailure(r10)
                androidx.compose.ui.input.pointer.PointerEventPass r10 = r9.$pass
                r9.L$0 = r0
                r9.label = r5
                java.lang.Object r10 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r0, r10, r9, r5)
                if (r10 != r1) goto L46
                goto L85
            L46:
                r2 = r10
                androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
                androidx.compose.ui.platform.ViewConfiguration r10 = r0.getViewConfiguration()
                long r7 = r10.getLongPressTimeoutMillis()
                com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$detectLongPressGesture$2$1$1 r10 = new com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$detectLongPressGesture$2$1$1     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L67
                androidx.compose.ui.input.pointer.PointerEventPass r5 = r9.$pass     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L67
                r10.<init>(r5, r6)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L67
                r9.L$0 = r0     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L67
                r9.L$1 = r2     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L67
                r9.J$0 = r7     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L67
                r9.label = r4     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L67
                java.lang.Object r9 = r0.withTimeout(r7, r10, r9)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L67
                if (r9 != r1) goto L86
                goto L85
            L67:
                r4 = r7
            L68:
                kotlin.jvm.functions.Function1 r10 = r9.$onLongPress
                long r7 = r2.position
                androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m379boximpl(r7)
                r10.invoke(r2)
                androidx.compose.ui.input.pointer.PointerEventPass r10 = r9.$pass
                r9.L$0 = r6
                r9.L$1 = r6
                r9.L$2 = r6
                r9.J$0 = r4
                r9.label = r3
                java.lang.Object r9 = com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt.access$consumeUntilUp(r0, r10, r9)
                if (r9 != r1) goto L86
            L85:
                return r1
            L86:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt$detectLongPressGesture$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PointerInputScopeExtKt$detectLongPressGesture$2(PointerInputScope pointerInputScope, PointerEventPass pointerEventPass, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$this_detectLongPressGesture = pointerInputScope;
        this.$pass = pointerEventPass;
        this.$onLongPress = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PointerInputScopeExtKt$detectLongPressGesture$2(this.$this_detectLongPressGesture, this.$pass, this.$onLongPress, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PointerInputScopeExtKt$detectLongPressGesture$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = this.$this_detectLongPressGesture;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$pass, this.$onLongPress, null);
            this.label = 1;
            if (ForEachGestureKt.awaitEachGesture(pointerInputScope, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
