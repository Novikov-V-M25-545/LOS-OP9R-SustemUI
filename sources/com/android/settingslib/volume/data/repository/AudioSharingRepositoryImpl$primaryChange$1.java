package com.android.settingslib.volume.data.repository;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.provider.Settings;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.systemui.keyboard.KeyboardUI;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AudioSharingRepositoryImpl$primaryChange$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AudioSharingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingRepositoryImpl$primaryChange$1(AudioSharingRepositoryImpl audioSharingRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioSharingRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AudioSharingRepositoryImpl$primaryChange$1 audioSharingRepositoryImpl$primaryChange$1 = new AudioSharingRepositoryImpl$primaryChange$1(this.this$0, continuation);
        audioSharingRepositoryImpl$primaryChange$1.L$0 = obj;
        return audioSharingRepositoryImpl$primaryChange$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioSharingRepositoryImpl$primaryChange$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.ContentObserver, com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$primaryChange$1$callback$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ?? r7 = new ContentObserver() { // from class: com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl$primaryChange$1$callback$1
                {
                    super(null);
                }

                @Override // android.database.ContentObserver
                public final void onChange(boolean z) {
                    ProducerScope producerScope2 = producerScope;
                    BuildersKt.launch$default(producerScope2, null, null, new AudioSharingRepositoryImpl$primaryChange$1$callback$1$onChange$1(producerScope2, null), 3);
                }
            };
            ContentResolver contentResolver = this.this$0.contentResolver;
            KeyboardUI.BluetoothErrorListener bluetoothErrorListener = BluetoothUtils.sErrorListener;
            contentResolver.registerContentObserver(Settings.Secure.getUriFor("bluetooth_le_broadcast_fallback_active_group_id"), false, r7);
            AudioSharingRepositoryImpl audioSharingRepositoryImpl = this.this$0;
            AudioSharingRepositoryImpl$primaryChange$1$$ExternalSyntheticLambda0 audioSharingRepositoryImpl$primaryChange$1$$ExternalSyntheticLambda0 = new AudioSharingRepositoryImpl$primaryChange$1$$ExternalSyntheticLambda0();
            audioSharingRepositoryImpl$primaryChange$1$$ExternalSyntheticLambda0.f$0 = audioSharingRepositoryImpl;
            audioSharingRepositoryImpl$primaryChange$1$$ExternalSyntheticLambda0.f$1 = r7;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, audioSharingRepositoryImpl$primaryChange$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
