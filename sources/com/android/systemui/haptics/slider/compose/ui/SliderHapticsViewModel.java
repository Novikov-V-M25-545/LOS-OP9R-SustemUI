package com.android.systemui.haptics.slider.compose.ui;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.DragInteraction$Start;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.haptics.slider.SeekableSliderTrackerConfig;
import com.android.systemui.haptics.slider.SliderEvent;
import com.android.systemui.haptics.slider.SliderEventType;
import com.android.systemui.haptics.slider.SliderHapticFeedbackConfig;
import com.android.systemui.haptics.slider.SliderHapticFeedbackProvider;
import com.android.systemui.haptics.slider.SliderState;
import com.android.systemui.haptics.slider.SliderStateProducer;
import com.android.systemui.haptics.slider.SliderStateTracker;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.ClosedFloatRange;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliderHapticsViewModel extends ExclusiveActivatable {
    public SliderEventType currentSliderEventType;
    public SliderHapticsViewModel$dragVelocityProvider$1 dragVelocityProvider;
    public InteractionSource interactionSource;
    public long maxVelocity;
    public Orientation orientation;
    public SliderHapticFeedbackProvider sliderHapticFeedbackProvider;
    public ClosedFloatingPointRange sliderRange;
    public SliderStateProducer sliderStateProducer;
    public SliderStateTracker sliderTracker;
    public SeekableSliderTrackerConfig sliderTrackerConfig;
    public float startingProgress;
    public VelocityTracker velocityTracker;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        SliderHapticsViewModel create(InteractionSource interactionSource, ClosedFloatingPointRange closedFloatingPointRange, Orientation orientation, SliderHapticFeedbackConfig sliderHapticFeedbackConfig, SeekableSliderTrackerConfig seekableSliderTrackerConfig);
    }

    /* JADX INFO: renamed from: com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            SliderHapticsViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SliderHapticsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SliderHapticsViewModel sliderHapticsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = sliderHapticsViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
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
                    SliderHapticsViewModel sliderHapticsViewModel = this.this$0;
                    sliderHapticsViewModel.sliderTracker = new SliderStateTracker(sliderHapticsViewModel.sliderHapticFeedbackProvider, sliderHapticsViewModel.sliderStateProducer, coroutineScope, sliderHapticsViewModel.sliderTrackerConfig);
                    SliderStateTracker sliderStateTracker = this.this$0.sliderTracker;
                    if (sliderStateTracker != null) {
                        sliderStateTracker.startTracking();
                    }
                    this.L$0 = null;
                    this.label = 1;
                    DelayKt.awaitCancellation(this);
                    return coroutineSingletons;
                } catch (Throwable th) {
                    SliderStateTracker sliderStateTracker2 = this.this$0.sliderTracker;
                    if (sliderStateTracker2 != null) {
                        Job job = sliderStateTracker2.job;
                        if (job != null) {
                            job.cancel(ExceptionsKt.CancellationException("Stopped tracking slider state", null));
                        }
                        sliderStateTracker2.job = null;
                        Job job2 = sliderStateTracker2.timerJob;
                        if (job2 != null) {
                            job2.cancel(null);
                        }
                        sliderStateTracker2.timerJob = null;
                        sliderStateTracker2.currentState = SliderState.IDLE;
                    }
                    SliderHapticsViewModel sliderHapticsViewModel2 = this.this$0;
                    sliderHapticsViewModel2.sliderTracker = null;
                    sliderHapticsViewModel2.velocityTracker.resetTracking();
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01332 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SliderHapticsViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$onActivated$2$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ SliderHapticsViewModel this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    if (((Interaction) obj) instanceof DragInteraction$Start) {
                        SliderHapticsViewModel sliderHapticsViewModel = this.this$0;
                        sliderHapticsViewModel.currentSliderEventType = SliderEventType.STARTED_TRACKING_TOUCH;
                        sliderHapticsViewModel.sliderStateProducer.onStartTracking(true);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01332(SliderHapticsViewModel sliderHapticsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = sliderHapticsViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01332(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01332) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                SliderHapticsViewModel sliderHapticsViewModel = this.this$0;
                SharedFlowImpl sharedFlowImpl = ((MutableInteractionSourceImpl) sliderHapticsViewModel.interactionSource).interactions;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = sliderHapticsViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                sharedFlowImpl.collect(anonymousClass1, this);
                return coroutineSingletons;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = SliderHapticsViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            SliderHapticsViewModel sliderHapticsViewModel = SliderHapticsViewModel.this;
            CoroutineTracingKt.launchTraced$default(coroutineScope, "SliderHapticsViewModel#SliderStateTracker", null, null, new AnonymousClass1(sliderHapticsViewModel, null), 6);
            sliderHapticsViewModel.getClass();
            CoroutineTracingKt.launchTraced$default(coroutineScope, "SliderHapticsViewModel#InteractionSource", null, null, new C01332(SliderHapticsViewModel.this, null), 6);
            this.L$0 = null;
            this.label = 1;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
    }

    public final void addVelocityDataPoint(float f) {
        long jFloatToRawIntBits;
        float fNormalize = normalize(f);
        VelocityTracker velocityTracker = this.velocityTracker;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iOrdinal = this.orientation.ordinal();
        if (iOrdinal == 0) {
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fNormalize - this.startingProgress)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fNormalize - this.startingProgress)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        }
        velocityTracker.m540addPositionUv8p0NA(jCurrentTimeMillis, jFloatToRawIntBits);
    }

    public final float normalize(float f) {
        ClosedFloatingPointRange closedFloatingPointRange = this.sliderRange;
        float fFloatValue = f - Float.valueOf(((ClosedFloatRange) closedFloatingPointRange)._start).floatValue();
        ClosedFloatRange closedFloatRange = (ClosedFloatRange) closedFloatingPointRange;
        return RangesKt.coerceIn(fFloatValue / (closedFloatRange._endInclusive - closedFloatRange._start), 0.0f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$onActivated$1 r0 = (com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$onActivated$1 r0 = new com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L43
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$onActivated$2 r5 = new com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$onActivated$2
            r2 = 0
            r5.<init>(r2)
            r0.label = r3
            java.lang.Object r4 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onValueChange(float f) {
        SliderStateProducer sliderStateProducer = this.sliderStateProducer;
        float fNormalize = normalize(f);
        int iOrdinal = this.currentSliderEventType.ordinal();
        if (iOrdinal == 0) {
            this.currentSliderEventType = SliderEventType.STARTED_TRACKING_PROGRAM;
            this.startingProgress = fNormalize;
            StateFlowImpl stateFlowImpl = sliderStateProducer._currentEvent;
            SliderEvent sliderEvent = new SliderEvent(SliderEventType.NOTHING, fNormalize);
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, sliderEvent);
            sliderStateProducer.onStartTracking(false);
            return;
        }
        if (iOrdinal == 1) {
            this.startingProgress = fNormalize;
            this.currentSliderEventType = SliderEventType.PROGRESS_CHANGE_BY_USER;
            sliderStateProducer.onProgressChanged(fNormalize, true);
            return;
        }
        if (iOrdinal == 2) {
            this.startingProgress = fNormalize;
            this.currentSliderEventType = SliderEventType.PROGRESS_CHANGE_BY_PROGRAM;
            sliderStateProducer.onProgressChanged(fNormalize, false);
        } else if (iOrdinal == 3) {
            addVelocityDataPoint(f);
            this.currentSliderEventType = SliderEventType.PROGRESS_CHANGE_BY_USER;
            sliderStateProducer.onProgressChanged(fNormalize, true);
        } else {
            if (iOrdinal != 4) {
                return;
            }
            addVelocityDataPoint(f);
            this.currentSliderEventType = SliderEventType.PROGRESS_CHANGE_BY_PROGRAM;
            sliderStateProducer.onProgressChanged(fNormalize, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onValueChangeEnded() {
        /*
            r4 = this;
            com.android.systemui.haptics.slider.SliderStateProducer r0 = r4.sliderStateProducer
            com.android.systemui.haptics.slider.SliderEventType r1 = r4.currentSliderEventType
            int r1 = r1.ordinal()
            r2 = 1
            if (r1 == r2) goto L1a
            r3 = 2
            if (r1 == r3) goto L15
            r3 = 3
            if (r1 == r3) goto L1a
            r2 = 4
            if (r1 == r2) goto L15
            goto L1d
        L15:
            r1 = 0
            r0.onStopTracking(r1)
            goto L1d
        L1a:
            r0.onStopTracking(r2)
        L1d:
            com.android.systemui.haptics.slider.SliderEventType r0 = com.android.systemui.haptics.slider.SliderEventType.NOTHING
            r4.currentSliderEventType = r0
            androidx.compose.ui.input.pointer.util.VelocityTracker r4 = r4.velocityTracker
            r4.resetTracking()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel.onValueChangeEnded():void");
    }
}
