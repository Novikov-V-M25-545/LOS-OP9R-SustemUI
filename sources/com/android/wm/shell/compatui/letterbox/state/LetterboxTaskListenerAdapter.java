package com.android.wm.shell.compatui.letterbox.state;

import android.app.ActivityManager;
import android.app.AppCompatTaskInfo;
import android.app.TaskInfo;
import android.view.SurfaceControl;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.repository.MemoryRepositoryImpl;
import com.android.wm.shell.sysui.ShellInit;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxTaskListenerAdapter implements ShellTaskOrganizer.TaskVanishedListener, ShellTaskOrganizer.TaskAppearedListener, ShellTaskOrganizer.TaskInfoChangedListener {
    public final LetterboxTaskInfoRepository letterboxTaskInfoRepository;

    /* JADX INFO: renamed from: com.android.wm.shell.compatui.letterbox.state.LetterboxTaskListenerAdapter$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ShellTaskOrganizer $shellTaskOrganizer;
        public /* synthetic */ LetterboxTaskListenerAdapter this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ShellTaskOrganizer shellTaskOrganizer = this.$shellTaskOrganizer;
            LetterboxTaskListenerAdapter letterboxTaskListenerAdapter = this.this$0;
            synchronized (shellTaskOrganizer.mLock) {
                shellTaskOrganizer.mTaskAppearedListeners.add(letterboxTaskListenerAdapter);
            }
            this.$shellTaskOrganizer.addTaskVanishedListener(this.this$0);
            ShellTaskOrganizer shellTaskOrganizer2 = this.$shellTaskOrganizer;
            LetterboxTaskListenerAdapter letterboxTaskListenerAdapter2 = this.this$0;
            synchronized (shellTaskOrganizer2.mLock) {
                shellTaskOrganizer2.mTaskInfoChangedListeners.add(letterboxTaskListenerAdapter2);
            }
        }
    }

    public LetterboxTaskListenerAdapter(ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, LetterboxTaskInfoRepository letterboxTaskInfoRepository) {
        this.letterboxTaskInfoRepository = letterboxTaskInfoRepository;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$shellTaskOrganizer = shellTaskOrganizer;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, this);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public final void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        LetterboxTaskInfoRepositoryKt.updateTaskLeafState(this.letterboxTaskInfoRepository, runningTaskInfo, surfaceControl);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public final void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        AppCompatTaskInfo appCompatTaskInfo = ((TaskInfo) runningTaskInfo).appCompatTaskInfo;
        if (appCompatTaskInfo != null ? appCompatTaskInfo.isLeafTask() : false) {
            return;
        }
        int i = runningTaskInfo.taskId;
        this.letterboxTaskInfoRepository.$$delegate_0.memoryStore.remove(Integer.valueOf(i));
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int i = runningTaskInfo.taskId;
        MemoryRepositoryImpl memoryRepositoryImpl = this.letterboxTaskInfoRepository.$$delegate_0;
        memoryRepositoryImpl.memoryStore.remove(Integer.valueOf(i));
    }
}
