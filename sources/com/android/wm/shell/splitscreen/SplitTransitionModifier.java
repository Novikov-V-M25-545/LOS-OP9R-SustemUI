package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.util.Slog;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitTransitionModifier {

    /* JADX INFO: renamed from: com.android.wm.shell.splitscreen.SplitTransitionModifier$getChildrenForParent$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Predicate {
        public /* synthetic */ TransitionInfo.Change $parentChange;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            ActivityManager.RunningTaskInfo taskInfo;
            switch (this.$r8$classId) {
                case 0:
                    TransitionInfo.Change change = (TransitionInfo.Change) obj;
                    if (change.getTaskInfo() != null) {
                        ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
                        Integer numValueOf = taskInfo2 != null ? Integer.valueOf(taskInfo2.parentTaskId) : null;
                        ActivityManager.RunningTaskInfo taskInfo3 = this.$parentChange.getTaskInfo();
                        if (Intrinsics.areEqual(numValueOf, taskInfo3 != null ? Integer.valueOf(taskInfo3.taskId) : null)) {
                        }
                    }
                    break;
                default:
                    TransitionInfo.Change change2 = (TransitionInfo.Change) obj;
                    if (change2.getTaskInfo() == null || ((taskInfo = change2.getTaskInfo()) != null && taskInfo.parentTaskId == -1)) {
                        ActivityManager.RunningTaskInfo taskInfo4 = change2.getTaskInfo();
                        Integer numValueOf2 = taskInfo4 != null ? Integer.valueOf(taskInfo4.taskId) : null;
                        ActivityManager.RunningTaskInfo taskInfo5 = this.$parentChange.getTaskInfo();
                        if (!Intrinsics.areEqual(numValueOf2, taskInfo5 != null ? Integer.valueOf(taskInfo5.taskId) : null)) {
                        }
                    }
                    break;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.splitscreen.SplitTransitionModifier$getChildrenForParent$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Consumer {
        public /* synthetic */ List $childrenOfChange;
        public /* synthetic */ TransitionInfo.Change $parentChange;
        public /* synthetic */ boolean $setParent;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            if (this.$setParent) {
                ActivityManager.RunningTaskInfo taskInfo = this.$parentChange.getTaskInfo();
                change.setParent(taskInfo != null ? taskInfo.token : null);
            }
            this.$childrenOfChange.add(change);
        }
    }

    public static void addDimLayerToTransition(TransitionInfo transitionInfo, boolean z, StageTaskListener stageTaskListener, Rect rect, SurfaceControl.Transaction transaction) {
        WindowContainerToken container;
        int i = stageTaskListener.mRootTaskInfo.taskId;
        SurfaceControl surfaceControl = stageTaskListener.mDimLayer;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            Slog.w("SplitTransitionModifier", "addDimLayerToTransition but leash was released or not created");
            return;
        }
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                container = null;
                break;
            }
            TransitionInfo.Change change = (TransitionInfo.Change) it.next();
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && taskInfo.parentTaskId == i) {
                container = change.getContainer();
                break;
            }
        }
        if (container == null) {
            Slog.w("SplitTransitionModifier", "addDimLayerToTransition but no app layer found");
            return;
        }
        SurfaceControl surfaceControl2 = new SurfaceControl(surfaceControl, "addDimLayerToTransition");
        TransitionInfo.Change change2 = new TransitionInfo.Change((WindowContainerToken) null, surfaceControl2);
        change2.setParent(container);
        change2.setStartAbsBounds(rect);
        change2.setEndAbsBounds(rect);
        change2.setMode(z ? 3 : 4);
        change2.setFlags(33554432);
        transitionInfo.addChange(change2);
        TransitionInfo.Change change3 = transitionInfo.getChange(container);
        transaction.reparent(surfaceControl2, change3 != null ? change3.getLeash() : null);
        transaction.setLayer(surfaceControl2, Integer.MAX_VALUE);
        transaction.setPosition(surfaceControl2, 0.0f, 0.0f);
        transaction.setCrop(surfaceControl2, new Rect(0, 0, rect.width(), rect.height())).getClass();
    }

    public static TransitionInfo.Change getChangeForStageRoot(StageTaskListener stageTaskListener, Rect rect, int i, WindowContainerToken windowContainerToken) {
        TransitionInfo.Change change = new TransitionInfo.Change(stageTaskListener.mRootTaskInfo.token, stageTaskListener.mRootLeash);
        change.setTaskInfo(stageTaskListener.mRootTaskInfo);
        change.setParent(windowContainerToken);
        change.setMode(i);
        change.setStartAbsBounds(rect);
        change.setEndAbsBounds(rect);
        return change;
    }

    public static List getChildrenForParent(TransitionInfo transitionInfo, TransitionInfo.Change change, boolean z) {
        ArrayList arrayList = new ArrayList();
        Stream stream = transitionInfo.getChanges().stream();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$parentChange = change;
        VarHandle.storeStoreFence();
        Stream streamFilter = stream.filter(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$setParent = z;
        anonymousClass2.$parentChange = change;
        anonymousClass2.$childrenOfChange = arrayList;
        VarHandle.storeStoreFence();
        streamFilter.forEach(anonymousClass2);
        return arrayList;
    }
}
