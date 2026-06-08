package com.android.systemui.screenrecord.service;

import com.android.systemui.screenrecord.ScreenMediaRecorder;
import com.android.systemui.screenrecord.service.ScreenRecordingService;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenRecordingService$saveRecording$savedRecording$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScreenRecordingService.RecordingContext $this_saveRecording;
    int label;
    final /* synthetic */ ScreenRecordingService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordingService$saveRecording$savedRecording$1(ScreenRecordingService.RecordingContext recordingContext, ScreenRecordingService screenRecordingService, Continuation continuation) {
        super(2, continuation);
        this.$this_saveRecording = recordingContext;
        this.this$0 = screenRecordingService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenRecordingService$saveRecording$savedRecording$1(this.$this_saveRecording, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenRecordingService$saveRecording$savedRecording$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ScreenMediaRecorder.SavedRecording savedRecordingSave = this.$this_saveRecording.recorder.save();
        IScreenRecordingServiceCallback iScreenRecordingServiceCallback = this.this$0.callback;
        if (iScreenRecordingServiceCallback != null) {
            iScreenRecordingServiceCallback.onRecordingSaved(savedRecordingSave.mUri, savedRecordingSave.mThumbnailIcon);
        }
        return savedRecordingSave;
    }
}
