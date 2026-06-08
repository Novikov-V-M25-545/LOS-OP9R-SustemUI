package com.android.settingslib.volume.data.repository;

import android.bluetooth.BluetoothLeAudio;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AudioSharingRepositoryImpl$primaryGroupId$1$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AudioSharingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingRepositoryImpl$primaryGroupId$1$1(AudioSharingRepositoryImpl audioSharingRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioSharingRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AudioSharingRepositoryImpl$primaryGroupId$1$1 audioSharingRepositoryImpl$primaryGroupId$1$1 = new AudioSharingRepositoryImpl$primaryGroupId$1$1(this.this$0, continuation);
        audioSharingRepositoryImpl$primaryGroupId$1$1.L$0 = obj;
        return audioSharingRepositoryImpl$primaryGroupId$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioSharingRepositoryImpl$primaryGroupId$1$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int broadcastToUnicastFallbackGroup;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BluetoothLeAudio bluetoothLeAudio = this.this$0.btManager.mProfileManager.mLeAudioProfile.mService;
            if (bluetoothLeAudio == null) {
                Log.w("LeAudioProfile", "Proxy not attached to service. Cannot get fallback group.");
                broadcastToUnicastFallbackGroup = -1;
            } else {
                broadcastToUnicastFallbackGroup = bluetoothLeAudio.getBroadcastToUnicastFallbackGroup();
            }
            Integer num = new Integer(broadcastToUnicastFallbackGroup);
            this.L$0 = null;
            this.label = 1;
            if (flowCollector.emit(num, this) == coroutineSingletons) {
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
