package com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel;

import android.content.Context;
import android.media.AudioSystem;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.volume.data.repository.AudioRepositoryImpl;
import com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.settingslib.volume.shared.model.AudioStreamModel;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.haptics.slider.SliderHapticFeedbackFilter;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import com.android.systemui.volume.panel.shared.VolumePanelLogger;
import com.android.systemui.volume.panel.shared.VolumePanelLogger$$ExternalSyntheticLambda0;
import com.android.systemui.volume.panel.ui.VolumePanelUiEvent;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatRange;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioStreamSliderViewModel implements SliderViewModel {
    public final int audioStream;
    public final AudioVolumeInteractor audioVolumeInteractor;
    public final Context context;
    public final CoroutineScope coroutineScope;
    public final SliderHapticsViewModel.Factory hapticsViewModelFactory;
    public final Map labelsByStream;
    public final ReadonlyStateFlow slider;
    public final CoroutineContext uiBackgroundContext;
    public final Map uiEventByStream;
    public final UiEventLogger uiEventLogger;
    public final StateFlowImpl volumeChanges;
    public final VolumePanelLogger volumePanelLogger;

    /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ int I$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = AudioStreamSliderViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.I$0 = ((Number) obj).intValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                AudioStreamSliderViewModel audioStreamSliderViewModel = AudioStreamSliderViewModel.this;
                VolumePanelLogger volumePanelLogger = audioStreamSliderViewModel.volumePanelLogger;
                int i3 = audioStreamSliderViewModel.audioStream;
                LogBuffer logBuffer = volumePanelLogger.logBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("SysUI_VolumePanel", LogLevel.DEBUG, new VolumePanelLogger$$ExternalSyntheticLambda0(0), null);
                Set set = AudioStream.supportedStreamTypes;
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = AudioSystem.streamToString(i3);
                logMessageImpl.int1 = i;
                logBuffer.commit(logMessageObtain);
                AudioStreamSliderViewModel audioStreamSliderViewModel2 = AudioStreamSliderViewModel.this;
                AudioVolumeInteractor audioVolumeInteractor = audioStreamSliderViewModel2.audioVolumeInteractor;
                int i4 = audioStreamSliderViewModel2.audioStream;
                this.I$0 = i;
                this.label = 1;
                if (audioVolumeInteractor.m917setVolumeZdW0WiI(i4, i, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FactoryAudioStreamWrapper {
        public int audioStream;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class State implements SliderState {
        public String a11yClickDescription;
        public String a11yContentDescription;
        public String a11yStateDescription;
        public AudioStreamModel audioStreamModel;
        public String disabledMessage;
        public SliderHapticFeedbackFilter hapticFilter;
        public Icon.Loaded icon;
        public boolean isEnabled;
        public boolean isMutable;
        public String label;
        public float step;
        public float value;
        public ClosedFloatRange valueRange;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof State)) {
                return false;
            }
            State state = (State) obj;
            return Float.compare(this.value, state.value) == 0 && this.valueRange.equals(state.valueRange) && Float.compare(this.step, state.step) == 0 && this.hapticFilter.equals(state.hapticFilter) && this.icon.equals(state.icon) && Intrinsics.areEqual(this.label, state.label) && Intrinsics.areEqual(this.disabledMessage, state.disabledMessage) && this.isEnabled == state.isEnabled && Intrinsics.areEqual(this.a11yClickDescription, state.a11yClickDescription) && Intrinsics.areEqual(this.a11yStateDescription, state.a11yStateDescription) && Intrinsics.areEqual(this.a11yContentDescription, state.a11yContentDescription) && this.isMutable == state.isMutable && Intrinsics.areEqual(this.audioStreamModel, state.audioStreamModel);
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public final String getA11yContentDescription() {
            return this.a11yContentDescription;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public final String getA11yStateDescription() {
            return this.a11yStateDescription;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public final String getDisabledMessage() {
            return this.disabledMessage;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public final SliderHapticFeedbackFilter getHapticFilter() {
            return this.hapticFilter;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public final Icon.Loaded getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public final String getLabel() {
            return this.label;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public final float getStep() {
            return this.step;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public final float getValue() {
            return this.value;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public final ClosedFloatingPointRange getValueRange() {
            return this.valueRange;
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.icon.hashCode() + ((this.hapticFilter.hashCode() + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m((this.valueRange.hashCode() + (Float.hashCode(this.value) * 31)) * 31, this.step, 31)) * 31)) * 31, this.label, 31);
            String str = this.disabledMessage;
            int iM2 = TransitionData$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.isEnabled);
            String str2 = this.a11yClickDescription;
            int iHashCode = (iM2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.a11yStateDescription;
            return this.audioStreamModel.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31, this.a11yContentDescription, 31), 31, this.isMutable);
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public final boolean isEnabled() {
            return this.isEnabled;
        }

        public final String toString() {
            float f = this.value;
            ClosedFloatRange closedFloatRange = this.valueRange;
            float f2 = this.step;
            SliderHapticFeedbackFilter sliderHapticFeedbackFilter = this.hapticFilter;
            Icon.Loaded loaded = this.icon;
            String str = this.label;
            String str2 = this.disabledMessage;
            boolean z = this.isEnabled;
            String str3 = this.a11yClickDescription;
            String str4 = this.a11yStateDescription;
            String str5 = this.a11yContentDescription;
            boolean z2 = this.isMutable;
            AudioStreamModel audioStreamModel = this.audioStreamModel;
            StringBuilder sb = new StringBuilder("State(value=");
            sb.append(f);
            sb.append(", valueRange=");
            sb.append(closedFloatRange);
            sb.append(", step=");
            sb.append(f2);
            sb.append(", hapticFilter=");
            sb.append(sliderHapticFeedbackFilter);
            sb.append(", icon=");
            sb.append(loaded);
            sb.append(", label=");
            sb.append(str);
            sb.append(", disabledMessage=");
            sb.append(str2);
            sb.append(", isEnabled=");
            sb.append(z);
            sb.append(", a11yClickDescription=");
            TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sb, str3, ", a11yStateDescription=", str4, ", a11yContentDescription=");
            sb.append(str5);
            sb.append(", isMutable=");
            sb.append(z2);
            sb.append(", audioStreamModel=");
            sb.append(audioStreamModel);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$toggleMuted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08441 extends SuspendLambda implements Function2 {
        final /* synthetic */ State $audioViewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08441(State state, Continuation continuation) {
            super(2, continuation);
            this.$audioViewModel = state;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioStreamSliderViewModel.this.new C08441(this.$audioViewModel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08441) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AudioStreamSliderViewModel audioStreamSliderViewModel = AudioStreamSliderViewModel.this;
                AudioVolumeInteractor audioVolumeInteractor = audioStreamSliderViewModel.audioVolumeInteractor;
                int i2 = audioStreamSliderViewModel.audioStream;
                boolean z = !this.$audioViewModel.audioStreamModel.isMuted;
                this.label = 1;
                if (audioVolumeInteractor.m916setMutedZdW0WiI(i2, this, z) == coroutineSingletons) {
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

    public AudioStreamSliderViewModel(FactoryAudioStreamWrapper factoryAudioStreamWrapper, CoroutineScope coroutineScope, CoroutineContext coroutineContext, Context context, AudioVolumeInteractor audioVolumeInteractor, ZenModeInteractor zenModeInteractor, AudioSharingInteractorImpl audioSharingInteractorImpl, UiEventLogger uiEventLogger, VolumePanelLogger volumePanelLogger, SliderHapticsViewModel.Factory factory) {
        Flow flowFlowOf;
        this.coroutineScope = coroutineScope;
        this.uiBackgroundContext = coroutineContext;
        this.context = context;
        this.audioVolumeInteractor = audioVolumeInteractor;
        this.uiEventLogger = uiEventLogger;
        this.volumePanelLogger = volumePanelLogger;
        this.hapticsViewModelFactory = factory;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.volumeChanges = stateFlowImplMutableStateFlow;
        int i = factoryAudioStreamWrapper.audioStream;
        this.audioStream = i;
        AudioStream.m920constructorimpl(3);
        Pair pair = new Pair(AudioStream.m919boximpl(3), Integer.valueOf(R.string.stream_music));
        int i2 = 0;
        AudioStream.m920constructorimpl(0);
        Pair pair2 = new Pair(AudioStream.m919boximpl(0), Integer.valueOf(R.string.stream_voice_call));
        AudioStream.m920constructorimpl(2);
        Pair pair3 = new Pair(AudioStream.m919boximpl(2), Integer.valueOf(R.string.stream_ring));
        AudioStream.m920constructorimpl(5);
        Pair pair4 = new Pair(AudioStream.m919boximpl(5), Integer.valueOf(R.string.stream_notification));
        AudioStream.m920constructorimpl(4);
        this.labelsByStream = MapsKt.mapOf(pair, pair2, pair3, pair4, new Pair(AudioStream.m919boximpl(4), Integer.valueOf(R.string.stream_alarm)));
        AudioStream.m920constructorimpl(3);
        Pair pair5 = new Pair(AudioStream.m919boximpl(3), VolumePanelUiEvent.VOLUME_PANEL_MUSIC_SLIDER_TOUCHED);
        AudioStream.m920constructorimpl(0);
        Pair pair6 = new Pair(AudioStream.m919boximpl(0), VolumePanelUiEvent.VOLUME_PANEL_VOICE_CALL_SLIDER_TOUCHED);
        AudioStream.m920constructorimpl(2);
        Pair pair7 = new Pair(AudioStream.m919boximpl(2), VolumePanelUiEvent.VOLUME_PANEL_RING_SLIDER_TOUCHED);
        AudioStream.m920constructorimpl(5);
        Pair pair8 = new Pair(AudioStream.m919boximpl(5), VolumePanelUiEvent.VOLUME_PANEL_NOTIFICATION_SLIDER_TOUCHED);
        AudioStream.m920constructorimpl(4);
        this.uiEventByStream = MapsKt.mapOf(pair5, pair6, pair7, pair8, new Pair(AudioStream.m919boximpl(4), VolumePanelUiEvent.VOLUME_PANEL_ALARM_SLIDER_TOUCHED));
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1M915getAudioStreamtLTdkI8 = audioVolumeInteractor.m915getAudioStreamtLTdkI8(i);
        Flow flowM914canChangeVolumetLTdkI8 = audioVolumeInteractor.m914canChangeVolumetLTdkI8(i);
        ReadonlyStateFlow readonlyStateFlow = ((AudioRepositoryImpl) audioVolumeInteractor.audioRepository).ringerMode;
        if (i == 5) {
            flowFlowOf = FlowKt.flowOf(context.getString(R.string.stream_notification_unavailable));
        } else if (zenModeInteractor.zenModeByStreamPredicates.containsKey(Integer.valueOf(i))) {
            Flow flowM2597activeModesBlockingStreamtLTdkI8 = zenModeInteractor.m2597activeModesBlockingStreamtLTdkI8(i);
            AudioStreamSliderViewModel$special$$inlined$combine$1 audioStreamSliderViewModel$special$$inlined$combine$1 = new AudioStreamSliderViewModel$special$$inlined$combine$1(1);
            audioStreamSliderViewModel$special$$inlined$combine$1.$flows$inlined = flowM2597activeModesBlockingStreamtLTdkI8;
            audioStreamSliderViewModel$special$$inlined$combine$1.this$0 = this;
            VarHandle.storeStoreFence();
            flowFlowOf = FlowKt.distinctUntilChanged(audioStreamSliderViewModel$special$$inlined$combine$1);
        } else {
            flowFlowOf = FlowKt.flowOf(context.getString(R.string.stream_unavailable_by_unknown));
        }
        Flow[] flowArr = {flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1M915getAudioStreamtLTdkI8, flowM914canChangeVolumetLTdkI8, readonlyStateFlow, flowFlowOf, audioSharingInteractorImpl.isInAudioSharing, audioSharingInteractorImpl.audioSharingRepository.getPrimaryDevice()};
        AudioStreamSliderViewModel$special$$inlined$combine$1 audioStreamSliderViewModel$special$$inlined$combine$12 = new AudioStreamSliderViewModel$special$$inlined$combine$1(i2);
        audioStreamSliderViewModel$special$$inlined$combine$12.$flows$inlined = flowArr;
        audioStreamSliderViewModel$special$$inlined$combine$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.slider = FlowKt.stateIn(audioStreamSliderViewModel$special$$inlined$combine$12, coroutineScope, SharingStarted.Companion.Eagerly, SliderState.Empty.INSTANCE);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.filterNotNull(stateFlowImplMutableStateFlow), new AnonymousClass1(null)), coroutineScope);
    }

    @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel
    public final ReadonlyStateFlow getSlider() {
        return this.slider;
    }

    @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel
    public final SliderHapticsViewModel.Factory getSliderHapticsViewModelFactory() {
        return this.hapticsViewModelFactory;
    }

    @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel
    public final void onValueChangeFinished() {
        VolumePanelUiEvent volumePanelUiEvent = (VolumePanelUiEvent) this.uiEventByStream.get(AudioStream.m919boximpl(this.audioStream));
        if (volumePanelUiEvent != null) {
            this.uiEventLogger.log(volumePanelUiEvent);
        }
    }

    @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel
    public final void onValueChanged(SliderState sliderState, float f) {
        if ((sliderState instanceof State ? (State) sliderState : null) == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(MathKt.roundToInt(f));
        StateFlowImpl stateFlowImpl = this.volumeChanges;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, numValueOf);
    }

    @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel
    public final void toggleMuted(SliderState sliderState) {
        State state = sliderState instanceof State ? (State) sliderState : null;
        if (state == null) {
            return;
        }
        CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new C08441(state, null), 7);
    }
}
