package com.android.systemui.haptics.slider;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.viewcapture.data.ViewNode;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.InteractionProperties;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliderStateTracker extends SliderTracker {
    public final SeekableSliderTrackerConfig config;
    public float latestProgress;
    public Job timerJob;

    /* JADX INFO: renamed from: com.android.systemui.haptics.slider.SliderStateTracker$launchTimer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = SliderStateTracker.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = SliderStateTracker.this.config.waitTimeMillis;
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                SliderStateTracker sliderStateTracker = SliderStateTracker.this;
                if (sliderStateTracker.currentState == SliderState.WAIT) {
                    sliderStateTracker.setState(SliderState.DRAG_HANDLE_ACQUIRED_BY_TOUCH);
                    SliderStateTracker sliderStateTracker2 = SliderStateTracker.this;
                    sliderStateTracker2.executeOnState(sliderStateTracker2.currentState);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public SliderStateTracker(SliderHapticFeedbackProvider sliderHapticFeedbackProvider, SliderStateProducer sliderStateProducer, CoroutineScope coroutineScope, SeekableSliderTrackerConfig seekableSliderTrackerConfig) {
        this.scope = coroutineScope;
        this.sliderListener = sliderHapticFeedbackProvider;
        this.eventProducer = sliderStateProducer;
        this.currentState = SliderState.IDLE;
        this.config = seekableSliderTrackerConfig;
    }

    public final boolean bookendReached(float f) {
        SeekableSliderTrackerConfig seekableSliderTrackerConfig = this.config;
        return f >= seekableSliderTrackerConfig.upperBookendThreshold || f <= seekableSliderTrackerConfig.lowerBookendThreshold;
    }

    public final void executeOnBookend() {
        SliderHapticFeedbackProvider sliderHapticFeedbackProvider = this.sliderListener;
        if (this.latestProgress >= this.config.upperBookendThreshold) {
            if (sliderHapticFeedbackProvider.hasVibratedAtUpperBookend || !sliderHapticFeedbackProvider.config.filter.vibrateOnUpperBookend) {
                return;
            }
            sliderHapticFeedbackProvider.msdlPlayer.playToken(MSDLToken.DRAG_THRESHOLD_INDICATOR_LIMIT, new InteractionProperties.DynamicVibrationScale(sliderHapticFeedbackProvider.scaleOnEdgeCollision(Math.abs(sliderHapticFeedbackProvider.velocityProvider.getTrackedVelocity())), SliderHapticFeedbackProvider.VIBRATION_ATTRIBUTES_PIPELINING));
            sliderHapticFeedbackProvider.hasVibratedAtUpperBookend = true;
            return;
        }
        if (sliderHapticFeedbackProvider.hasVibratedAtLowerBookend || !sliderHapticFeedbackProvider.config.filter.vibrateOnLowerBookend) {
            return;
        }
        sliderHapticFeedbackProvider.msdlPlayer.playToken(MSDLToken.DRAG_THRESHOLD_INDICATOR_LIMIT, new InteractionProperties.DynamicVibrationScale(sliderHapticFeedbackProvider.scaleOnEdgeCollision(Math.abs(sliderHapticFeedbackProvider.velocityProvider.getTrackedVelocity())), SliderHapticFeedbackProvider.VIBRATION_ATTRIBUTES_PIPELINING));
        sliderHapticFeedbackProvider.hasVibratedAtLowerBookend = true;
    }

    @Override // com.android.systemui.haptics.slider.SliderTracker
    public final void executeOnState(SliderState sliderState) {
        SliderHapticFeedbackProvider sliderHapticFeedbackProvider = this.sliderListener;
        switch (sliderState.ordinal()) {
            case 2:
                sliderHapticFeedbackProvider.getClass();
                break;
            case 3:
                sliderHapticFeedbackProvider.dragTextureLastProgress = -1.0f;
                Job job = this.timerJob;
                if (job != null) {
                    job.cancel(null);
                }
                this.timerJob = null;
                this.currentState = SliderState.IDLE;
                break;
            case 4:
                sliderHapticFeedbackProvider.onProgress(this.latestProgress);
                break;
            case 5:
                executeOnBookend();
                break;
            case 6:
                sliderHapticFeedbackProvider.getClass();
                break;
            case 8:
                sliderHapticFeedbackProvider.getClass();
                break;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                sliderHapticFeedbackProvider.onProgress(this.latestProgress);
                break;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                executeOnBookend();
                Job job2 = this.timerJob;
                if (job2 != null) {
                    job2.cancel(null);
                }
                this.timerJob = null;
                this.currentState = SliderState.IDLE;
                break;
        }
    }

    public final Job launchTimer() {
        return CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }

    public final void setState(SliderState sliderState) {
        this.currentState = sliderState;
    }
}
