package com.android.wm.shell.compatui.letterbox.lifecycle;

import android.app.ActivityManager;
import android.app.AppCompatTaskInfo;
import android.app.TaskInfo;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import com.android.wm.shell.compatui.letterbox.config.LetterboxDependenciesHelper;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoRepository;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoRepositoryKt;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoState;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskInfoLetterboxLifecycleEventFactory implements LetterboxLifecycleEventFactory {
    public LetterboxDependenciesHelper letterboxDependenciesHelper;
    public LetterboxTaskInfoRepository letterboxTaskInfoRepository;
    public TaskIdResolver taskIdResolver;

    @Override // com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory
    public final boolean canHandle(TransitionInfo.Change change) {
        return change.getTaskInfo() != null;
    }

    @Override // com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory
    public final LetterboxLifecycleEvent createLifecycleEvent(TransitionInfo.Change change) {
        Rect rect;
        AppCompatTaskInfo appCompatTaskInfo;
        LetterboxTaskInfoRepository letterboxTaskInfoRepository = this.letterboxTaskInfoRepository;
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo != null) {
            AppCompatTaskInfo appCompatTaskInfo2 = taskInfo.appCompatTaskInfo;
            boolean zIsTopActivityLetterboxed = appCompatTaskInfo2 != null ? appCompatTaskInfo2.isTopActivityLetterboxed() : false;
            Rect endAbsBounds = change.getEndAbsBounds();
            Rect rect2 = new Rect(endAbsBounds);
            rect2.offset(-endAbsBounds.left, -endAbsBounds.top);
            Rect rect3 = (!zIsTopActivityLetterboxed || (appCompatTaskInfo = taskInfo.appCompatTaskInfo) == null) ? null : appCompatTaskInfo.topActivityLetterboxBounds;
            if (rect3 != null) {
                Rect rect4 = new Rect(rect3);
                rect4.offset(-endAbsBounds.left, -endAbsBounds.top);
                rect = rect4;
            } else {
                rect = null;
            }
            boolean zShouldSupportInputSurface = this.letterboxDependenciesHelper.shouldSupportInputSurface(change);
            LetterboxTaskInfoRepositoryKt.updateTaskLeafState(letterboxTaskInfoRepository, taskInfo, change.getLeash());
            TaskIdResolver taskIdResolver = this.taskIdResolver;
            taskIdResolver.getClass();
            int i = ((TaskInfo) taskInfo).taskId;
            LetterboxTaskInfoRepository letterboxTaskInfoRepository2 = taskIdResolver.letterboxTaskInfoRepository;
            if (letterboxTaskInfoRepository2.find(i) == null && TaskInfoKt.isMultiWindow(taskInfo)) {
                Set setEntrySet = letterboxTaskInfoRepository2.$$delegate_0.memoryStore.entrySet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : setEntrySet) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    ((Integer) key).getClass();
                    if (((LetterboxTaskInfoState) value).parentTaskId == i) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    arrayList2.add(((Map.Entry) obj2).getValue());
                }
                if (!arrayList2.isEmpty()) {
                    i = ((LetterboxTaskInfoState) CollectionsKt.first((List) arrayList2)).taskId;
                }
            }
            int i3 = i;
            LetterboxTaskInfoState letterboxTaskInfoStateFind = letterboxTaskInfoRepository.find(i3);
            if (letterboxTaskInfoStateFind != null) {
                LetterboxLifecycleEventType letterboxLifecycleEventType = TransitionUtil.isClosingType(change.getMode()) ? LetterboxLifecycleEventType.CLOSE : TransitionUtil.isOpeningType(change.getMode()) ? LetterboxLifecycleEventType.OPEN : LetterboxLifecycleEventType.NONE;
                int i4 = taskInfo.displayId;
                WindowContainerToken windowContainerToken = letterboxTaskInfoStateFind.containerToken;
                SurfaceControl surfaceControl = letterboxTaskInfoStateFind.containerLeash;
                boolean z = taskInfo.isAppBubble;
                ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
                return new LetterboxLifecycleEvent(letterboxLifecycleEventType, i3, i4, rect2, rect, windowContainerToken, surfaceControl, z, taskInfo2 != null ? taskInfo2.isTopActivityTransparent : false, zShouldSupportInputSurface);
            }
        }
        return null;
    }
}
