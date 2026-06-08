package com.android.settingslib.volume.data.repository;

import android.content.ContentResolver;
import android.media.AudioManager;
import android.net.Uri;
import android.provider.Settings;
import android.util.Log;
import com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl;
import com.android.settingslib.volume.shared.model.AudioManagerEvent;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.settingslib.volume.shared.model.AudioStreamModel;
import com.android.settingslib.volume.shared.model.RingerMode;
import com.android.systemui.volume.shared.VolumeLogger;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioRepositoryImpl implements AudioRepository {
    public final AudioManager audioManager;
    public final AudioManagerEventsReceiverImpl audioManagerEventsReceiver;
    public final CoroutineContext backgroundCoroutineContext;
    public final ContentResolver contentResolver;
    public final CoroutineScope coroutineScope;
    public final VolumeLogger logger;
    public final ReadonlyStateFlow mode;
    public final ReadonlyStateFlow ringerMode;
    public final Map streamSettingNames;
    public final ProducingVolumeController volumeController;
    public final ReadonlySharedFlow volumeControllerEvents;

    /* JADX INFO: renamed from: com.android.settingslib.volume.data.repository.AudioRepositoryImpl$getBluetoothAudioDeviceCategory$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $bluetoothAddress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation continuation) {
            super(2, continuation);
            this.$bluetoothAddress = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioRepositoryImpl.this.new AnonymousClass2(this.$bluetoothAddress, continuation);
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
            return new Integer(AudioRepositoryImpl.this.audioManager.getBluetoothAudioDeviceCategory(this.$bluetoothAddress));
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.volume.data.repository.AudioRepositoryImpl$notifyVolumeControllerVisible$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05682 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isVisible;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05682(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$isVisible = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioRepositoryImpl.this.new C05682(this.$isVisible, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C05682 c05682 = (C05682) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c05682.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AudioRepositoryImpl audioRepositoryImpl = AudioRepositoryImpl.this;
            audioRepositoryImpl.audioManager.notifyVolumeControllerVisible(audioRepositoryImpl.volumeController, this.$isVisible);
            return Unit.INSTANCE;
        }
    }

    public AudioRepositoryImpl(AudioManagerEventsReceiverImpl audioManagerEventsReceiverImpl, AudioManager audioManager, ContentResolver contentResolver, CoroutineContext coroutineContext, CoroutineScope coroutineScope, VolumeLogger volumeLogger) {
        this.audioManagerEventsReceiver = audioManagerEventsReceiverImpl;
        this.audioManager = audioManager;
        this.contentResolver = contentResolver;
        this.backgroundCoroutineContext = coroutineContext;
        this.coroutineScope = coroutineScope;
        this.logger = volumeLogger;
        ProducingVolumeController producingVolumeController = new ProducingVolumeController();
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 32, null, 5);
        producingVolumeController.mutableEvents = sharedFlowImplMutableSharedFlow$default;
        ReadonlySharedFlow readonlySharedFlow = new ReadonlySharedFlow(sharedFlowImplMutableSharedFlow$default);
        producingVolumeController.events = readonlySharedFlow;
        VarHandle.storeStoreFence();
        this.volumeController = producingVolumeController;
        AudioStream.m920constructorimpl(0);
        Pair pair = new Pair(AudioStream.m919boximpl(0), "volume_voice");
        AudioStream.m920constructorimpl(1);
        Pair pair2 = new Pair(AudioStream.m919boximpl(1), "volume_system");
        AudioStream.m920constructorimpl(2);
        Pair pair3 = new Pair(AudioStream.m919boximpl(2), "volume_ring");
        AudioStream.m920constructorimpl(3);
        Pair pair4 = new Pair(AudioStream.m919boximpl(3), "volume_music");
        AudioStream.m920constructorimpl(4);
        Pair pair5 = new Pair(AudioStream.m919boximpl(4), "volume_alarm");
        AudioStream.m920constructorimpl(5);
        Pair pair6 = new Pair(AudioStream.m919boximpl(5), "volume_notification");
        AudioStream.m920constructorimpl(6);
        Pair pair7 = new Pair(AudioStream.m919boximpl(6), "volume_bluetooth_sco");
        AudioStream.m920constructorimpl(10);
        Pair pair8 = new Pair(AudioStream.m919boximpl(10), "volume_a11y");
        AudioStream.m920constructorimpl(11);
        this.streamSettingNames = MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair(AudioStream.m919boximpl(11), "volume_assistant"));
        this.volumeControllerEvents = readonlySharedFlow;
        this.mode = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowKt.callbackFlow(new AudioRepositoryImpl$mode$1(this, null)), new AudioRepositoryImpl$mode$2(this, null)), coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Integer.valueOf(audioManager.getMode()));
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1FilterIsInstance = FlowKt.filterIsInstance(audioManagerEventsReceiverImpl.events, Reflection.getOrCreateKotlinClass(AudioManagerEvent.InternalRingerModeChanged.class));
        AudioRepositoryImpl$special$$inlined$map$1 audioRepositoryImpl$special$$inlined$map$1 = new AudioRepositoryImpl$special$$inlined$map$1(0);
        audioRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1FilterIsInstance;
        audioRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.onStart(audioRepositoryImpl$special$$inlined$map$1, new AudioRepositoryImpl$ringerMode$2(this, null)), coroutineContext);
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        int ringerModeInternal = audioManager.getRingerModeInternal();
        RingerMode.m922constructorimpl(ringerModeInternal);
        this.ringerMode = FlowKt.stateIn(flowFlowOn, coroutineScope, startedWhileSubscribedWhileSubscribed, RingerMode.m921boximpl(ringerModeInternal));
        try {
            audioManager.setVolumeController(producingVolumeController);
        } catch (SecurityException e) {
            Log.wtf("AudioManager", "Unable to set the volume controller", e);
        }
    }

    /* JADX INFO: renamed from: access$getCurrentAudioStream-tLTdkI8, reason: not valid java name */
    public static final AudioStreamModel m908access$getCurrentAudioStreamtLTdkI8(AudioRepositoryImpl audioRepositoryImpl, int i) {
        int streamMinVolume;
        audioRepositoryImpl.getClass();
        try {
            streamMinVolume = audioRepositoryImpl.audioManager.getStreamMinVolume(i);
        } catch (IllegalArgumentException unused) {
            streamMinVolume = audioRepositoryImpl.audioManager.getStreamMinVolume(0);
        }
        return new AudioStreamModel(i, audioRepositoryImpl.audioManager.getStreamVolume(i), streamMinVolume, audioRepositoryImpl.audioManager.getStreamMaxVolume(i), audioRepositoryImpl.audioManager.isStreamMutableByUi(i), audioRepositoryImpl.audioManager.isStreamAffectedByRingerMode(i), audioRepositoryImpl.audioManager.isStreamMute(i));
    }

    /* JADX INFO: renamed from: getAudioStream-tLTdkI8, reason: not valid java name */
    public final Flow m909getAudioStreamtLTdkI8(int i) {
        ReadonlySharedFlow readonlySharedFlow = this.audioManagerEventsReceiver.events;
        AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$1 audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$1 = new AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$1();
        audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$1.$this_unsafeTransform$inlined = readonlySharedFlow;
        audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$1.$audioStream$inlined = i;
        VarHandle.storeStoreFence();
        String str = (String) this.streamSettingNames.get(AudioStream.m919boximpl(i));
        Uri uriFor = str != null ? Settings.System.getUriFor(str) : null;
        Flow flowCallbackFlow = uriFor == null ? EmptyFlow.INSTANCE : FlowKt.callbackFlow(new AudioRepositoryImpl$volumeSettingChanges$1(this, uriFor, null));
        AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$2 audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$2 = new AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$2();
        audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$2.$this_unsafeTransform$inlined = this.volumeControllerEvents;
        VarHandle.storeStoreFence();
        Flow flowBuffer$default = FlowKt.buffer$default(FlowKt.merge(audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$1, flowCallbackFlow, audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$filter$2), -1, 2);
        AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1 audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1 = new AudioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1();
        audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1.$this_unsafeTransform$inlined = flowBuffer$default;
        audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1.this$0 = this;
        audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1.$audioStream$inlined = i;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.onStart(audioRepositoryImpl$getAudioStreamtLTdkI8$$inlined$map$1, new AudioRepositoryImpl$getAudioStream$4(this, i, null))), new AudioRepositoryImpl$getAudioStream$5(this, i, null)), this.backgroundCoroutineContext);
    }

    public final Object getBluetoothAudioDeviceCategory(String str, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundCoroutineContext, new AnonymousClass2(str, null), continuation);
    }

    public final ReadonlyStateFlow getCommunicationDevice() {
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(FlowKt.callbackFlow(new AudioRepositoryImpl$communicationDevice$1(this, null)));
        AudioRepositoryImpl$special$$inlined$map$1 audioRepositoryImpl$special$$inlined$map$1 = new AudioRepositoryImpl$special$$inlined$map$1(1);
        audioRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull;
        audioRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(audioRepositoryImpl$special$$inlined$map$1, new AudioRepositoryImpl$communicationDevice$3(this, null)), this.backgroundCoroutineContext), this.coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), this.audioManager.getCommunicationDevice());
    }

    /* JADX INFO: renamed from: getLastAudibleVolume-VrMivd8, reason: not valid java name */
    public final Object m910getLastAudibleVolumeVrMivd8(int i, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundCoroutineContext, new AudioRepositoryImpl$getLastAudibleVolume$2(this, i, null), continuation);
    }

    public final Object notifyVolumeControllerVisible(boolean z, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundCoroutineContext, new C05682(z, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: setMuted-ZdW0WiI, reason: not valid java name */
    public final Object m911setMutedZdW0WiI(int i, boolean z, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundCoroutineContext, new AudioRepositoryImpl$setMuted$2(z, this, i, null), continuation);
    }

    /* JADX INFO: renamed from: setRingerModeInternal-2JRsiQU, reason: not valid java name */
    public final Object m912setRingerModeInternal2JRsiQU(int i, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundCoroutineContext, new AudioRepositoryImpl$setRingerModeInternal$2(this, i, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: setVolume-ZdW0WiI, reason: not valid java name */
    public final Object m913setVolumeZdW0WiI(int i, int i2, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundCoroutineContext, new AudioRepositoryImpl$setVolume$2(this, i, i2, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
