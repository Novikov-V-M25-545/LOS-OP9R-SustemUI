package com.android.systemui.mediaprojection.taskswitcher.data.repository;

import android.app.ActivityManager;
import android.app.ITaskStackListener;
import android.app.TaskStackListener;
import android.util.Log;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ActivityTaskManagerTasksRepository$foregroundTask$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ActivityTaskManagerTasksRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityTaskManagerTasksRepository$foregroundTask$1(ActivityTaskManagerTasksRepository activityTaskManagerTasksRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = activityTaskManagerTasksRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ActivityTaskManagerTasksRepository$foregroundTask$1 activityTaskManagerTasksRepository$foregroundTask$1 = new ActivityTaskManagerTasksRepository$foregroundTask$1(this.this$0, continuation);
        activityTaskManagerTasksRepository$foregroundTask$1.L$0 = obj;
        return activityTaskManagerTasksRepository$foregroundTask$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ActivityTaskManagerTasksRepository$foregroundTask$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ITaskStackListener iTaskStackListener = new TaskStackListener() { // from class: com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository$foregroundTask$1$listener$1
                public final void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
                    Log.d("TasksRepository", "onTaskMovedToFront: " + runningTaskInfo);
                    Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(runningTaskInfo);
                    if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                        FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "TasksRepository", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                    }
                }
            };
            this.this$0.activityTaskManager.registerTaskStackListener(iTaskStackListener);
            ActivityTaskManagerTasksRepository activityTaskManagerTasksRepository = this.this$0;
            ActivityTaskManagerTasksRepository$foregroundTask$1$$ExternalSyntheticLambda0 activityTaskManagerTasksRepository$foregroundTask$1$$ExternalSyntheticLambda0 = new ActivityTaskManagerTasksRepository$foregroundTask$1$$ExternalSyntheticLambda0();
            activityTaskManagerTasksRepository$foregroundTask$1$$ExternalSyntheticLambda0.f$0 = activityTaskManagerTasksRepository;
            activityTaskManagerTasksRepository$foregroundTask$1$$ExternalSyntheticLambda0.f$1 = iTaskStackListener;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, activityTaskManagerTasksRepository$foregroundTask$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
