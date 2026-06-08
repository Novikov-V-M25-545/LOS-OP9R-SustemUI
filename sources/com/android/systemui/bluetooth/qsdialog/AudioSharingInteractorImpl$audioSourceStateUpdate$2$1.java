package com.android.systemui.bluetooth.qsdialog;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AudioSharingInteractorImpl$audioSourceStateUpdate$2$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ AudioSharingInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingInteractorImpl$audioSourceStateUpdate$2$1(AudioSharingInteractorImpl audioSharingInteractorImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioSharingInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AudioSharingInteractorImpl$audioSourceStateUpdate$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AudioSharingInteractorImpl$audioSourceStateUpdate$2$1 audioSharingInteractorImpl$audioSourceStateUpdate$2$1 = (AudioSharingInteractorImpl$audioSourceStateUpdate$2$1) create((Unit) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        audioSharingInteractorImpl$audioSourceStateUpdate$2$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LogBuffer logBuffer = this.this$0.logger.logBuffer;
        logBuffer.commit(logBuffer.obtain("BluetoothTileDialogLog", LogLevel.DEBUG, new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(5), null));
        return Unit.INSTANCE;
    }
}
