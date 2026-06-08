package com.android.wm.shell.dagger;

import com.android.wm.shell.taskview.TaskViewRepository;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideTaskViewRepositoryFactory implements Provider {
    public static TaskViewRepository provideTaskViewRepository() {
        TaskViewRepository taskViewRepository = new TaskViewRepository();
        taskViewRepository.mTaskViews = new ArrayList();
        VarHandle.storeStoreFence();
        return taskViewRepository;
    }
}
