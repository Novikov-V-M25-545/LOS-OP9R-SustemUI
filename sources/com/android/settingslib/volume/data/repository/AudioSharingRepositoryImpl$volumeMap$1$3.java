package com.android.settingslib.volume.data.repository;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.volume.shared.VolumeLogger$$ExternalSyntheticLambda0;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AudioSharingRepositoryImpl$volumeMap$1$3 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AudioSharingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingRepositoryImpl$volumeMap$1$3(AudioSharingRepositoryImpl audioSharingRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioSharingRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AudioSharingRepositoryImpl$volumeMap$1$3 audioSharingRepositoryImpl$volumeMap$1$3 = new AudioSharingRepositoryImpl$volumeMap$1$3(this.this$0, continuation);
        audioSharingRepositoryImpl$volumeMap$1$3.L$0 = obj;
        return audioSharingRepositoryImpl$volumeMap$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AudioSharingRepositoryImpl$volumeMap$1$3 audioSharingRepositoryImpl$volumeMap$1$3 = (AudioSharingRepositoryImpl$volumeMap$1$3) create((Map) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        audioSharingRepositoryImpl$volumeMap$1$3.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map map = (Map) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LogBuffer logBuffer = this.this$0.logger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("SysUI_Volume", LogLevel.DEBUG, new VolumeLogger$$ExternalSyntheticLambda0(0), null);
        ((LogMessageImpl) logMessageObtain).str1 = map.toString();
        logBuffer.commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
