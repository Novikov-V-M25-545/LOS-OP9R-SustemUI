package com.android.systemui.haptics.slider;

import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class HapticSliderViewBinder {

    /* JADX INFO: renamed from: com.android.systemui.haptics.slider.HapticSliderViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ HapticSliderPlugin $plugin;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HapticSliderPlugin hapticSliderPlugin, Continuation continuation) {
            super(3, continuation);
            this.$plugin = hapticSliderPlugin;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$plugin, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            anonymousClass1.invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    throw new KotlinNothingValueException();
                }
                ResultKt.throwOnFailure(obj);
                HapticSliderPlugin hapticSliderPlugin = this.$plugin;
                LifecycleCoroutineScopeImpl lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner);
                SliderStateTracker sliderStateTracker = hapticSliderPlugin.sliderTracker;
                if (sliderStateTracker != null && sliderStateTracker != null) {
                    Job job = sliderStateTracker.job;
                    if (job != null) {
                        job.cancel(ExceptionsKt.CancellationException("Stopped tracking slider state", null));
                    }
                    sliderStateTracker.job = null;
                    Job job2 = sliderStateTracker.timerJob;
                    if (job2 != null) {
                        job2.cancel(null);
                    }
                    sliderStateTracker.timerJob = null;
                    sliderStateTracker.currentState = SliderState.IDLE;
                }
                SliderStateTracker sliderStateTracker2 = new SliderStateTracker(hapticSliderPlugin.sliderHapticFeedbackProvider, hapticSliderPlugin.sliderEventProducer, lifecycleScope, hapticSliderPlugin.sliderTrackerConfig);
                hapticSliderPlugin.sliderTracker = sliderStateTracker2;
                hapticSliderPlugin.pluginScope = lifecycleScope;
                sliderStateTracker2.startTracking();
                this.L$0 = null;
                this.label = 1;
                DelayKt.awaitCancellation(this);
                return coroutineSingletons;
            } catch (Throwable th) {
                SliderStateTracker sliderStateTracker3 = this.$plugin.sliderTracker;
                if (sliderStateTracker3 != null) {
                    Job job3 = sliderStateTracker3.job;
                    if (job3 != null) {
                        job3.cancel(ExceptionsKt.CancellationException("Stopped tracking slider state", null));
                    }
                    sliderStateTracker3.job = null;
                    Job job4 = sliderStateTracker3.timerJob;
                    if (job4 != null) {
                        job4.cancel(null);
                    }
                    sliderStateTracker3.timerJob = null;
                    sliderStateTracker3.currentState = SliderState.IDLE;
                }
                throw th;
            }
        }
    }

    public static final void bind(View view, HapticSliderPlugin hapticSliderPlugin) {
        if (view != null) {
            RepeatWhenAttachedKt.repeatWhenAttached$default(view, null, new AnonymousClass1(hapticSliderPlugin, null), 3);
        }
    }
}
