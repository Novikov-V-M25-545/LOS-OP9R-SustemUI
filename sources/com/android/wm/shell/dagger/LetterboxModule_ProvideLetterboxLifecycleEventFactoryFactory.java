package com.android.wm.shell.dagger;

import com.android.wm.shell.compatui.letterbox.config.LetterboxDependenciesHelper;
import com.android.wm.shell.compatui.letterbox.lifecycle.ActivityLetterboxLifecycleEventFactory;
import com.android.wm.shell.compatui.letterbox.lifecycle.MultiLetterboxLifecycleEventFactory;
import com.android.wm.shell.compatui.letterbox.lifecycle.SkipLetterboxLifecycleEventFactory;
import com.android.wm.shell.compatui.letterbox.lifecycle.TaskIdResolver;
import com.android.wm.shell.compatui.letterbox.lifecycle.TaskInfoLetterboxLifecycleEventFactory;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoRepository;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LetterboxModule_ProvideLetterboxLifecycleEventFactoryFactory implements Provider {
    public static MultiLetterboxLifecycleEventFactory provideLetterboxLifecycleEventFactory(SkipLetterboxLifecycleEventFactory skipLetterboxLifecycleEventFactory, LetterboxTaskInfoRepository letterboxTaskInfoRepository, LetterboxDependenciesHelper letterboxDependenciesHelper, TaskIdResolver taskIdResolver) {
        ActivityLetterboxLifecycleEventFactory activityLetterboxLifecycleEventFactory = new ActivityLetterboxLifecycleEventFactory();
        activityLetterboxLifecycleEventFactory.taskRepository = letterboxTaskInfoRepository;
        activityLetterboxLifecycleEventFactory.letterboxDependenciesHelper = letterboxDependenciesHelper;
        VarHandle.storeStoreFence();
        TaskInfoLetterboxLifecycleEventFactory taskInfoLetterboxLifecycleEventFactory = new TaskInfoLetterboxLifecycleEventFactory();
        taskInfoLetterboxLifecycleEventFactory.letterboxDependenciesHelper = letterboxDependenciesHelper;
        taskInfoLetterboxLifecycleEventFactory.letterboxTaskInfoRepository = letterboxTaskInfoRepository;
        taskInfoLetterboxLifecycleEventFactory.taskIdResolver = taskIdResolver;
        VarHandle.storeStoreFence();
        List listOf = List.of(skipLetterboxLifecycleEventFactory, activityLetterboxLifecycleEventFactory, taskInfoLetterboxLifecycleEventFactory);
        MultiLetterboxLifecycleEventFactory multiLetterboxLifecycleEventFactory = new MultiLetterboxLifecycleEventFactory();
        multiLetterboxLifecycleEventFactory.candidates = listOf;
        VarHandle.storeStoreFence();
        return multiLetterboxLifecycleEventFactory;
    }
}
