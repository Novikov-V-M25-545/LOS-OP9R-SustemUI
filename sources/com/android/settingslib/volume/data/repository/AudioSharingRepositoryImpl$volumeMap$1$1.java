package com.android.settingslib.volume.data.repository;

import android.bluetooth.BluetoothVolumeControl;
import android.util.Log;
import com.android.internal.util.ConcurrentUtils;
import com.android.settingslib.bluetooth.VolumeControlProfile;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AudioSharingRepositoryImpl$volumeMap$1$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AudioSharingRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$volumeMap$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ AudioSharingRepositoryImpl$volumeMap$1$1$callback$1 $callback;
        public /* synthetic */ AudioSharingRepositoryImpl this$0;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            VolumeControlProfile volumeControlProfile = this.this$0.btManager.mProfileManager.mVolumeControlProfile;
            AudioSharingRepositoryImpl$volumeMap$1$1$callback$1 audioSharingRepositoryImpl$volumeMap$1$1$callback$1 = this.$callback;
            BluetoothVolumeControl bluetoothVolumeControl = volumeControlProfile.mService;
            if (bluetoothVolumeControl == null) {
                Log.w("VolumeControlProfile", "Proxy not attached to service. Cannot unregister callback.");
            } else {
                bluetoothVolumeControl.unregisterCallback(audioSharingRepositoryImpl$volumeMap$1$1$callback$1);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingRepositoryImpl$volumeMap$1$1(AudioSharingRepositoryImpl audioSharingRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioSharingRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AudioSharingRepositoryImpl$volumeMap$1$1 audioSharingRepositoryImpl$volumeMap$1$1 = new AudioSharingRepositoryImpl$volumeMap$1$1(this.this$0, continuation);
        audioSharingRepositoryImpl$volumeMap$1$1.L$0 = obj;
        return audioSharingRepositoryImpl$volumeMap$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioSharingRepositoryImpl$volumeMap$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AudioSharingRepositoryImpl$volumeMap$1$1$callback$1 audioSharingRepositoryImpl$volumeMap$1$1$callback$1 = new AudioSharingRepositoryImpl$volumeMap$1$1$callback$1();
            audioSharingRepositoryImpl$volumeMap$1$1$callback$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            VolumeControlProfile volumeControlProfile = this.this$0.btManager.mProfileManager.mVolumeControlProfile;
            Executor executor = ConcurrentUtils.DIRECT_EXECUTOR;
            BluetoothVolumeControl bluetoothVolumeControl = volumeControlProfile.mService;
            if (bluetoothVolumeControl == null) {
                Log.w("VolumeControlProfile", "Proxy not attached to service. Cannot register callback.");
            } else {
                bluetoothVolumeControl.registerCallback(executor, audioSharingRepositoryImpl$volumeMap$1$1$callback$1);
            }
            AudioSharingRepositoryImpl audioSharingRepositoryImpl = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = audioSharingRepositoryImpl;
            anonymousClass1.$callback = audioSharingRepositoryImpl$volumeMap$1$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, anonymousClass1, this) == coroutineSingletons) {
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
