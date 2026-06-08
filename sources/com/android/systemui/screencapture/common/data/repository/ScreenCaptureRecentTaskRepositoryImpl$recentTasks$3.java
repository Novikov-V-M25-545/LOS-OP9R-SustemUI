package com.android.systemui.screencapture.common.data.repository;

import com.android.systemui.mediaprojection.appselector.data.RecentTaskListProvider;
import com.android.systemui.mediaprojection.appselector.data.ShellRecentTaskListProvider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenCaptureRecentTaskRepositoryImpl$recentTasks$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ RecentTaskListProvider $recentTaskListProvider;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureRecentTaskRepositoryImpl$recentTasks$3(RecentTaskListProvider recentTaskListProvider, Continuation continuation) {
        super(2, continuation);
        this.$recentTaskListProvider = recentTaskListProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenCaptureRecentTaskRepositoryImpl$recentTasks$3(this.$recentTaskListProvider, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureRecentTaskRepositoryImpl$recentTasks$3) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        RecentTaskListProvider recentTaskListProvider = this.$recentTaskListProvider;
        this.label = 1;
        Object objLoadRecentTasks = ((ShellRecentTaskListProvider) recentTaskListProvider).loadRecentTasks(this);
        return objLoadRecentTasks == coroutineSingletons ? coroutineSingletons : objLoadRecentTasks;
    }
}
