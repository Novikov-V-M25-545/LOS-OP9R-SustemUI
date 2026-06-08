package com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel;

import com.android.systemui.mediaprojection.taskswitcher.domain.interactor.TaskSwitchInteractor;
import java.lang.invoke.VarHandle;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskSwitcherNotificationViewModel {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long NOTIFICATION_MAX_SHOW_DURATION;
    public final CoroutineDispatcher backgroundDispatcher;
    public final TaskSwitchInteractor interactor;
    public final ChannelFlowTransformLatest uiState;

    static {
        int i = Duration.$r8$clinit;
        NOTIFICATION_MAX_SHOW_DURATION = DurationKt.toDuration(5, DurationUnit.SECONDS);
    }

    public TaskSwitcherNotificationViewModel(TaskSwitchInteractor taskSwitchInteractor, CoroutineDispatcher coroutineDispatcher) {
        this.interactor = taskSwitchInteractor;
        this.backgroundDispatcher = coroutineDispatcher;
        ChannelFlowTransformLatest channelFlowTransformLatest = taskSwitchInteractor.taskSwitchChanges;
        TaskSwitcherNotificationViewModel$special$$inlined$map$1 taskSwitcherNotificationViewModel$special$$inlined$map$1 = new TaskSwitcherNotificationViewModel$special$$inlined$map$1();
        taskSwitcherNotificationViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatest;
        VarHandle.storeStoreFence();
        this.uiState = FlowKt.transformLatest(taskSwitcherNotificationViewModel$special$$inlined$map$1, new TaskSwitcherNotificationViewModel$uiState$2(3, null));
    }
}
