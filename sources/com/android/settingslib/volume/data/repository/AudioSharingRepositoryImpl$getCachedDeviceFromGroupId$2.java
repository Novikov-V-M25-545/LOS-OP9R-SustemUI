package com.android.settingslib.volume.data.repository;

import android.bluetooth.BluetoothDevice;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManager;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AudioSharingRepositoryImpl$getCachedDeviceFromGroupId$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $groupId;
    int label;
    final /* synthetic */ AudioSharingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingRepositoryImpl$getCachedDeviceFromGroupId$2(AudioSharingRepositoryImpl audioSharingRepositoryImpl, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioSharingRepositoryImpl;
        this.$groupId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AudioSharingRepositoryImpl$getCachedDeviceFromGroupId$2(this.this$0, this.$groupId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioSharingRepositoryImpl$getCachedDeviceFromGroupId$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant;
        List allConnectedDevices;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LocalBluetoothProfileManager localBluetoothProfileManager = this.this$0.btManager.mProfileManager;
        if (localBluetoothProfileManager != null && (localBluetoothLeBroadcastAssistant = localBluetoothProfileManager.mLeAudioBroadcastAssistant) != null && (allConnectedDevices = localBluetoothLeBroadcastAssistant.getAllConnectedDevices()) != null) {
            AudioSharingRepositoryImpl audioSharingRepositoryImpl = this.this$0;
            int i = this.$groupId;
            Iterator it = allConnectedDevices.iterator();
            while (it.hasNext()) {
                CachedBluetoothDevice cachedBluetoothDeviceFindDevice = audioSharingRepositoryImpl.btManager.mCachedDeviceManager.findDevice((BluetoothDevice) it.next());
                if (BluetoothUtils.getGroupId(cachedBluetoothDeviceFindDevice) != i) {
                    cachedBluetoothDeviceFindDevice = null;
                }
                if (cachedBluetoothDeviceFindDevice != null) {
                    return cachedBluetoothDeviceFindDevice;
                }
            }
        }
        return null;
    }
}
