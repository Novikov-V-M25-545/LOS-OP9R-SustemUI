package com.android.systemui.mediaprojection.appselector;

import android.os.UserHandle;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import com.android.systemui.mediaprojection.appselector.data.RecentTaskListProvider;
import com.android.systemui.mediaprojection.appselector.data.ShellRecentTaskListProvider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaProjectionAppSelectorController$init$1 extends SuspendLambda implements Function2 {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MediaProjectionAppSelectorController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaProjectionAppSelectorController$init$1(MediaProjectionAppSelectorController mediaProjectionAppSelectorController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaProjectionAppSelectorController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaProjectionAppSelectorController$init$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaProjectionAppSelectorController$init$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RecentTaskListProvider recentTaskListProvider = this.this$0.recentTaskListProvider;
            this.label = 1;
            obj = ((ShellRecentTaskListProvider) recentTaskListProvider).loadRecentTasks(this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$1;
            ResultKt.throwOnFailure(obj);
            ((MediaProjectionAppSelectorActivity) this.this$0.view).bind(list);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        MediaProjectionAppSelectorController mediaProjectionAppSelectorController = this.this$0;
        mediaProjectionAppSelectorController.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (List) obj) {
            if (mediaProjectionAppSelectorController.devicePolicyResolver.isScreenCaptureAllowed(UserHandle.of(((RecentTask) obj2).userId), mediaProjectionAppSelectorController.hostUserHandle)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            if (!Intrinsics.areEqual(((RecentTask) obj3).topActivityComponent, mediaProjectionAppSelectorController.appSelectorComponentName)) {
                arrayList2.add(obj3);
            }
        }
        MediaProjectionAppSelectorController$sortedTasks$$inlined$sortedBy$1 mediaProjectionAppSelectorController$sortedTasks$$inlined$sortedBy$1 = new MediaProjectionAppSelectorController$sortedTasks$$inlined$sortedBy$1();
        mediaProjectionAppSelectorController$sortedTasks$$inlined$sortedBy$1.this$0 = mediaProjectionAppSelectorController;
        VarHandle.storeStoreFence();
        List listSortedWith = CollectionsKt.sortedWith(arrayList2, mediaProjectionAppSelectorController$sortedTasks$$inlined$sortedBy$1);
        MediaProjectionAppSelectorController mediaProjectionAppSelectorController2 = this.this$0;
        this.L$0 = null;
        this.L$1 = listSortedWith;
        this.label = 2;
        mediaProjectionAppSelectorController2.getClass();
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(this, new MediaProjectionAppSelectorController$refreshForegroundTaskThumbnails$2(listSortedWith, mediaProjectionAppSelectorController2, null));
        if (objCoroutineScope != CoroutineSingletons.COROUTINE_SUSPENDED) {
            objCoroutineScope = unit;
        }
        if (objCoroutineScope != coroutineSingletons) {
            list = listSortedWith;
            ((MediaProjectionAppSelectorActivity) this.this$0.view).bind(list);
            return unit;
        }
        return coroutineSingletons;
    }
}
