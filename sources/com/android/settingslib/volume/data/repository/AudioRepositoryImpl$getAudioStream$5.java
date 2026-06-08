package com.android.settingslib.volume.data.repository;

import android.media.AudioSystem;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.settingslib.volume.shared.model.AudioStreamModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.volume.shared.VolumeLogger;
import com.android.systemui.volume.shared.VolumeLogger$$ExternalSyntheticLambda0;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AudioRepositoryImpl$getAudioStream$5 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $audioStream;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AudioRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioRepositoryImpl$getAudioStream$5(AudioRepositoryImpl audioRepositoryImpl, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioRepositoryImpl;
        this.$audioStream = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AudioRepositoryImpl$getAudioStream$5 audioRepositoryImpl$getAudioStream$5 = new AudioRepositoryImpl$getAudioStream$5(this.this$0, this.$audioStream, continuation);
        audioRepositoryImpl$getAudioStream$5.L$0 = obj;
        return audioRepositoryImpl$getAudioStream$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AudioRepositoryImpl$getAudioStream$5 audioRepositoryImpl$getAudioStream$5 = (AudioRepositoryImpl$getAudioStream$5) create((AudioStreamModel) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        audioRepositoryImpl$getAudioStream$5.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AudioStreamModel audioStreamModel = (AudioStreamModel) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        VolumeLogger volumeLogger = this.this$0.logger;
        int i = this.$audioStream;
        LogBuffer logBuffer = volumeLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("SysUI_Volume", LogLevel.DEBUG, new VolumeLogger$$ExternalSyntheticLambda0(5), null);
        Set set = AudioStream.supportedStreamTypes;
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = AudioSystem.streamToString(i);
        logMessageImpl.int1 = audioStreamModel.volume;
        logBuffer.commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
