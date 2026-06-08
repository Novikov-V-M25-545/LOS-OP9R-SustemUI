package com.android.systemui.mediaprojection.taskswitcher.data.repository;

import android.app.IActivityTaskManager;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActivityTaskManagerTasksRepository {
    public final IActivityTaskManager activityTaskManager;
    public final CoroutineDispatcher backgroundDispatcher;
    public final ReadonlySharedFlow foregroundTask;

    /* JADX INFO: renamed from: com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository$findRunningTaskFromWindowContainerToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ActivityTaskManagerTasksRepository.this.findRunningTaskFromWindowContainerToken(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository$getRunningTasks$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07151 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C07151(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ActivityTaskManagerTasksRepository.this.getRunningTasks(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository$getRunningTasks$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ActivityTaskManagerTasksRepository.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ActivityTaskManagerTasksRepository.this.activityTaskManager.getTasks(Integer.MAX_VALUE, false, false, -1);
        }
    }

    public ActivityTaskManagerTasksRepository(IActivityTaskManager iActivityTaskManager, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.activityTaskManager = iActivityTaskManager;
        this.backgroundDispatcher = coroutineDispatcher;
        this.foregroundTask = FlowKt.shareIn(FlowConflatedKt.conflatedCallbackFlow(new ActivityTaskManagerTasksRepository$foregroundTask$1(this, null)), coroutineScope, SharingStarted.Companion.Lazily, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object findRunningTaskFromWindowContainerToken(android.os.IBinder r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository$findRunningTaskFromWindowContainerToken$1 r0 = (com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository$findRunningTaskFromWindowContainerToken$1 r0 = new com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository$findRunningTaskFromWindowContainerToken$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r4 = r0.L$0
            r5 = r4
            android.os.IBinder r5 = (android.os.IBinder) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L42
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.getRunningTasks(r0)
            if (r6 != r1) goto L42
            return r1
        L42:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r4 = r6.iterator()
        L48:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L62
            java.lang.Object r6 = r4.next()
            r0 = r6
            android.app.ActivityManager$RunningTaskInfo r0 = (android.app.ActivityManager.RunningTaskInfo) r0
            android.window.WindowContainerToken r0 = r0.token
            android.os.IBinder r0 = r0.asBinder()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L48
            return r6
        L62:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository.findRunningTaskFromWindowContainerToken(android.os.IBinder, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getRunningTasks(kotlin.coroutines.jvm.internal.ContinuationImpl r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository.C07151
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository$getRunningTasks$1 r0 = (com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository.C07151) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository$getRunningTasks$1 r0 = new com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository$getRunningTasks$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r5)
            return r5
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository$getRunningTasks$2 r5 = new com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository$getRunningTasks$2
            r2 = 0
            r5.<init>(r2)
            r0.label = r3
            kotlinx.coroutines.CoroutineDispatcher r4 = r4.backgroundDispatcher
            java.lang.Object r4 = kotlinx.coroutines.BuildersKt.withContext(r4, r5, r0)
            if (r4 != r1) goto L43
            return r1
        L43:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository.getRunningTasks(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
