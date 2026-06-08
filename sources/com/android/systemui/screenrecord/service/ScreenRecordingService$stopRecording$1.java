package com.android.systemui.screenrecord.service;

import com.android.systemui.screenrecord.service.ScreenRecordingService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenRecordingService$stopRecording$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScreenRecordingService.RecordingContext $this_stopRecording;
    int label;
    final /* synthetic */ ScreenRecordingService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordingService$stopRecording$1(ScreenRecordingService.RecordingContext recordingContext, ScreenRecordingService screenRecordingService, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenRecordingService;
        this.$this_stopRecording = recordingContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenRecordingService$stopRecording$1(this.$this_stopRecording, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenRecordingService$stopRecording$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ScreenRecordingService screenRecordingService = this.this$0;
            ScreenRecordingService.RecordingContext recordingContext = this.$this_stopRecording;
            this.label = 1;
            if (ScreenRecordingService.access$saveRecording(screenRecordingService, recordingContext, this) == coroutineSingletons) {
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
