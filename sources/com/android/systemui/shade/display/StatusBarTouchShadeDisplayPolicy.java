package com.android.systemui.shade.display;

import android.os.Build;
import android.util.Log;
import android.view.MotionEvent;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.display.data.repository.FocusedDisplayRepository;
import com.android.systemui.display.data.repository.FocusedDisplayRepositoryImpl;
import com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor$ShadeElement;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import dagger.Lazy;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarTouchShadeDisplayPolicy {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long EXPANSION_INTENT_EXPIRY;
    public final StateFlow availableDisplayIds;
    public final CoroutineScope backgroundScope;
    public final StateFlowImpl currentDisplayId;
    public final StateFlowImpl displayId;
    public final FocusedDisplayRepository focusedDisplayRepository;
    public final AtomicReference latestIntent;
    public final Lazy notificationElement;
    public final Lazy qsShadeElement;
    public Job removalListener;
    public Job timeoutJob;

    /* JADX INFO: renamed from: com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy$updateExpansionIntent$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StatusBarTouchShadeDisplayPolicy.this.new AnonymousClass1(continuation);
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
                int i2 = StatusBarTouchShadeDisplayPolicy.$r8$clinit;
                long j = StatusBarTouchShadeDisplayPolicy.EXPANSION_INTENT_EXPIRY;
                this.label = 1;
                if (DelayKt.m2668delayVtjQ1oo(j, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            StatusBarTouchShadeDisplayPolicy.this.latestIntent.set(null);
            return Unit.INSTANCE;
        }
    }

    static {
        int i = Duration.$r8$clinit;
        EXPANSION_INTENT_EXPIRY = DurationKt.toDuration(2, DurationUnit.SECONDS);
    }

    public StatusBarTouchShadeDisplayPolicy(DisplayRepositoryImpl displayRepositoryImpl, FocusedDisplayRepository focusedDisplayRepository, CoroutineScope coroutineScope, Lazy lazy, Lazy lazy2) {
        this.focusedDisplayRepository = focusedDisplayRepository;
        this.backgroundScope = coroutineScope;
        this.qsShadeElement = lazy;
        this.notificationElement = lazy2;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this.currentDisplayId = stateFlowImplMutableStateFlow;
        this.availableDisplayIds = displayRepositoryImpl.displayRepositoryFromLib.getDisplayIds();
        this.latestIntent = new AtomicReference();
        this.displayId = stateFlowImplMutableStateFlow;
    }

    public final void onKeyboardShortcut(ShadeExpandedStateInteractor$ShadeElement shadeExpandedStateInteractor$ShadeElement) {
        if (!ShadeWindowGoesAround.FLAG.isTrue()) {
            if (Log.isLoggable("RefactorFlagAssert", 7)) {
                Log.wtf("RefactorFlagAssert", "New code path expects com.android.systemui.shade_window_goes_around to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects com.android.systemui.shade_window_goes_around to be enabled.") : null);
            } else if (Log.isLoggable("RefactorFlag", 5)) {
                Log.w("RefactorFlag", "New code path expects com.android.systemui.shade_window_goes_around to be enabled.");
            }
        }
        updateShadeDisplayIfNeeded(((Number) ((FocusedDisplayRepositoryImpl) this.focusedDisplayRepository).focusedDisplayId.$$delegate_0.getValue()).intValue());
        updateExpansionIntent(shadeExpandedStateInteractor$ShadeElement);
    }

    public final void onStatusBarOrLauncherTouched(MotionEvent motionEvent, int i) {
        if (!ShadeWindowGoesAround.FLAG.isTrue()) {
            if (Log.isLoggable("RefactorFlagAssert", 7)) {
                Log.wtf("RefactorFlagAssert", "New code path expects com.android.systemui.shade_window_goes_around to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects com.android.systemui.shade_window_goes_around to be enabled.") : null);
            } else if (Log.isLoggable("RefactorFlag", 5)) {
                Log.w("RefactorFlag", "New code path expects com.android.systemui.shade_window_goes_around to be enabled.");
            }
        }
        updateShadeDisplayIfNeeded(motionEvent.getDisplayId());
        updateExpansionIntent((ShadeExpandedStateInteractor$ShadeElement) (motionEvent.getX() / ((float) i) < 0.5f ? this.notificationElement : this.qsShadeElement).get());
    }

    public final void updateExpansionIntent(ShadeExpandedStateInteractor$ShadeElement shadeExpandedStateInteractor$ShadeElement) {
        this.latestIntent.set(shadeExpandedStateInteractor$ShadeElement);
        Job job = this.timeoutJob;
        if (job != null) {
            job.cancel(null);
        }
        this.timeoutJob = CoroutineTracingKt.launchTraced$default(this.backgroundScope, "StatusBarTouchDisplayPolicy#intentTimeout", null, null, new AnonymousClass1(null), 6);
    }

    public final void updateShadeDisplayIfNeeded(int i) {
        if (!((Set) this.availableDisplayIds.getValue()).contains(Integer.valueOf(i))) {
            InvocationLightsView$$ExternalSyntheticOutline0.m(i, "Cannot update display id to unknown display ", "StatusBarTouchDisplayPolicy");
            return;
        }
        Integer numValueOf = Integer.valueOf(i);
        StateFlowImpl stateFlowImpl = this.currentDisplayId;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, numValueOf);
        if (this.removalListener == null) {
            this.removalListener = CoroutineTracingKt.launchTraced$default(this.backgroundScope, "StatusBarTouchDisplayPolicy#monitorDisplayRemovals", null, null, new StatusBarTouchShadeDisplayPolicy$monitorDisplayRemovals$1(this, null), 6);
        }
    }
}
