package com.android.systemui.shade;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.util.LatencyTracker;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeDisplayChangePerformanceTracker {
    public static final long TIMEOUT;
    public final CoroutineScope bgScope;
    public final InteractionJankMonitor jankMonitor;
    public final LatencyTracker latencyTracker;
    public StandaloneCoroutine previousJob;
    public final WindowRootView shadeRootView;
    public final ShadeDisplaysWaitInteractor waitInteractor;

    /* JADX INFO: renamed from: com.android.systemui.shade.ShadeDisplayChangePerformanceTracker$onShadeDisplayChanging$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $displayId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation continuation) {
            super(2, continuation);
            this.$displayId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeDisplayChangePerformanceTracker.this.new AnonymousClass1(this.$displayId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ShadeDisplayChangePerformanceTracker shadeDisplayChangePerformanceTracker = ShadeDisplayChangePerformanceTracker.this;
                int i2 = this.$displayId;
                this.label = 1;
                if (ShadeDisplayChangePerformanceTracker.access$onShadeDisplayChangingAsync(shadeDisplayChangePerformanceTracker, i2, this) == coroutineSingletons) {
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

    static {
        int i = Duration.$r8$clinit;
        TIMEOUT = DurationKt.toDuration(3, DurationUnit.SECONDS);
    }

    public ShadeDisplayChangePerformanceTracker(LatencyTracker latencyTracker, WindowRootView windowRootView, CoroutineScope coroutineScope, InteractionJankMonitor interactionJankMonitor, ShadeDisplaysWaitInteractor shadeDisplaysWaitInteractor) {
        this.latencyTracker = latencyTracker;
        this.shadeRootView = windowRootView;
        this.bgScope = coroutineScope;
        this.jankMonitor = interactionJankMonitor;
        this.waitInteractor = shadeDisplaysWaitInteractor;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a0, code lost:
    
        if (r14 != r1) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$onShadeDisplayChangingAsync(com.android.systemui.shade.ShadeDisplayChangePerformanceTracker r12, int r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ShadeDisplayChangePerformanceTracker.access$onShadeDisplayChangingAsync(com.android.systemui.shade.ShadeDisplayChangePerformanceTracker, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final synchronized void onShadeDisplayChanging(int i) {
        try {
            StandaloneCoroutine standaloneCoroutine = this.previousJob;
            if (standaloneCoroutine != null) {
                standaloneCoroutine.cancelInternal(new CancellationException("New shade move in progress to " + i));
            }
            this.previousJob = BuildersKt.launch$default(this.bgScope, null, null, new AnonymousClass1(i, null), 3);
        } catch (Throwable th) {
            throw th;
        }
    }
}
