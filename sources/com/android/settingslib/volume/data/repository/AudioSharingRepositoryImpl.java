package com.android.settingslib.volume.data.repository;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothVolumeControl;
import android.content.ContentResolver;
import android.provider.Settings;
import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothEventManagerExtKt;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LeAudioProfile;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManager;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManagerCallbackExtKt;
import com.android.settingslib.bluetooth.VolumeControlProfile;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.volume.shared.VolumeLogger;
import com.android.systemui.volume.shared.VolumeLogger$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingRepositoryImpl implements AudioSharingRepository {
    public final CoroutineContext backgroundCoroutineContext;
    public final LocalBluetoothManager btManager;
    public final ContentResolver contentResolver;
    public final ReadonlyStateFlow inAudioSharing;
    public final ReadonlyStateFlow isAudioSharingProfilesReady;
    public final VolumeLogger logger;
    public final CallbackFlowBuilder primaryChange;
    public final ReadonlyStateFlow primaryDevice;
    public final ReadonlyStateFlow primaryGroupId;
    public final ReadonlyStateFlow secondaryDevice;
    public final ReadonlyStateFlow secondaryGroupId;
    public final ReadonlyStateFlow volumeMap;

    /* JADX INFO: renamed from: com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$audioSharingAvailable$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ContentResolver contentResolver;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z = true;
            if (!BluetoothUtils.isAudioSharingSupported() && ((contentResolver = AudioSharingRepositoryImpl.this.contentResolver) == null || Settings.Global.getInt(contentResolver, "bluetooth_le_audio_sharing_ui_preview_enabled", 0) != 1 || !BluetoothUtils.isAudioSharingSupported())) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$setSecondaryVolume$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05692 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $volume;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05692(int i, Continuation continuation) {
            super(2, continuation);
            this.$volume = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingRepositoryImpl.this.new C05692(this.$volume, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05692) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AudioSharingRepositoryImpl audioSharingRepositoryImpl = AudioSharingRepositoryImpl.this;
            LocalBluetoothManager localBluetoothManager = audioSharingRepositoryImpl.btManager;
            VolumeControlProfile volumeControlProfile = localBluetoothManager.mProfileManager.mVolumeControlProfile;
            if (volumeControlProfile == null) {
                return null;
            }
            int i = this.$volume;
            CachedBluetoothDevice secondaryDeviceForBroadcast = BluetoothUtils.getSecondaryDeviceForBroadcast(localBluetoothManager);
            if (secondaryDeviceForBroadcast != null) {
                BluetoothDevice bluetoothDevice = secondaryDeviceForBroadcast.mDevice;
                BluetoothVolumeControl bluetoothVolumeControl = volumeControlProfile.mService;
                if (bluetoothVolumeControl == null) {
                    Log.w("VolumeControlProfile", "Proxy not attached to service. Cannot set volume offset.");
                } else if (bluetoothDevice == null) {
                    Log.w("VolumeControlProfile", "Device is null. Cannot set volume offset.");
                } else {
                    bluetoothVolumeControl.setDeviceVolume(bluetoothDevice, i, true);
                }
                LogBuffer logBuffer = audioSharingRepositoryImpl.logger.logBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("SysUI_Volume", LogLevel.DEBUG, new VolumeLogger$$ExternalSyntheticLambda0(3), null);
                ((LogMessageImpl) logMessageObtain).int1 = i;
                logBuffer.commit(logMessageObtain);
            }
            return Unit.INSTANCE;
        }
    }

    public AudioSharingRepositoryImpl(ContentResolver contentResolver, LocalBluetoothManager localBluetoothManager, CoroutineScope coroutineScope, CoroutineContext coroutineContext, VolumeLogger volumeLogger) {
        this.contentResolver = contentResolver;
        this.btManager = localBluetoothManager;
        this.backgroundCoroutineContext = coroutineContext;
        this.logger = volumeLogger;
        Flow onServiceStateChanged = LocalBluetoothProfileManagerCallbackExtKt.getOnServiceStateChanged(localBluetoothManager.mProfileManager);
        int i = 0;
        AudioSharingRepositoryImpl$special$$inlined$map$1 audioSharingRepositoryImpl$special$$inlined$map$1 = new AudioSharingRepositoryImpl$special$$inlined$map$1(i);
        audioSharingRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = onServiceStateChanged;
        audioSharingRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.onStart(audioSharingRepositoryImpl$special$$inlined$map$1, new AudioSharingRepositoryImpl$isAudioSharingProfilesReady$2(this, null)), coroutineContext);
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool = Boolean.FALSE;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(flowFlowOn, coroutineScope, startedWhileSubscribedWhileSubscribed, bool);
        this.isAudioSharingProfilesReady = readonlyStateFlowStateIn;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn, new AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.inAudioSharing = readonlyStateFlowStateIn2;
        this.primaryChange = FlowKt.callbackFlow(new AudioSharingRepositoryImpl$primaryChange$1(this, null));
        ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn, new AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$2(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), -1);
        this.primaryGroupId = readonlyStateFlowStateIn3;
        AudioSharingRepositoryImpl$special$$inlined$map$3 audioSharingRepositoryImpl$special$$inlined$map$3 = new AudioSharingRepositoryImpl$special$$inlined$map$3(i);
        audioSharingRepositoryImpl$special$$inlined$map$3.$this_unsafeTransform$inlined = readonlyStateFlowStateIn3;
        audioSharingRepositoryImpl$special$$inlined$map$3.this$0 = this;
        VarHandle.storeStoreFence();
        this.primaryDevice = FlowKt.stateIn(audioSharingRepositoryImpl$special$$inlined$map$3, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(readonlyStateFlowStateIn, new AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$3(this, null));
        CallbackFlowBuilder onProfileConnectionStateChanged = BluetoothEventManagerExtKt.getOnProfileConnectionStateChanged(localBluetoothManager.mEventManager);
        int i2 = 1;
        AudioSharingRepositoryImpl$special$$inlined$map$6 audioSharingRepositoryImpl$special$$inlined$map$6 = new AudioSharingRepositoryImpl$special$$inlined$map$6(i2);
        audioSharingRepositoryImpl$special$$inlined$map$6.$this_unsafeTransform$inlined = onProfileConnectionStateChanged;
        VarHandle.storeStoreFence();
        AudioSharingRepositoryImpl$special$$inlined$map$4 audioSharingRepositoryImpl$special$$inlined$map$4 = new AudioSharingRepositoryImpl$special$$inlined$map$4(i);
        audioSharingRepositoryImpl$special$$inlined$map$4.$this_unsafeTransform$inlined = audioSharingRepositoryImpl$special$$inlined$map$6;
        audioSharingRepositoryImpl$special$$inlined$map$4.this$0 = this;
        VarHandle.storeStoreFence();
        AudioSharingRepositoryImpl$special$$inlined$map$3 audioSharingRepositoryImpl$special$$inlined$map$32 = new AudioSharingRepositoryImpl$special$$inlined$map$3(i2);
        audioSharingRepositoryImpl$special$$inlined$map$32.$this_unsafeTransform$inlined = readonlyStateFlowStateIn3;
        audioSharingRepositoryImpl$special$$inlined$map$32.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn4 = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowKt.merge(channelFlowTransformLatestTransformLatest, audioSharingRepositoryImpl$special$$inlined$map$4, audioSharingRepositoryImpl$special$$inlined$map$32), new AudioSharingRepositoryImpl$secondaryDevice$5(this, null)), coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this.secondaryDevice = readonlyStateFlowStateIn4;
        AudioSharingRepositoryImpl$special$$inlined$map$6 audioSharingRepositoryImpl$special$$inlined$map$62 = new AudioSharingRepositoryImpl$special$$inlined$map$6(i);
        audioSharingRepositoryImpl$special$$inlined$map$62.$this_unsafeTransform$inlined = readonlyStateFlowStateIn4;
        VarHandle.storeStoreFence();
        this.secondaryGroupId = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onEach(audioSharingRepositoryImpl$special$$inlined$map$62, new AudioSharingRepositoryImpl$secondaryGroupId$2(this, null)), coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), -1);
        this.volumeMap = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$4(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), MapsKt.emptyMap());
    }

    public static final boolean access$isAudioSharingProfilesReady(AudioSharingRepositoryImpl audioSharingRepositoryImpl) {
        LocalBluetoothProfileManager localBluetoothProfileManager = audioSharingRepositoryImpl.btManager.mProfileManager;
        LocalBluetoothLeBroadcast localBluetoothLeBroadcast = localBluetoothProfileManager.mLeAudioBroadcast;
        if (localBluetoothLeBroadcast != null ? localBluetoothLeBroadcast.mIsBroadcastProfileReady : false) {
            LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant = localBluetoothProfileManager.mLeAudioBroadcastAssistant;
            if (localBluetoothLeBroadcastAssistant != null ? localBluetoothLeBroadcastAssistant.mIsProfileReady : false) {
                VolumeControlProfile volumeControlProfile = localBluetoothProfileManager.mVolumeControlProfile;
                if (volumeControlProfile != null ? volumeControlProfile.mIsProfileReady : false) {
                    LeAudioProfile leAudioProfile = localBluetoothProfileManager.mLeAudioProfile;
                    if (leAudioProfile != null ? leAudioProfile.mIsProfileReady : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final Object audioSharingAvailable(ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(this.backgroundCoroutineContext, new AnonymousClass2(null), continuationImpl);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final StateFlow getInAudioSharing() {
        return this.inAudioSharing;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final StateFlow getPrimaryDevice() {
        return this.primaryDevice;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final StateFlow getPrimaryGroupId() {
        return this.primaryGroupId;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final StateFlow getSecondaryDevice() {
        return this.secondaryDevice;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final StateFlow getSecondaryGroupId() {
        return this.secondaryGroupId;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final StateFlow getVolumeMap() {
        return this.volumeMap;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public final Object setSecondaryVolume(int i, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundCoroutineContext, new C05692(i, null), continuation);
    }
}
