package com.android.settingslib.volume.data.repository;

import android.bluetooth.BluetoothDevice;
import com.android.settingslib.bluetooth.BluetoothUtils;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AudioSharingRepositoryImpl$volumeMap$1$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ AudioSharingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingRepositoryImpl$volumeMap$1$2(AudioSharingRepositoryImpl audioSharingRepositoryImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = audioSharingRepositoryImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AudioSharingRepositoryImpl$volumeMap$1$2 audioSharingRepositoryImpl$volumeMap$1$2 = new AudioSharingRepositoryImpl$volumeMap$1$2(this.this$0, (Continuation) obj3);
        audioSharingRepositoryImpl$volumeMap$1$2.L$0 = (Map) obj;
        audioSharingRepositoryImpl$volumeMap$1$2.L$1 = (Pair) obj2;
        return audioSharingRepositoryImpl$volumeMap$1$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map map = (Map) this.L$0;
        Pair pair = (Pair) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int groupId = BluetoothUtils.getGroupId(this.this$0.btManager.mCachedDeviceManager.findDevice((BluetoothDevice) pair.getFirst()));
        return groupId != -1 ? MapsKt.plus(map, new Pair(new Integer(groupId), pair.getSecond())) : map;
    }
}
