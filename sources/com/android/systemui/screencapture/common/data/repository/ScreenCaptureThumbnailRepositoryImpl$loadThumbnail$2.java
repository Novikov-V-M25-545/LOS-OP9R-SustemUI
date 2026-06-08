package com.android.systemui.screencapture.common.data.repository;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $taskId;
    int label;
    final /* synthetic */ ScreenCaptureThumbnailRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$2(ScreenCaptureThumbnailRepositoryImpl screenCaptureThumbnailRepositoryImpl, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureThumbnailRepositoryImpl;
        this.$taskId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$2(this.this$0, this.$taskId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureThumbnailRepositoryImpl$loadThumbnail$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ScreenCaptureThumbnailRepositoryImpl screenCaptureThumbnailRepositoryImpl = this.this$0;
        int i = this.$taskId;
        screenCaptureThumbnailRepositoryImpl.activityManager.getClass();
        Object objCreateFailure = ActivityManagerWrapper.takeTaskThumbnail(i).thumbnail;
        if (objCreateFailure == null) {
            objCreateFailure = ActivityManagerWrapper.getTaskThumbnail(i).thumbnail;
        }
        if (objCreateFailure == null) {
            objCreateFailure = ResultKt.createFailure(new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(this.$taskId, "Could not get thumbnail for task ")));
        }
        return Result.m2648boximpl(objCreateFailure);
    }
}
