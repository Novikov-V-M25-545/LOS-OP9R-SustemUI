package com.android.wm.shell.compatui.letterbox.state;

import android.app.ActivityManager;
import android.app.AppCompatTaskInfo;
import android.app.TaskInfo;
import android.content.res.Configuration;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import com.android.wm.shell.repository.MemoryRepositoryImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LetterboxTaskInfoRepositoryKt {
    public static final void updateTaskLeafState(LetterboxTaskInfoRepository letterboxTaskInfoRepository, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        AppCompatTaskInfo appCompatTaskInfo = ((TaskInfo) runningTaskInfo).appCompatTaskInfo;
        if (!(appCompatTaskInfo != null ? appCompatTaskInfo.isLeafTask() : false)) {
            int i = runningTaskInfo.taskId;
            letterboxTaskInfoRepository.$$delegate_0.memoryStore.remove(Integer.valueOf(i));
            return;
        }
        int i2 = runningTaskInfo.taskId;
        WindowContainerToken windowContainerToken = runningTaskInfo.token;
        int i3 = runningTaskInfo.parentTaskId;
        Configuration configuration = runningTaskInfo.configuration;
        LetterboxTaskInfoState letterboxTaskInfoState = new LetterboxTaskInfoState();
        letterboxTaskInfoState.containerToken = windowContainerToken;
        letterboxTaskInfoState.containerLeash = surfaceControl;
        letterboxTaskInfoState.taskId = i2;
        letterboxTaskInfoState.parentTaskId = i3;
        letterboxTaskInfoState.configuration = configuration;
        VarHandle.storeStoreFence();
        MemoryRepositoryImpl memoryRepositoryImpl = letterboxTaskInfoRepository.$$delegate_0;
        Integer numValueOf = Integer.valueOf(i2);
        memoryRepositoryImpl.memoryStore.get(numValueOf);
        memoryRepositoryImpl.memoryStore.put(numValueOf, letterboxTaskInfoState);
    }
}
