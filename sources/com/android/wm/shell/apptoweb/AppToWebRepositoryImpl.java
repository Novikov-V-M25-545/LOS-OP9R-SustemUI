package com.android.wm.shell.apptoweb;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.util.SparseArray;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppToWebRepositoryImpl implements ShellTaskOrganizer.TaskVanishedListener, AppToWebRepository {
    public SparseArray appToWebDataByTask;
    public AssistContentRequester assistContentRequester;
    public Context context;
    public AppToWebGenericLinksParser genericLinksParser;

    /* JADX INFO: renamed from: com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ShellTaskOrganizer $shellTaskOrganizer;
        public /* synthetic */ AppToWebRepositoryImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.$shellTaskOrganizer.addTaskVanishedListener(this.this$0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CapturedLink {
        public long timeStamp;
        public Uri uri;
        public boolean used;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CapturedLink)) {
                return false;
            }
            CapturedLink capturedLink = (CapturedLink) obj;
            return Intrinsics.areEqual(this.uri, capturedLink.uri) && this.timeStamp == capturedLink.timeStamp;
        }

        public final int hashCode() {
            return Long.hashCode(this.timeStamp) + (this.uri.hashCode() * 31);
        }

        public final String toString() {
            return "CapturedLink(uri=" + this.uri + ", timeStamp=" + this.timeStamp + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TaskAppToWebData {
        public CapturedLink capturedLink;
        public long educationRequestTimestamp;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TaskAppToWebData)) {
                return false;
            }
            TaskAppToWebData taskAppToWebData = (TaskAppToWebData) obj;
            return Intrinsics.areEqual(this.capturedLink, taskAppToWebData.capturedLink) && this.educationRequestTimestamp == taskAppToWebData.educationRequestTimestamp;
        }

        public final int hashCode() {
            CapturedLink capturedLink = this.capturedLink;
            return Long.hashCode(this.educationRequestTimestamp) + ((capturedLink == null ? 0 : capturedLink.hashCode()) * 31);
        }

        public final String toString() {
            return "TaskAppToWebData(capturedLink=" + this.capturedLink + ", educationRequestTimestamp=" + this.educationRequestTimestamp + ")";
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$getAppToWebIntent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08471 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C08471(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AppToWebRepositoryImpl.this.getAppToWebIntent(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$isBrowserSessionAvailable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08481 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C08481(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AppToWebRepositoryImpl.this.isBrowserSessionAvailable(null, this);
        }
    }

    public static void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "AppToWebRepository", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c5, code lost:
    
        if (r1 != null) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getAppToWebIntent(android.app.ActivityManager.RunningTaskInfo r7, boolean r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.apptoweb.AppToWebRepositoryImpl.getAppToWebIntent(android.app.ActivityManager$RunningTaskInfo, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Uri getGenericLink(ActivityManager.RunningTaskInfo runningTaskInfo) {
        logD("Updating generic link for task %d", Integer.valueOf(runningTaskInfo.taskId));
        ComponentName componentName = runningTaskInfo.baseActivity;
        if (componentName == null) {
            return null;
        }
        AppToWebGenericLinksParser appToWebGenericLinksParser = this.genericLinksParser;
        String str = (String) appToWebGenericLinksParser.genericLinksMap.get(componentName.getPackageName());
        if (str != null) {
            return Uri.parse(str);
        }
        return null;
    }

    public final TaskAppToWebData getOrCreateTaskData(int i) {
        TaskAppToWebData taskAppToWebData = (TaskAppToWebData) this.appToWebDataByTask.get(i);
        if (taskAppToWebData != null) {
            return taskAppToWebData;
        }
        TaskAppToWebData taskAppToWebData2 = new TaskAppToWebData();
        taskAppToWebData2.capturedLink = null;
        taskAppToWebData2.educationRequestTimestamp = 0L;
        this.appToWebDataByTask.set(i, taskAppToWebData2);
        return taskAppToWebData2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object isBrowserSessionAvailable(android.app.ActivityManager.RunningTaskInfo r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.wm.shell.apptoweb.AppToWebRepositoryImpl.C08481
            if (r0 == 0) goto L13
            r0 = r8
            com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$isBrowserSessionAvailable$1 r0 = (com.android.wm.shell.apptoweb.AppToWebRepositoryImpl.C08481) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$isBrowserSessionAvailable$1 r0 = new com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$isBrowserSessionAvailable$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r8 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r8
            r0.<init>(r8)
        L1a:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r6 = r0.L$0
            android.app.ActivityManager$RunningTaskInfo r6 = (android.app.ActivityManager.RunningTaskInfo) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto La0
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r8)
            int r8 = r7.taskId
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r8)
            java.lang.Object[] r8 = new java.lang.Object[]{r2}
            java.lang.String r2 = "Checking for valid browser session for task %d"
            logD(r2, r8)
            android.content.Context r8 = r6.context
            android.content.pm.PackageManager r8 = r8.getPackageManager()
            int r2 = r7.userId
            java.lang.String r8 = r8.getDefaultBrowserPackageNameAsUser(r2)
            if (r8 != 0) goto L5a
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L5a:
            int r8 = r7.taskId
            boolean r8 = r6.isCapturedLinkAvailable(r8)
            if (r8 != 0) goto Lba
            android.net.Uri r8 = r6.getGenericLink(r7)
            if (r8 == 0) goto L69
            goto Lba
        L69:
            com.android.wm.shell.apptoweb.AssistContentRequester r6 = r6.assistContentRequester
            int r7 = r7.taskId
            r0.L$0 = r3
            r0.label = r4
            kotlin.coroutines.SafeContinuation r8 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r0)
            r8.<init>(r0)
            com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$requestAssistContent$2$1 r0 = new com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$requestAssistContent$2$1
            r0.<init>()
            r0.$continuation = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.wm.shell.common.ShellExecutor r2 = r6.systemInteractionExecutor
            com.android.wm.shell.apptoweb.AssistContentRequester$requestAssistContent$1 r5 = new com.android.wm.shell.apptoweb.AssistContentRequester$requestAssistContent$1
            r5.<init>()
            r5.this$0 = r6
            r5.$callback = r0
            r5.$taskId = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.wm.shell.common.HandlerExecutor r2 = (com.android.wm.shell.common.HandlerExecutor) r2
            r2.execute(r5)
            java.lang.Object r8 = r8.getOrThrow()
            if (r8 != r1) goto La0
            return r1
        La0:
            android.app.assist.AssistContent r8 = (android.app.assist.AssistContent) r8
            if (r8 == 0) goto Lb1
            android.content.Intent r6 = com.android.wm.shell.apptoweb.AppToWebUtils.GenericBrowserIntent
            android.net.Uri r6 = r8.getSessionTransferUri()
            if (r6 != 0) goto Lb0
            android.net.Uri r6 = r8.getWebUri()
        Lb0:
            r3 = r6
        Lb1:
            if (r3 == 0) goto Lb4
            goto Lb5
        Lb4:
            r4 = 0
        Lb5:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r4)
            return r6
        Lba:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.apptoweb.AppToWebRepositoryImpl.isBrowserSessionAvailable(android.app.ActivityManager$RunningTaskInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public final boolean isCapturedLinkAvailable(int i) {
        if (getOrCreateTaskData(i).capturedLink == null) {
            return false;
        }
        return !r0.used;
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public final void onCapturedLinkUsed(int i) {
        CapturedLink capturedLink = getOrCreateTaskData(i).capturedLink;
        if (capturedLink != null) {
            capturedLink.used = true;
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        logD("Task %d is vanishing. Removing task data from repository", Integer.valueOf(runningTaskInfo.taskId));
        this.appToWebDataByTask.remove(runningTaskInfo.taskId);
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public final void setCapturedLink(int i, Uri uri, long j) {
        TaskAppToWebData orCreateTaskData = getOrCreateTaskData(i);
        CapturedLink capturedLink = orCreateTaskData.capturedLink;
        if (capturedLink == null || capturedLink.timeStamp != j) {
            CapturedLink capturedLink2 = new CapturedLink();
            capturedLink2.uri = uri;
            capturedLink2.timeStamp = j;
            VarHandle.storeStoreFence();
            orCreateTaskData.capturedLink = capturedLink2;
        }
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public final boolean updateAppToWebEducationRequestTimestamp(int i, long j) {
        TaskAppToWebData orCreateTaskData = getOrCreateTaskData(i);
        if (j == 0 || j == orCreateTaskData.educationRequestTimestamp) {
            return false;
        }
        logD("Updating education request timestamp with timestamp %d for task %d", Long.valueOf(j), Integer.valueOf(i));
        orCreateTaskData.educationRequestTimestamp = j;
        return true;
    }
}
