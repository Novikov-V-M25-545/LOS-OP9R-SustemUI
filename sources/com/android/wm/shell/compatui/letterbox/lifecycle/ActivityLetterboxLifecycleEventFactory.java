package com.android.wm.shell.compatui.letterbox.lifecycle;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.ActivityTransitionInfo;
import android.window.AppCompatTransitionInfo;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.compatui.letterbox.config.LetterboxDependenciesHelper;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoRepository;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActivityLetterboxLifecycleEventFactory implements LetterboxLifecycleEventFactory {
    public LetterboxDependenciesHelper letterboxDependenciesHelper;
    public LetterboxTaskInfoRepository taskRepository;

    @Override // com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory
    public final boolean canHandle(TransitionInfo.Change change) {
        return change.getActivityTransitionInfo() != null;
    }

    @Override // com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory
    public final LetterboxLifecycleEvent createLifecycleEvent(TransitionInfo.Change change) {
        AppCompatTransitionInfo appCompatTransitionInfo;
        ActivityTransitionInfo activityTransitionInfo = change.getActivityTransitionInfo();
        Rect endAbsBounds = change.getEndAbsBounds();
        Rect rect = null;
        Rect letterboxBounds = (activityTransitionInfo == null || (appCompatTransitionInfo = activityTransitionInfo.getAppCompatTransitionInfo()) == null) ? null : appCompatTransitionInfo.getLetterboxBounds();
        int taskId = activityTransitionInfo != null ? activityTransitionInfo.getTaskId() : -1;
        LetterboxTaskInfoState letterboxTaskInfoStateFind = this.taskRepository.find(taskId);
        if (letterboxTaskInfoStateFind == null) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, SubMenuBuilder$$ExternalSyntheticOutline0.m(taskId, "ActivityLetterboxLifecycleEventFactory: Task not found for taskId: "), new Object[0]);
            return null;
        }
        if (Intrinsics.areEqual(letterboxBounds, endAbsBounds)) {
            letterboxBounds = null;
        }
        Rect rect2 = new Rect(endAbsBounds);
        rect2.offset(-endAbsBounds.left, -endAbsBounds.top);
        if (letterboxBounds != null) {
            rect = new Rect(letterboxBounds);
            rect.offset(-endAbsBounds.left, -endAbsBounds.top);
        }
        Rect rect3 = rect;
        LetterboxLifecycleEventType letterboxLifecycleEventType = TransitionUtil.isClosingType(change.getMode()) ? LetterboxLifecycleEventType.CLOSE : TransitionUtil.isOpeningType(change.getMode()) ? LetterboxLifecycleEventType.OPEN : LetterboxLifecycleEventType.NONE;
        SurfaceControl surfaceControl = letterboxTaskInfoStateFind.containerLeash;
        WindowContainerToken windowContainerToken = letterboxTaskInfoStateFind.containerToken;
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        return new LetterboxLifecycleEvent(letterboxLifecycleEventType, taskId, -1, rect2, rect3, windowContainerToken, surfaceControl, false, taskInfo != null ? taskInfo.isTopActivityTransparent : false, this.letterboxDependenciesHelper.shouldSupportInputSurface(change));
    }
}
