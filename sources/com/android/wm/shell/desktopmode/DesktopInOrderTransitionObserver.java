package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopInOrderTransitionObserver implements Transitions.TransitionObserver {
    public Optional desksTransitionObserver;
    public Optional desktopBackNavTransitionObserver;
    public Optional desktopImeHandler;
    public Optional desktopImmersiveController;
    public DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver;
    public Optional displayFocusResolver;
    public FocusTransitionObserver focusTransitionObserver;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver$onTransitionFinished$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Consumer {
        public /* synthetic */ boolean $aborted;
        public /* synthetic */ IBinder $transition;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ((DesktopImmersiveController) obj).onTransitionFinished(this.$transition, this.$aborted);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver$onTransitionMerged$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ IBinder $merged;
        public /* synthetic */ IBinder $playing;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    ((DesksTransitionObserver) obj).onTransitionMerged(this.$merged, this.$playing);
                    break;
                default:
                    ((DesktopImmersiveController) obj).onTransitionMerged(this.$merged, this.$playing);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver$onTransitionReady$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C08551 implements Consumer {
        public /* synthetic */ TransitionInfo $info;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ IBinder $transition;

        public /* synthetic */ C08551(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    ((DesksTransitionObserver) obj).onTransitionReady(this.$transition, this.$info);
                    break;
                case 1:
                    ((DesktopImeHandler) obj).onTransitionReady(this.$transition, this.$info);
                    break;
                default:
                    ((DesktopBackNavTransitionObserver) obj).onTransitionReady(this.$transition, this.$info);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver$onTransitionReady$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C08562 implements Consumer {
        public /* synthetic */ SurfaceControl.Transaction $finishT;
        public /* synthetic */ TransitionInfo $info;
        public /* synthetic */ SurfaceControl.Transaction $startT;
        public /* synthetic */ IBinder $transition;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ((DesktopImmersiveController) obj).onTransitionReady(this.$transition, this.$info, this.$startT, this.$finishT);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver$onTransitionReady$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements Consumer {
        public /* synthetic */ Object $info;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass5(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ActivityManager.RunningTaskInfo taskInfo;
            Object next;
            int iIntValue;
            switch (this.$r8$classId) {
                case 0:
                    DisplayFocusResolver displayFocusResolver = (DisplayFocusResolver) obj;
                    TransitionInfo transitionInfo = (TransitionInfo) this.$info;
                    int globallyFocusedDisplayId = displayFocusResolver.focusTransitionObserver.getGloballyFocusedDisplayId();
                    if (globallyFocusedDisplayId != -1) {
                        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                            if (change.getTaskInfo() != null && ((taskInfo = change.getTaskInfo()) == null || taskInfo.taskId != -1)) {
                                ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
                                if (taskInfo2 != null && taskInfo2.displayId == globallyFocusedDisplayId && TransitionUtil.isClosingMode(change.getMode())) {
                                    ActivityManager.RunningTaskInfo taskInfo3 = change.getTaskInfo();
                                    taskInfo3.getClass();
                                    displayFocusResolver.userId = taskInfo3.userId;
                                    Iterator it = transitionInfo.getChanges().iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            TransitionInfo.Change change2 = (TransitionInfo.Change) next;
                                            if (change2.getEndDisplayId() != globallyFocusedDisplayId || (change2.getFlags() & 1048576) == 0) {
                                            }
                                        } else {
                                            next = null;
                                        }
                                    }
                                    TransitionInfo.Change change3 = (TransitionInfo.Change) next;
                                    ActivityManager.RunningTaskInfo taskInfo4 = change3 != null ? change3.getTaskInfo() : null;
                                    if (taskInfo4 != null && taskInfo4.topActivityType != 1) {
                                        DesktopRepository profile = displayFocusResolver.desktopUserRepositories.getProfile(displayFocusResolver.userId);
                                        Iterator it2 = profile.getAllDeskIds().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                int iIntValue2 = ((Number) it2.next()).intValue();
                                                if (profile.isDeskActive(iIntValue2)) {
                                                    List expandedTasksIdsInDeskOrdered = profile.getExpandedTasksIdsInDeskOrdered(iIntValue2);
                                                    if (expandedTasksIdsInDeskOrdered.isEmpty()) {
                                                        continue;
                                                    } else if (profile.desktopData.getDisplayForDesk(iIntValue2) == globallyFocusedDisplayId) {
                                                        ProtoLog.e(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(globallyFocusedDisplayId, "Unexpected task found in ", ". This display is empty according to TransitionInfo but not empty inDesktopRepository"), new Object[0]);
                                                    } else {
                                                        iIntValue = ((Number) CollectionsKt.first(expandedTasksIdsInDeskOrdered)).intValue();
                                                    }
                                                }
                                            } else {
                                                iIntValue = -1;
                                            }
                                        }
                                        if (iIntValue != -1) {
                                            ProtoLog.e(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(globallyFocusedDisplayId, "Display ", " became empty. Moving focus to other display"), new Object[0]);
                                            Transitions transitions = displayFocusResolver.transitions;
                                            DisplayFocusResolver$handleFocusOnTaskCloseIfNeeded$1 displayFocusResolver$handleFocusOnTaskCloseIfNeeded$1 = new DisplayFocusResolver$handleFocusOnTaskCloseIfNeeded$1();
                                            displayFocusResolver$handleFocusOnTaskCloseIfNeeded$1.this$0 = displayFocusResolver;
                                            displayFocusResolver$handleFocusOnTaskCloseIfNeeded$1.$newFocusedTaskId = iIntValue;
                                            VarHandle.storeStoreFence();
                                            transitions.runOnIdle(displayFocusResolver$handleFocusOnTaskCloseIfNeeded$1);
                                        }
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    break;
                default:
                    ((DesksTransitionObserver) obj).onTransitionFinished((IBinder) this.$info);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver$onTransitionStarting$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C08571 implements Consumer {
        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ((DesktopImmersiveController) obj).getClass();
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionFinished(IBinder iBinder, boolean z) {
        Optional optional = this.desksTransitionObserver;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(1);
        anonymousClass5.$info = iBinder;
        VarHandle.storeStoreFence();
        optional.ifPresent(anonymousClass5);
        if (DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP.isTrue()) {
            Optional optional2 = this.desktopImmersiveController;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$transition = iBinder;
            anonymousClass2.$aborted = z;
            VarHandle.storeStoreFence();
            optional2.ifPresent(anonymousClass2);
        }
        this.desktopModeLoggerTransitionObserver.onTransitionFinished(iBinder, z);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
        Optional optional = this.desksTransitionObserver;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$merged = iBinder;
        anonymousClass1.$playing = iBinder2;
        VarHandle.storeStoreFence();
        optional.ifPresent(anonymousClass1);
        if (DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP.isTrue()) {
            Optional optional2 = this.desktopImmersiveController;
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
            anonymousClass12.$merged = iBinder;
            anonymousClass12.$playing = iBinder2;
            VarHandle.storeStoreFence();
            optional2.ifPresent(anonymousClass12);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        Optional optional = this.desksTransitionObserver;
        int i = 0;
        C08551 c08551 = new C08551(i);
        c08551.$transition = iBinder;
        c08551.$info = transitionInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(c08551);
        if (DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP.isTrue()) {
            Optional optional2 = this.desktopImmersiveController;
            C08562 c08562 = new C08562();
            c08562.$transition = iBinder;
            c08562.$info = transitionInfo;
            c08562.$startT = transaction;
            c08562.$finishT = transaction2;
            VarHandle.storeStoreFence();
            optional2.ifPresent(c08562);
        }
        this.focusTransitionObserver.updateFocusState(transitionInfo);
        Optional optional3 = this.desktopImeHandler;
        C08551 c085512 = new C08551(1);
        c085512.$transition = iBinder;
        c085512.$info = transitionInfo;
        VarHandle.storeStoreFence();
        optional3.ifPresent(c085512);
        Optional optional4 = this.desktopBackNavTransitionObserver;
        C08551 c085513 = new C08551(2);
        c085513.$transition = iBinder;
        c085513.$info = transitionInfo;
        VarHandle.storeStoreFence();
        optional4.ifPresent(c085513);
        this.desktopModeLoggerTransitionObserver.onTransitionReady(iBinder, transitionInfo, transaction, transaction2);
        Optional optional5 = this.displayFocusResolver;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(i);
        anonymousClass5.$info = transitionInfo;
        VarHandle.storeStoreFence();
        optional5.ifPresent(anonymousClass5);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionStarting(IBinder iBinder) {
        if (DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP.isTrue()) {
            Optional optional = this.desktopImmersiveController;
            C08571 c08571 = new C08571();
            VarHandle.storeStoreFence();
            optional.ifPresent(c08571);
        }
    }
}
