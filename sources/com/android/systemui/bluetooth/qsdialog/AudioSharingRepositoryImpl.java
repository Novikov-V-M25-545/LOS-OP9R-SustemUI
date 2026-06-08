package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothLeAudioContentMetadata;
import android.bluetooth.BluetoothLeBroadcast;
import android.bluetooth.BluetoothLeBroadcastMetadata;
import android.bluetooth.BluetoothLeBroadcastSettings;
import android.bluetooth.BluetoothLeBroadcastSubgroupSettings;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManagerCallbackExtKt;
import com.google.common.collect.ImmutableList;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingRepositoryImpl implements AudioSharingRepository {
    public final Flow audioSourceStateUpdate;
    public final CoroutineDispatcher backgroundDispatcher;
    public final StateFlow inAudioSharing;
    public final ReadonlyStateFlow isAudioSharingProfilesReady;
    public final LocalBluetoothManager localBluetoothManager;
    public final BluetoothTileDialogLogger logger;
    public final com.android.settingslib.volume.data.repository.AudioSharingRepository settingsLibAudioSharingRepository;

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingRepositoryImpl$addSource$2, reason: invalid class name */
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
            LocalBluetoothLeBroadcast leAudioBroadcastProfile;
            BluetoothLeBroadcastMetadata latestBluetoothLeBroadcastMetadata;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.android.settingslib.volume.data.repository.AudioSharingRepository audioSharingRepository = AudioSharingRepositoryImpl.this.settingsLibAudioSharingRepository;
                this.label = 1;
                obj = audioSharingRepository.audioSharingAvailable(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue() && (leAudioBroadcastProfile = AudioSharingRepositoryImpl.this.getLeAudioBroadcastProfile()) != null && (latestBluetoothLeBroadcastMetadata = leAudioBroadcastProfile.getLatestBluetoothLeBroadcastMetadata()) != null) {
                AudioSharingRepositoryImpl audioSharingRepositoryImpl = AudioSharingRepositoryImpl.this;
                LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant = audioSharingRepositoryImpl.localBluetoothManager.mProfileManager.mLeAudioBroadcastAssistant;
                if (localBluetoothLeBroadcastAssistant != null) {
                    Iterator it = localBluetoothLeBroadcastAssistant.getAllConnectedDevices().iterator();
                    while (it.hasNext()) {
                        localBluetoothLeBroadcastAssistant.addSource((BluetoothDevice) it.next(), latestBluetoothLeBroadcastMetadata);
                        audioSharingRepositoryImpl.logger.logAudioSharingRequest(AudioSharingRequest.ADD_SOURCE);
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingRepositoryImpl$isAudioSharingProfilesReady$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05982 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public C05982(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C05982 c05982 = AudioSharingRepositoryImpl.this.new C05982(continuation);
            c05982.L$0 = obj;
            return c05982;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05982) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LocalBluetoothLeBroadcast leAudioBroadcastProfile = AudioSharingRepositoryImpl.this.getLeAudioBroadcastProfile();
                Boolean boolValueOf = Boolean.valueOf(leAudioBroadcastProfile != null && leAudioBroadcastProfile.mIsBroadcastProfileReady && (localBluetoothLeBroadcastAssistant = AudioSharingRepositoryImpl.this.localBluetoothManager.mProfileManager.mLeAudioBroadcastAssistant) != null && localBluetoothLeBroadcastAssistant.mIsProfileReady);
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(boolValueOf, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingRepositoryImpl$setActive$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05992 extends SuspendLambda implements Function2 {
        final /* synthetic */ CachedBluetoothDevice $cachedBluetoothDevice;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05992(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation) {
            super(2, continuation);
            this.$cachedBluetoothDevice = cachedBluetoothDevice;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingRepositoryImpl.this.new C05992(this.$cachedBluetoothDevice, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05992) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.android.settingslib.volume.data.repository.AudioSharingRepository audioSharingRepository = AudioSharingRepositoryImpl.this.settingsLibAudioSharingRepository;
                this.label = 1;
                obj = audioSharingRepository.audioSharingAvailable(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Unit unit = Unit.INSTANCE;
            if (!zBooleanValue) {
                return unit;
            }
            this.$cachedBluetoothDevice.setActive();
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingRepositoryImpl$startAudioSharing$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06002 extends SuspendLambda implements Function2 {
        int label;

        public C06002(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingRepositoryImpl.this.new C06002(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06002) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.android.settingslib.volume.data.repository.AudioSharingRepository audioSharingRepository = AudioSharingRepositoryImpl.this.settingsLibAudioSharingRepository;
                this.label = 1;
                obj = audioSharingRepository.audioSharingAvailable(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Unit unit = Unit.INSTANCE;
            if (!zBooleanValue) {
                return unit;
            }
            LocalBluetoothLeBroadcast leAudioBroadcastProfile = AudioSharingRepositoryImpl.this.getLeAudioBroadcastProfile();
            if (leAudioBroadcastProfile != null) {
                leAudioBroadcastProfile.mNewAppSourceName = "Sharing audio";
                BluetoothLeBroadcast bluetoothLeBroadcast = leAudioBroadcastProfile.mServiceBroadcast;
                if (bluetoothLeBroadcast == null) {
                    Log.d("LocalBluetoothLeBroadcast", "The BluetoothLeBroadcast is null when starting the private broadcast.");
                } else if (bluetoothLeBroadcast.getAllBroadcastMetadata().size() >= leAudioBroadcastProfile.mServiceBroadcast.getMaximumNumberOfBroadcasts()) {
                    Log.d("LocalBluetoothLeBroadcast", "Skip starting the broadcast due to number limit.");
                } else {
                    String str = leAudioBroadcastProfile.mBroadcastName;
                    String str2 = leAudioBroadcastProfile.mProgramInfo;
                    boolean z = leAudioBroadcastProfile.mImproveCompatibility;
                    StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("startBroadcast: language = null , programInfo = ", str2, ", broadcastName = ", str, ", improveCompatibility = ");
                    sbM.append(z);
                    Log.d("LocalBluetoothLeBroadcast", sbM.toString());
                    byte[] bArr = null;
                    leAudioBroadcastProfile.mBluetoothLeAudioContentMetadata = new BluetoothLeAudioContentMetadata.Builder().setLanguage((String) null).setProgramInfo(str2).build();
                    BluetoothLeBroadcastSubgroupSettings bluetoothLeBroadcastSubgroupSettingsBuild = new BluetoothLeBroadcastSubgroupSettings.Builder().setPreferredQuality(!z ? 1 : 0).setContentMetadata(leAudioBroadcastProfile.mBluetoothLeAudioContentMetadata).build();
                    if (TextUtils.isEmpty(str)) {
                        str = null;
                    }
                    byte[] bArr2 = leAudioBroadcastProfile.mBroadcastCode;
                    if (bArr2 != null && bArr2.length > 0) {
                        bArr = bArr2;
                    }
                    ImmutableList immutableListOf = ImmutableList.of((Object) bluetoothLeBroadcastSubgroupSettingsBuild);
                    BluetoothLeBroadcastSettings.Builder broadcastCode = new BluetoothLeBroadcastSettings.Builder().setPublicBroadcast(true).setBroadcastName(str).setBroadcastCode(bArr);
                    ImmutableList.Itr itrListIterator = immutableListOf.listIterator(0);
                    while (itrListIterator.hasNext()) {
                        broadcastCode.addSubgroupSettings((BluetoothLeBroadcastSubgroupSettings) itrListIterator.next());
                    }
                    leAudioBroadcastProfile.mServiceBroadcast.startBroadcast(broadcastCode.build());
                }
            }
            AudioSharingRepositoryImpl.this.logger.logAudioSharingRequest(AudioSharingRequest.START_BROADCAST);
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingRepositoryImpl$stopAudioSharing$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06012 extends SuspendLambda implements Function2 {
        int label;

        public C06012(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingRepositoryImpl.this.new C06012(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06012) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.android.settingslib.volume.data.repository.AudioSharingRepository audioSharingRepository = AudioSharingRepositoryImpl.this.settingsLibAudioSharingRepository;
                this.label = 1;
                obj = audioSharingRepository.audioSharingAvailable(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Unit unit = Unit.INSTANCE;
            if (!zBooleanValue) {
                return unit;
            }
            LocalBluetoothLeBroadcast leAudioBroadcastProfile = AudioSharingRepositoryImpl.this.getLeAudioBroadcastProfile();
            if (leAudioBroadcastProfile != null) {
                int i2 = leAudioBroadcastProfile.mBroadcastId;
                if (leAudioBroadcastProfile.mServiceBroadcast == null) {
                    Log.d("LocalBluetoothLeBroadcast", "The BluetoothLeBroadcast is null when stopping the broadcast.");
                } else {
                    Log.d("LocalBluetoothLeBroadcast", "stopBroadcast()");
                    leAudioBroadcastProfile.mServiceBroadcast.stopBroadcast(i2);
                }
            }
            AudioSharingRepositoryImpl.this.logger.logAudioSharingRequest(AudioSharingRequest.STOP_BROADCAST);
            return unit;
        }
    }

    public AudioSharingRepositoryImpl(LocalBluetoothManager localBluetoothManager, com.android.settingslib.volume.data.repository.AudioSharingRepository audioSharingRepository, BluetoothTileDialogLogger bluetoothTileDialogLogger, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
        this.localBluetoothManager = localBluetoothManager;
        this.settingsLibAudioSharingRepository = audioSharingRepository;
        this.logger = bluetoothTileDialogLogger;
        this.backgroundDispatcher = coroutineDispatcher;
        Flow onServiceStateChanged = LocalBluetoothProfileManagerCallbackExtKt.getOnServiceStateChanged(localBluetoothManager.mProfileManager);
        AudioSharingRepositoryImpl$special$$inlined$map$1 audioSharingRepositoryImpl$special$$inlined$map$1 = new AudioSharingRepositoryImpl$special$$inlined$map$1();
        audioSharingRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = onServiceStateChanged;
        audioSharingRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(audioSharingRepositoryImpl$special$$inlined$map$1, new C05982(null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
        this.isAudioSharingProfilesReady = readonlyStateFlowStateIn;
        this.audioSourceStateUpdate = FlowKt.flowOn(FlowKt.transformLatest(readonlyStateFlowStateIn, new AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$1(this, null)), coroutineDispatcher);
        this.inAudioSharing = audioSharingRepository.getInAudioSharing();
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final Object addSource(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(null), continuation);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final Object audioSharingAvailable(ContinuationImpl continuationImpl) {
        return this.settingsLibAudioSharingRepository.audioSharingAvailable(continuationImpl);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final Flow getAudioSourceStateUpdate() {
        return this.audioSourceStateUpdate;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final StateFlow getInAudioSharing() {
        return this.inAudioSharing;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final LocalBluetoothLeBroadcast getLeAudioBroadcastProfile() {
        return this.localBluetoothManager.mProfileManager.mLeAudioBroadcast;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final StateFlow isAudioSharingProfilesReady() {
        return this.isAudioSharingProfilesReady;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final Object setActive(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C05992(cachedBluetoothDevice, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final Object startAudioSharing(Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C06002(null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public final Object stopAudioSharing(Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C06012(null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
