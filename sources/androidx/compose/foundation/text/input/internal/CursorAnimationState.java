package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CursorAnimationState {
    public final boolean animate;
    public final AtomicReference animationJob = new AtomicReference(null);
    public final ParcelableSnapshotMutableFloatState cursorAlpha$delegate = new ParcelableSnapshotMutableFloatState(0.0f);

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Job $oldJob;
            int label;
            final /* synthetic */ CursorAnimationState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Job job, CursorAnimationState cursorAnimationState, Continuation continuation) {
                super(2, continuation);
                this.$oldJob = job;
                this.this$0 = cursorAnimationState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$oldJob, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
            
                if (kotlinx.coroutines.JobKt.cancelAndJoin(r11, r10) == r0) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x006f, code lost:
            
                if (kotlinx.coroutines.DelayKt.delay(500, r10) != r0) goto L33;
             */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0062 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:8:0x0017, B:33:0x0072, B:27:0x0059, B:30:0x0062, B:14:0x0025, B:15:0x0029, B:16:0x0031, B:23:0x0046, B:25:0x0053), top: B:37:0x000d }] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x006f -> B:33:0x0072). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r10.label
                    r2 = 0
                    r3 = 500(0x1f4, double:2.47E-321)
                    r5 = 1065353216(0x3f800000, float:1.0)
                    r6 = 4
                    r7 = 3
                    r8 = 2
                    r9 = 1
                    if (r1 == 0) goto L36
                    if (r1 == r9) goto L32
                    if (r1 == r8) goto L29
                    if (r1 == r7) goto L25
                    if (r1 != r6) goto L1d
                    kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L1b
                    goto L72
                L1b:
                    r11 = move-exception
                    goto L7a
                L1d:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L25:
                    kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L1b
                    goto L62
                L29:
                    kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L1b
                    kotlin.KotlinNothingValueException r11 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L1b
                    r11.<init>()     // Catch: java.lang.Throwable -> L1b
                    throw r11     // Catch: java.lang.Throwable -> L1b
                L32:
                    kotlin.ResultKt.throwOnFailure(r11)
                    goto L46
                L36:
                    kotlin.ResultKt.throwOnFailure(r11)
                    kotlinx.coroutines.Job r11 = r10.$oldJob
                    if (r11 == 0) goto L46
                    r10.label = r9
                    java.lang.Object r11 = kotlinx.coroutines.JobKt.cancelAndJoin(r11, r10)
                    if (r11 != r0) goto L46
                    goto L71
                L46:
                    androidx.compose.foundation.text.input.internal.CursorAnimationState r11 = r10.this$0     // Catch: java.lang.Throwable -> L1b
                    androidx.compose.runtime.ParcelableSnapshotMutableFloatState r11 = r11.cursorAlpha$delegate     // Catch: java.lang.Throwable -> L1b
                    r11.setFloatValue(r5)     // Catch: java.lang.Throwable -> L1b
                    androidx.compose.foundation.text.input.internal.CursorAnimationState r11 = r10.this$0     // Catch: java.lang.Throwable -> L1b
                    boolean r11 = r11.animate     // Catch: java.lang.Throwable -> L1b
                    if (r11 != 0) goto L59
                    r10.label = r8     // Catch: java.lang.Throwable -> L1b
                    kotlinx.coroutines.DelayKt.awaitCancellation(r10)     // Catch: java.lang.Throwable -> L1b
                    return r0
                L59:
                    r10.label = r7     // Catch: java.lang.Throwable -> L1b
                    java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r3, r10)     // Catch: java.lang.Throwable -> L1b
                    if (r11 != r0) goto L62
                    goto L71
                L62:
                    androidx.compose.foundation.text.input.internal.CursorAnimationState r11 = r10.this$0     // Catch: java.lang.Throwable -> L1b
                    androidx.compose.runtime.ParcelableSnapshotMutableFloatState r11 = r11.cursorAlpha$delegate     // Catch: java.lang.Throwable -> L1b
                    r11.setFloatValue(r2)     // Catch: java.lang.Throwable -> L1b
                    r10.label = r6     // Catch: java.lang.Throwable -> L1b
                    java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r3, r10)     // Catch: java.lang.Throwable -> L1b
                    if (r11 != r0) goto L72
                L71:
                    return r0
                L72:
                    androidx.compose.foundation.text.input.internal.CursorAnimationState r11 = r10.this$0     // Catch: java.lang.Throwable -> L1b
                    androidx.compose.runtime.ParcelableSnapshotMutableFloatState r11 = r11.cursorAlpha$delegate     // Catch: java.lang.Throwable -> L1b
                    r11.setFloatValue(r5)     // Catch: java.lang.Throwable -> L1b
                    goto L59
                L7a:
                    androidx.compose.foundation.text.input.internal.CursorAnimationState r10 = r10.this$0
                    androidx.compose.runtime.ParcelableSnapshotMutableFloatState r10 = r10.cursorAlpha$delegate
                    r10.setFloatValue(r2)
                    throw r11
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.CursorAnimationState.AnonymousClass2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = CursorAnimationState.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Job job = (Job) CursorAnimationState.this.animationJob.getAndSet(null);
            CursorAnimationState cursorAnimationState = CursorAnimationState.this;
            return Boolean.valueOf(cursorAnimationState.animationJob.compareAndSet(null, BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(job, cursorAnimationState, null), 3)));
        }
    }

    public CursorAnimationState(boolean z) {
        this.animate = z;
    }

    public final Object snapToVisibleAndAnimate(SuspendLambda suspendLambda) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(suspendLambda, new AnonymousClass2(null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }
}
