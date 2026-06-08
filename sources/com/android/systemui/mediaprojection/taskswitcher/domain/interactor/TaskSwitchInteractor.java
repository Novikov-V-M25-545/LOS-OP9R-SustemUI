package com.android.systemui.mediaprojection.taskswitcher.domain.interactor;

import com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository;
import com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskSwitchInteractor {
    public final MediaProjectionManagerRepository mediaProjectionRepository;
    public final ChannelFlowTransformLatest taskSwitchChanges;
    public final ActivityTaskManagerTasksRepository tasksRepository;

    public TaskSwitchInteractor(MediaProjectionManagerRepository mediaProjectionManagerRepository, ActivityTaskManagerTasksRepository activityTaskManagerTasksRepository) {
        this.mediaProjectionRepository = mediaProjectionManagerRepository;
        this.tasksRepository = activityTaskManagerTasksRepository;
        this.taskSwitchChanges = FlowKt.transformLatest(mediaProjectionManagerRepository.mediaProjectionState, new TaskSwitchInteractor$special$$inlined$flatMapLatest$1(null, this));
    }
}
