package com.android.systemui.volume.dialog.ringer.ui.viewmodel;

import android.content.Context;
import android.media.AudioAttributes;
import android.os.VibrationEffect;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.notification.domain.interactor.NotificationsSoundPolicyInteractor;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.settingslib.volume.shared.model.RingerMode;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.systemui.volume.Events;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor;
import com.android.systemui.volume.dialog.ringer.domain.VolumeDialogRingerInteractor;
import com.android.systemui.volume.dialog.ringer.shared.model.VolumeDialogRingerModel;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerDrawerState;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerViewModelState;
import com.android.systemui.volume.dialog.shared.VolumeDialogLogger;
import com.android.systemui.volume.dialog.shared.VolumeDialogLogger$$ExternalSyntheticLambda0;
import com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogRingerDrawerViewModel {
    public final Context applicationContext;
    public final CoroutineScope coroutineScope;
    public final StateFlowImpl drawerState;
    public long lastClickTime;
    public int level;
    public int levelMax;
    public final ReadonlyStateFlow orientation;
    public final VolumeDialogRingerInteractor ringerInteractor;
    public final ReadonlyStateFlow ringerViewModel;
    public final AudioAttributes sonificiationVibrationAttributes;
    public final SystemClock systemClock;
    public final UiEventLogger uiEventLogger;
    public final VibratorHelper vibrator;
    public final VolumeDialogVisibilityInteractor visibilityInteractor;
    public final VolumeDialogLogger volumeDialogLogger;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = VolumeDialogRingerDrawerViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((RingerViewModelState) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            RingerViewModelState ringerViewModelState = (RingerViewModelState) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (ringerViewModelState instanceof RingerViewModelState.Available) {
                VolumeDialogLogger volumeDialogLogger = VolumeDialogRingerDrawerViewModel.this.volumeDialogLogger;
                List list = ((RingerViewModelState.Available) ringerViewModelState).uiModel.availableButtons;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(RingerMode.m921boximpl(((RingerButtonViewModel) it.next()).ringerMode));
                }
                LogBuffer logBuffer = volumeDialogLogger.logBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("SysUI_VolumeDialog", LogLevel.DEBUG, new VolumeDialogLogger$$ExternalSyntheticLambda0(2), null);
                ((LogMessageImpl) logMessageObtain).str1 = CollectionsKt.joinToString$default(arrayList, ",", null, null, new VolumeDialogLogger$$ExternalSyntheticLambda0(3), 30);
                logBuffer.commit(logMessageObtain);
            } else {
                if (!(ringerViewModelState instanceof RingerViewModelState.Unavailable)) {
                    throw new NoWhenBranchMatchedException();
                }
                LogBuffer logBuffer2 = VolumeDialogRingerDrawerViewModel.this.volumeDialogLogger.logBuffer;
                logBuffer2.commit(logBuffer2.obtain("SysUI_VolumeDialog", LogLevel.DEBUG, new VolumeDialogLogger$$ExternalSyntheticLambda0(6), null));
            }
            return Unit.INSTANCE;
        }
    }

    public VolumeDialogRingerDrawerViewModel(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, NotificationsSoundPolicyInteractor notificationsSoundPolicyInteractor, VolumeDialogRingerInteractor volumeDialogRingerInteractor, VibratorHelper vibratorHelper, VolumeDialogLogger volumeDialogLogger, VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor, ConfigurationController configurationController, UiEventLogger uiEventLogger, SystemClock systemClock) {
        this.applicationContext = context;
        this.coroutineScope = coroutineScope;
        this.ringerInteractor = volumeDialogRingerInteractor;
        this.vibrator = vibratorHelper;
        this.volumeDialogLogger = volumeDialogLogger;
        this.visibilityInteractor = volumeDialogVisibilityInteractor;
        this.uiEventLogger = uiEventLogger;
        this.systemClock = systemClock;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(RingerDrawerState$Initial$Companion.$$INSTANCE);
        this.drawerState = stateFlowImplMutableStateFlow;
        Flow onConfigChanged = ConfigurationControllerExtKt.getOnConfigChanged(configurationController);
        VolumeDialogRingerDrawerViewModel$special$$inlined$map$1 volumeDialogRingerDrawerViewModel$special$$inlined$map$1 = new VolumeDialogRingerDrawerViewModel$special$$inlined$map$1();
        volumeDialogRingerDrawerViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = onConfigChanged;
        VarHandle.storeStoreFence();
        Integer numValueOf = Integer.valueOf(context.getResources().getConfiguration().orientation);
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(volumeDialogRingerDrawerViewModel$special$$inlined$map$1, coroutineScope, startedEagerly, numValueOf);
        this.orientation = readonlyStateFlowStateIn;
        AudioStream.m920constructorimpl(2);
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowKt.flowOn(FlowKt.combine(notificationsSoundPolicyInteractor.m905isZenMutedtLTdkI8(2), volumeDialogRingerInteractor.ringerModel, stateFlowImplMutableStateFlow, readonlyStateFlowStateIn, new VolumeDialogRingerDrawerViewModel$ringerViewModel$1(this, null)), coroutineDispatcher), coroutineScope, startedEagerly, RingerViewModelState.Unavailable.INSTANCE);
        this.ringerViewModel = readonlyStateFlowStateIn2;
        this.level = -1;
        this.levelMax = -1;
        this.sonificiationVibrationAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(13).build();
        FlowKt.launchIn(FlowKt.onEach(readonlyStateFlowStateIn2, new AnonymousClass1(null)), coroutineScope);
    }

    /* JADX INFO: renamed from: toButtonViewModel-L0tBgz0, reason: not valid java name */
    public static RingerButtonViewModel m2602toButtonViewModelL0tBgz0(VolumeDialogRingerModel volumeDialogRingerModel, int i, boolean z, boolean z2) {
        int i2 = R.string.volume_ringer_hint_mute;
        int i3 = R.drawable.ic_speaker_mute;
        int i4 = R.string.volume_ringer_hint_unmute;
        if (i == 0) {
            if (z2) {
                i2 = R.string.volume_ringer_status_silent;
            }
            return new RingerButtonViewModel(R.drawable.ic_speaker_mute, i2, R.string.volume_ringer_hint_unmute, i);
        }
        if (i == 1) {
            return new RingerButtonViewModel(R.drawable.ic_volume_ringer_vibrate, z2 ? R.string.volume_ringer_status_vibrate : R.string.volume_ringer_hint_vibrate, R.string.volume_ringer_hint_vibrate, i);
        }
        if (i != 2) {
            return null;
        }
        boolean z3 = volumeDialogRingerModel.isMuted;
        int i5 = R.string.volume_ringer_status_normal;
        if (z3 && !z) {
            if (!z2) {
                i3 = R.drawable.ic_speaker_on;
            }
            if (!z2) {
                i5 = R.string.volume_ringer_hint_unmute;
            }
            return new RingerButtonViewModel(i3, i5, R.string.volume_ringer_hint_unmute, i);
        }
        List list = volumeDialogRingerModel.availableModes;
        RingerMode.m922constructorimpl(1);
        if (list.contains(RingerMode.m921boximpl(1))) {
            if (z2) {
                i4 = R.string.volume_ringer_status_normal;
            }
            return new RingerButtonViewModel(R.drawable.ic_speaker_on, i4, R.string.volume_ringer_hint_vibrate, i);
        }
        if (z2) {
            i4 = R.string.volume_ringer_status_normal;
        }
        return new RingerButtonViewModel(R.drawable.ic_speaker_on, i4, R.string.volume_ringer_hint_mute, i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: onRingerButtonClicked-28s9KyU, reason: not valid java name */
    public final void m2603onRingerButtonClicked28s9KyU(int i, boolean z) {
        Object open;
        VibrationEffect vibrationEffect;
        VolumeDialogController volumeDialogController = this.ringerInteractor.controller;
        ((SystemClockImpl) this.systemClock).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastClickTime < 400) {
            return;
        }
        this.lastClickTime = jCurrentTimeMillis;
        StateFlowImpl stateFlowImpl = this.drawerState;
        if ((stateFlowImpl.getValue() instanceof RingerDrawerState.Open) && !z) {
            Events.writeEvent(18, Integer.valueOf(i));
            LogBuffer logBuffer = this.volumeDialogLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("SysUI_VolumeDialog", LogLevel.DEBUG, new VolumeDialogLogger$$ExternalSyntheticLambda0(8), null);
            ((LogMessageImpl) logMessageObtain).int1 = i;
            logBuffer.commit(logMessageObtain);
            if (i == 0) {
                vibrationEffect = VibrationEffect.get(0);
            } else if (i == 1 || i != 2) {
                vibrationEffect = VibrationEffect.get(1);
            } else {
                volumeDialogController.scheduleTouchFeedback();
                vibrationEffect = null;
            }
            if (vibrationEffect != null) {
                this.vibrator.vibrate(vibrationEffect, this.sonificiationVibrationAttributes);
            }
            BuildersKt.launch$default(this.coroutineScope, null, null, new VolumeDialogRingerDrawerViewModel$maybeShowToast$1(this, i, null), 3);
            volumeDialogController.setRingerMode(i, false);
            VolumeDialogUiEvent volumeDialogUiEvent = i != 0 ? i != 1 ? i != 2 ? null : VolumeDialogUiEvent.RINGER_MODE_NORMAL : VolumeDialogUiEvent.RINGER_MODE_VIBRATE : VolumeDialogUiEvent.RINGER_MODE_SILENT;
            if (volumeDialogUiEvent != null) {
                this.uiEventLogger.log(volumeDialogUiEvent);
            }
        }
        this.visibilityInteractor.resetDismissTimeout();
        RingerDrawerState ringerDrawerState = (RingerDrawerState) stateFlowImpl.getValue();
        if (ringerDrawerState instanceof RingerDrawerState$Initial$Companion) {
            open = new RingerDrawerState.Open(i);
        } else if (ringerDrawerState instanceof RingerDrawerState.Open) {
            int i2 = ((RingerDrawerState.Open) stateFlowImpl.getValue()).mode;
            RingerDrawerState.Closed closed = new RingerDrawerState.Closed();
            closed.currentMode = i;
            closed.previousMode = i2;
            VarHandle.storeStoreFence();
            open = closed;
        } else {
            if (!(ringerDrawerState instanceof RingerDrawerState.Closed)) {
                throw new NoWhenBranchMatchedException();
            }
            open = new RingerDrawerState.Open(i);
        }
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, open);
    }
}
