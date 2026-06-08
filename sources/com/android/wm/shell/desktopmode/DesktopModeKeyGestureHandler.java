package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import android.os.IBinder;
import android.os.Parcelable;
import android.window.DesktopExperienceFlags;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.desktopmode.data.Desk;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeKeyGestureHandler implements InputManager.KeyGestureEventHandler {
    public Optional desktopModeWindowDecorViewModel;
    public DesktopState desktopState;
    public Optional desktopTasksController;
    public DesktopUserRepositories desktopUserRepositories;
    public DisplayController displayController;
    public FocusTransitionObserver focusTransitionObserver;
    public ShellExecutor mainExecutor;
    public ShellTaskOrganizer shellTaskOrganizer;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler$handleKeyGestureEvent$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DesktopModeKeyGestureHandler this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int globallyFocusedDisplayId;
            int globallyFocusedDisplayId2;
            int i = 0;
            numValueOf = null;
            Integer numValueOf = null;
            switch (this.$r8$classId) {
                case 0:
                    DesktopTasksController desktopTasksController = (DesktopTasksController) this.this$0.desktopTasksController.get();
                    int globallyFocusedDisplayId3 = this.this$0.focusTransitionObserver.getGloballyFocusedDisplayId();
                    int i2 = this.this$0.desktopUserRepositories.getCurrent().userId;
                    DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.KEYBOARD_SHORTCUT_ENTER;
                    FocusTransitionObserver focusTransitionObserver = desktopTasksController.focusTransitionObserver;
                    if (DesktopExperienceFlags.ENABLE_KEYBOARD_SHORTCUTS_TO_SWITCH_DESKS.isTrue() && DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                        if (globallyFocusedDisplayId3 != -1) {
                            globallyFocusedDisplayId = globallyFocusedDisplayId3;
                        } else if (focusTransitionObserver.getGloballyFocusedDisplayId() == -1) {
                            DesktopTasksController.logW$3("activatePreviousDesk no valid display found", new Object[0]);
                        } else {
                            globallyFocusedDisplayId = focusTransitionObserver.getGloballyFocusedDisplayId();
                        }
                        DesktopRepository profile = desktopTasksController.userRepositories.getProfile(i2);
                        Integer activeDeskId = profile.getActiveDeskId(globallyFocusedDisplayId);
                        if (activeDeskId != null) {
                            int iIntValue = activeDeskId.intValue();
                            DesktopRepository.MultiDesktopData multiDesktopData = profile.desktopData;
                            List orderedDesks = multiDesktopData.getOrderedDesks(multiDesktopData.getDisplayForDesk(iIntValue));
                            Iterator it = orderedDesks.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((Desk) it.next()).deskId == iIntValue) {
                                        i = i;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                            Integer numValueOf2 = i > 0 ? Integer.valueOf(((Desk) orderedDesks.get(i - 1)).deskId) : null;
                            if (numValueOf2 != null) {
                                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                                Function1 function1AddDeskActivationChanges$default = DesktopTasksController.addDeskActivationChanges$default(desktopTasksController, numValueOf2.intValue(), windowContainerTransaction, null, i2, 0, desktopModeEventLogger$Companion$EnterReason, false, 364);
                                DesktopTasksController.logV$4("activatePreviousDesk from deskId=%d to deskId=%d", activeDeskId, numValueOf2);
                                DeskSwitchTransitionHandler deskSwitchTransitionHandler = desktopTasksController.deskSwitchTransitionHandler;
                                int iIntValue2 = activeDeskId.intValue();
                                int iIntValue3 = numValueOf2.intValue();
                                IBinder iBinderStartTransition = deskSwitchTransitionHandler.transitions.startTransition(1114, windowContainerTransaction, deskSwitchTransitionHandler);
                                deskSwitchTransitionHandler.pendingTransitions.put(iBinderStartTransition, new DeskSwitchTransitionHandler.PendingSwitch(globallyFocusedDisplayId3, i2, iIntValue2, iIntValue3));
                                iBinderStartTransition.getClass();
                                function1AddDeskActivationChanges$default.invoke(iBinderStartTransition);
                            } else {
                                DesktopTasksController.logV$4("activatePreviousDesk no previous desk before deskId=%d in display=%d", activeDeskId, Integer.valueOf(globallyFocusedDisplayId));
                            }
                        } else {
                            DesktopTasksController.logV$4("activatePreviousDesk no active desk in display=%d", Integer.valueOf(globallyFocusedDisplayId));
                        }
                        break;
                    }
                    break;
                case 1:
                    DesktopTasksController desktopTasksController2 = (DesktopTasksController) this.this$0.desktopTasksController.get();
                    int globallyFocusedDisplayId4 = this.this$0.focusTransitionObserver.getGloballyFocusedDisplayId();
                    int i3 = this.this$0.desktopUserRepositories.getCurrent().userId;
                    DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason2 = DesktopModeEventLogger$Companion$EnterReason.KEYBOARD_SHORTCUT_ENTER;
                    FocusTransitionObserver focusTransitionObserver2 = desktopTasksController2.focusTransitionObserver;
                    if (DesktopExperienceFlags.ENABLE_KEYBOARD_SHORTCUTS_TO_SWITCH_DESKS.isTrue() && DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                        if (globallyFocusedDisplayId4 != -1) {
                            globallyFocusedDisplayId2 = globallyFocusedDisplayId4;
                        } else if (focusTransitionObserver2.getGloballyFocusedDisplayId() == -1) {
                            DesktopTasksController.logW$3("activateNextDesk no valid display found", new Object[0]);
                        } else {
                            globallyFocusedDisplayId2 = focusTransitionObserver2.getGloballyFocusedDisplayId();
                        }
                        DesktopRepository profile2 = desktopTasksController2.userRepositories.getProfile(i3);
                        Integer activeDeskId2 = profile2.getActiveDeskId(globallyFocusedDisplayId2);
                        if (activeDeskId2 != null) {
                            int iIntValue4 = activeDeskId2.intValue();
                            DesktopRepository.MultiDesktopData multiDesktopData2 = profile2.desktopData;
                            List orderedDesks2 = multiDesktopData2.getOrderedDesks(multiDesktopData2.getDisplayForDesk(iIntValue4));
                            Iterator it2 = orderedDesks2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((Desk) it2.next()).deskId == iIntValue4) {
                                        i = i;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                            if (i >= 0 && i < orderedDesks2.size() - 1) {
                                numValueOf = Integer.valueOf(((Desk) orderedDesks2.get(i + 1)).deskId);
                            }
                            if (numValueOf != null) {
                                WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
                                Function1 function1AddDeskActivationChanges$default2 = DesktopTasksController.addDeskActivationChanges$default(desktopTasksController2, numValueOf.intValue(), windowContainerTransaction2, null, i3, 0, desktopModeEventLogger$Companion$EnterReason2, false, 364);
                                DesktopTasksController.logV$4("activateNextDesk from deskId=%d to deskId=%d", activeDeskId2, numValueOf);
                                DeskSwitchTransitionHandler deskSwitchTransitionHandler2 = desktopTasksController2.deskSwitchTransitionHandler;
                                int iIntValue5 = activeDeskId2.intValue();
                                int iIntValue6 = numValueOf.intValue();
                                IBinder iBinderStartTransition2 = deskSwitchTransitionHandler2.transitions.startTransition(1114, windowContainerTransaction2, deskSwitchTransitionHandler2);
                                deskSwitchTransitionHandler2.pendingTransitions.put(iBinderStartTransition2, new DeskSwitchTransitionHandler.PendingSwitch(globallyFocusedDisplayId4, i3, iIntValue5, iIntValue6));
                                iBinderStartTransition2.getClass();
                                function1AddDeskActivationChanges$default2.invoke(iBinderStartTransition2);
                            } else {
                                DesktopTasksController.logV$4("activateNextDesk no next desk before deskId=%d in display=%d", activeDeskId2, Integer.valueOf(globallyFocusedDisplayId2));
                            }
                        } else {
                            DesktopTasksController.logV$4("activateNextDesk no active desk in display=%d", Integer.valueOf(globallyFocusedDisplayId2));
                        }
                        break;
                    }
                    break;
                default:
                    DesktopTasksController desktopTasksController3 = (DesktopTasksController) this.this$0.desktopTasksController.get();
                    int globallyFocusedDisplayId5 = this.this$0.focusTransitionObserver.getGloballyFocusedDisplayId();
                    int i4 = this.this$0.desktopUserRepositories.getCurrent().userId;
                    Parcelable.Creator creator = DesktopModeTransitionSource.CREATOR;
                    ActivityManager.RunningTaskInfo focusedDesktopTask = desktopTasksController3.getFocusedDesktopTask(globallyFocusedDisplayId5, i4);
                    if (focusedDesktopTask != null) {
                        DesktopModeTransitionSource desktopModeTransitionSource = DesktopModeTransitionSource.KEYBOARD_SHORTCUT;
                        DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = desktopTasksController3.snapEventHandler;
                        if (desktopModeWindowDecorViewModel == null) {
                            desktopModeWindowDecorViewModel = null;
                        }
                        desktopModeWindowDecorViewModel.removeTaskIfTiled(globallyFocusedDisplayId5, focusedDesktopTask.taskId);
                        desktopTasksController3.moveToFullscreenWithAnimation(focusedDesktopTask, focusedDesktopTask.positionInParent, desktopModeTransitionSource, null);
                        break;
                    } else {
                        List focusedNonDesktopTasks = desktopTasksController3.getFocusedNonDesktopTasks(globallyFocusedDisplayId5, i4);
                        ArrayList arrayList = (ArrayList) focusedNonDesktopTasks;
                        int size = arrayList.size();
                        if (size != 0) {
                            if (size != 1) {
                                if (size == 2) {
                                    SplitScreenController splitScreenController = desktopTasksController3.splitScreenController;
                                    (splitScreenController != null ? splitScreenController : null).goToFullscreenFromSplit();
                                } else {
                                    DesktopTasksController.logW$3("DesktopTasksController: Cannot toggle fullscreen state, expected less than 3 focused tasks but found %d", Integer.valueOf(arrayList.size()));
                                }
                                break;
                            } else {
                                ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) CollectionsKt.single(focusedNonDesktopTasks);
                                int i5 = runningTaskInfo.taskId;
                                DragToDesktopTransitionHandler.TransitionState transitionState = desktopTasksController3.dragToDesktopTransitionHandler.transitionState;
                                if (i5 == (transitionState != null ? transitionState.getDraggedTaskId() : -1)) {
                                    DesktopTasksController.logW$3("DesktopTasksController: Abandon keyboard shortcut attempt to toggle from fullscreen to Desktop because task with id=%d is mid-drag", Integer.valueOf(runningTaskInfo.taskId));
                                    break;
                                } else {
                                    DesktopModeTransitionSource desktopModeTransitionSource2 = DesktopModeTransitionSource.KEYBOARD_SHORTCUT;
                                    if (!desktopTasksController3.desktopModeCompatPolicy.shouldDisableDesktopEntryPoints(runningTaskInfo)) {
                                        DesktopTasksController.moveTaskToDefaultDeskAndActivate$default(desktopTasksController3, runningTaskInfo.taskId, desktopModeTransitionSource2, null, null, 26);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler$handleKeyGestureEvent$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass8 implements Runnable {
        public /* synthetic */ ActivityManager.RunningTaskInfo $focusedTask;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DesktopModeKeyGestureHandler this$0;

        public /* synthetic */ AnonymousClass8(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((DesktopModeWindowDecorViewModel) this.this$0.desktopModeWindowDecorViewModel.get()).closeTask(this.$focusedTask);
                    break;
                case 1:
                    DesktopTasksController desktopTasksController = (DesktopTasksController) this.this$0.desktopTasksController.get();
                    int i = this.$focusedTask.taskId;
                    int i2 = this.this$0.desktopUserRepositories.getCurrent().userId;
                    DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.KEYBOARD_SHORTCUT_ENTER;
                    desktopTasksController.getClass();
                    DesktopTasksController$$ExternalSyntheticLambda4 desktopTasksController$$ExternalSyntheticLambda4 = new DesktopTasksController$$ExternalSyntheticLambda4();
                    desktopTasksController$$ExternalSyntheticLambda4.f$0 = desktopTasksController;
                    desktopTasksController$$ExternalSyntheticLambda4.f$1 = i2;
                    VarHandle.storeStoreFence();
                    desktopTasksController.moveToNextDisplay(i, desktopModeEventLogger$Companion$EnterReason, desktopTasksController$$ExternalSyntheticLambda4);
                    break;
                case 2:
                    ((DesktopModeWindowDecorViewModel) this.this$0.desktopModeWindowDecorViewModel.get()).onSnapResize(this.$focusedTask.taskId, true, DesktopModeEventLogger$Companion$InputMethod.KEYBOARD, false);
                    break;
                case 3:
                    ((DesktopModeWindowDecorViewModel) this.this$0.desktopModeWindowDecorViewModel.get()).onSnapResize(this.$focusedTask.taskId, false, DesktopModeEventLogger$Companion$InputMethod.KEYBOARD, false);
                    break;
                case 4:
                    ((DesktopTasksController) this.this$0.desktopTasksController.get()).minimizeTask(this.$focusedTask, DesktopModeEventLogger$Companion$MinimizeReason.KEY_GESTURE);
                    break;
                default:
                    ((DesktopModeWindowDecorViewModel) this.this$0.desktopModeWindowDecorViewModel.get()).closeTask(this.$focusedTask);
                    break;
            }
        }
    }

    public static void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopModeKeyGestureHandler", objArr);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopModeKeyGestureHandler", objArr);
        ProtoLog.w(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final ActivityManager.RunningTaskInfo getGloballyFocusedDesktopTask() {
        Object obj = null;
        int i = 0;
        if (!DesktopExperienceFlags.EXCLUDE_DESK_ROOTS_FROM_DESKTOP_TASKS.isTrue() || !DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            ArrayList runningTasks = this.shellTaskOrganizer.getRunningTasks();
            int size = runningTasks.size();
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj2 = runningTasks.get(i);
                i++;
                ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj2;
                if (runningTaskInfo.getWindowingMode() == 5 && this.focusTransitionObserver.hasGlobalFocus(runningTaskInfo)) {
                    obj = obj2;
                    break;
                }
            }
            return (ActivityManager.RunningTaskInfo) obj;
        }
        DesktopRepository current = this.desktopUserRepositories.getCurrent();
        ArrayList runningTasks2 = this.shellTaskOrganizer.getRunningTasks();
        int size2 = runningTasks2.size();
        while (true) {
            if (i >= size2) {
                break;
            }
            Object obj3 = runningTasks2.get(i);
            i++;
            ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) obj3;
            if (current.isActiveTask(runningTaskInfo2.taskId) && this.focusTransitionObserver.hasGlobalFocus(runningTaskInfo2)) {
                obj = obj3;
                break;
            }
        }
        return (ActivityManager.RunningTaskInfo) obj;
    }

    public final void handleKeyGestureEvent(KeyGestureEvent keyGestureEvent, IBinder iBinder) {
        Object next;
        int keyGestureType = keyGestureEvent.getKeyGestureType();
        ActivityManager.RunningTaskInfo globallyFocusedDesktopTask = null;
        int i = 1;
        int i2 = 0;
        if (keyGestureType == 62) {
            logV("Key gesture MOVE_TO_NEXT_DISPLAY is handled", new Object[0]);
            ActivityManager.RunningTaskInfo globallyFocusedDesktopTask2 = getGloballyFocusedDesktopTask();
            if (globallyFocusedDesktopTask2 != null) {
                logV("getGloballyFocusedTaskToMoveToNextDisplay: Found globally focused desktop task to move: %d", Integer.valueOf(globallyFocusedDesktopTask2.taskId));
                globallyFocusedDesktopTask = globallyFocusedDesktopTask2;
            } else if (!DesktopExperienceFlags.MOVE_TO_NEXT_DISPLAY_SHORTCUT_WITH_PROJECTED_MODE.isTrue()) {
                logV("getGloballyFocusedTaskToMoveToNextDisplay: Skip focusing fullscreen task because MOVE_TO_NEXT_DISPLAY_SHORTCUT_WITH_PROJECTED_MODE is disabled", new Object[0]);
            } else if (!this.desktopState.isProjectedMode()) {
                logV("getGloballyFocusedTaskToMoveToNextDisplay: Skip focusing fullscreen task because the device is not in the projected mode", new Object[0]);
            } else if (this.focusTransitionObserver.getGloballyFocusedDisplayId() != 0) {
                logV("getGloballyFocusedTaskToMoveToNextDisplay: Skip focusing fullscreen task because the focused display is not default display", new Object[0]);
            } else {
                Iterator it = ((DesktopTasksController) this.desktopTasksController.get()).getFocusedNonDesktopTasks(this.focusTransitionObserver.getGloballyFocusedDisplayId(), this.desktopUserRepositories.getCurrent().userId).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((ActivityManager.RunningTaskInfo) next).getWindowingMode() == 1) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) next;
                if (runningTaskInfo != null) {
                    logV("getGloballyFocusedTaskToMoveToNextDisplay: Found globally focused fullscreen task to move: %d", Integer.valueOf(runningTaskInfo.taskId));
                    globallyFocusedDesktopTask = runningTaskInfo;
                } else {
                    logW("No globally focused task to move: globallyFocusedTaskId=%d globallyFocusedDisplayId=%d", Integer.valueOf(this.focusTransitionObserver.getGloballyFocusedTaskId()), Integer.valueOf(this.focusTransitionObserver.getGloballyFocusedDisplayId()));
                }
            }
            if (globallyFocusedDesktopTask != null) {
                ShellExecutor shellExecutor = this.mainExecutor;
                AnonymousClass8 anonymousClass8 = new AnonymousClass8(i);
                anonymousClass8.this$0 = this;
                anonymousClass8.$focusedTask = globallyFocusedDesktopTask;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(anonymousClass8);
                return;
            }
            return;
        }
        if (keyGestureType == 77) {
            logV("Key gesture SWITCH_TO_PREVIOUS_DESK is handled", new Object[0]);
            ShellExecutor shellExecutor2 = this.mainExecutor;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(i2);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor2).execute(anonymousClass2);
            return;
        }
        if (keyGestureType == 78) {
            logV("Key gesture SWITCH_TO_NEXT_DESK is handled", new Object[0]);
            ShellExecutor shellExecutor3 = this.mainExecutor;
            AnonymousClass2 anonymousClass22 = new AnonymousClass2(i);
            anonymousClass22.this$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor3).execute(anonymousClass22);
            return;
        }
        int i3 = 2;
        if (keyGestureType == 81) {
            logV("Key gesture KEY_GESTURE_TYPE_QUIT_FOCUSED_DESKTOP_TASK is handled", new Object[0]);
            if (DesktopExperienceFlags.CLOSE_FULLSCREEN_AND_SPLITSCREEN_KEYBOARD_SHORTCUT.isTrue()) {
                ActivityManager.RunningTaskInfo globallyFocusedDesktopTask3 = getGloballyFocusedDesktopTask();
                if (globallyFocusedDesktopTask3 != null) {
                    logV("getGloballyFocusedTaskToClose: Found desktop task: %d", Integer.valueOf(globallyFocusedDesktopTask3.taskId));
                } else {
                    List focusedNonDesktopTasks = ((DesktopTasksController) this.desktopTasksController.get()).getFocusedNonDesktopTasks(this.focusTransitionObserver.getGloballyFocusedDisplayId(), this.desktopUserRepositories.getCurrent().userId);
                    ArrayList arrayList = (ArrayList) focusedNonDesktopTasks;
                    int size = arrayList.size();
                    if (size == 0) {
                        logW("getGloballyFocusedTaskToClose: Task not found to close: globallyFocusedTaskId=%d globallyFocusedDisplayId=%d", Integer.valueOf(this.focusTransitionObserver.getGloballyFocusedTaskId()), Integer.valueOf(this.focusTransitionObserver.getGloballyFocusedDisplayId()));
                    } else if (size == 1) {
                        globallyFocusedDesktopTask3 = (ActivityManager.RunningTaskInfo) CollectionsKt.single(focusedNonDesktopTasks);
                        if (globallyFocusedDesktopTask3.getWindowingMode() == 1) {
                            logV("getGloballyFocusedTaskToClose: Found fullscreen task: %d", Integer.valueOf(globallyFocusedDesktopTask3.taskId));
                        } else {
                            logW("getGloballyFocusedTaskToClose: Ignored focused single non-fullscreen task.", new Object[0]);
                        }
                    } else if (size != 2) {
                        logW("getGloballyFocusedTaskToClose: Ignored focused 3+ tasks.", new Object[0]);
                    } else {
                        IBinder iBinder2 = DesktopTasksController.SYNTHETIC_TRANSITION;
                        globallyFocusedDesktopTask3 = (ActivityManager.RunningTaskInfo) arrayList.get(0);
                        ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) arrayList.get(1);
                        if (globallyFocusedDesktopTask3.taskId == runningTaskInfo2.parentTaskId) {
                            globallyFocusedDesktopTask3 = runningTaskInfo2;
                        }
                        if (globallyFocusedDesktopTask3.getWindowingMode() == 6) {
                            logV("getGloballyFocusedTaskToClose: Found split screen task: %d", Integer.valueOf(globallyFocusedDesktopTask3.taskId));
                        } else {
                            logW("getGloballyFocusedTaskToClose: Ignored focused pair non-split-screen tasks.", new Object[0]);
                        }
                    }
                }
                globallyFocusedDesktopTask = globallyFocusedDesktopTask3;
            } else {
                globallyFocusedDesktopTask = getGloballyFocusedDesktopTask();
                if (globallyFocusedDesktopTask != null) {
                    logV("Found focused desktop task %d to close", Integer.valueOf(globallyFocusedDesktopTask.taskId));
                } else {
                    logV("Globally focused desktop task is not found to close. focusedDisplay=%d", Integer.valueOf(this.focusTransitionObserver.getGloballyFocusedDisplayId()));
                }
            }
            if (globallyFocusedDesktopTask == null) {
                return;
            }
            ShellExecutor shellExecutor4 = this.mainExecutor;
            AnonymousClass8 anonymousClass82 = new AnonymousClass8(i2);
            anonymousClass82.this$0 = this;
            anonymousClass82.$focusedTask = globallyFocusedDesktopTask;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor4).execute(anonymousClass82);
            return;
        }
        if (keyGestureType == 82) {
            logV("Key gesture TOGGLE_FULLSCREEN is handled", new Object[0]);
            ShellExecutor shellExecutor5 = this.mainExecutor;
            AnonymousClass2 anonymousClass23 = new AnonymousClass2(i3);
            anonymousClass23.this$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor5).execute(anonymousClass23);
            return;
        }
        switch (keyGestureType) {
            case 68:
                logV("Key gesture SNAP_LEFT_FREEFORM_WINDOW is handled", new Object[0]);
                ActivityManager.RunningTaskInfo globallyFocusedDesktopTask4 = getGloballyFocusedDesktopTask();
                if (globallyFocusedDesktopTask4 != null) {
                    ShellExecutor shellExecutor6 = this.mainExecutor;
                    AnonymousClass8 anonymousClass83 = new AnonymousClass8(i3);
                    anonymousClass83.this$0 = this;
                    anonymousClass83.$focusedTask = globallyFocusedDesktopTask4;
                    VarHandle.storeStoreFence();
                    ((HandlerExecutor) shellExecutor6).execute(anonymousClass83);
                }
                break;
            case 69:
                logV("Key gesture SNAP_RIGHT_FREEFORM_WINDOW is handled", new Object[0]);
                ActivityManager.RunningTaskInfo globallyFocusedDesktopTask5 = getGloballyFocusedDesktopTask();
                if (globallyFocusedDesktopTask5 != null) {
                    ShellExecutor shellExecutor7 = this.mainExecutor;
                    AnonymousClass8 anonymousClass84 = new AnonymousClass8(3);
                    anonymousClass84.this$0 = this;
                    anonymousClass84.$focusedTask = globallyFocusedDesktopTask5;
                    VarHandle.storeStoreFence();
                    ((HandlerExecutor) shellExecutor7).execute(anonymousClass84);
                }
                break;
            case 70:
                logV("Key gesture MINIMIZE_FREEFORM_WINDOW is handled", new Object[0]);
                ActivityManager.RunningTaskInfo globallyFocusedDesktopTask6 = getGloballyFocusedDesktopTask();
                if (globallyFocusedDesktopTask6 != null) {
                    ShellExecutor shellExecutor8 = this.mainExecutor;
                    AnonymousClass8 anonymousClass85 = new AnonymousClass8(4);
                    anonymousClass85.this$0 = this;
                    anonymousClass85.$focusedTask = globallyFocusedDesktopTask6;
                    VarHandle.storeStoreFence();
                    ((HandlerExecutor) shellExecutor8).execute(anonymousClass85);
                }
                break;
            case 71:
                logV("Key gesture TOGGLE_MAXIMIZE_FREEFORM_WINDOW is handled", new Object[0]);
                ActivityManager.RunningTaskInfo globallyFocusedDesktopTask7 = getGloballyFocusedDesktopTask();
                if (globallyFocusedDesktopTask7 != null) {
                    int i4 = globallyFocusedDesktopTask7.displayId;
                    DisplayLayout displayLayout = this.displayController.getDisplayLayout(i4);
                    if (displayLayout != null) {
                        ShellExecutor shellExecutor9 = this.mainExecutor;
                        DesktopModeKeyGestureHandler$handleKeyGestureEvent$6$1 desktopModeKeyGestureHandler$handleKeyGestureEvent$6$1 = new DesktopModeKeyGestureHandler$handleKeyGestureEvent$6$1();
                        desktopModeKeyGestureHandler$handleKeyGestureEvent$6$1.this$0 = this;
                        desktopModeKeyGestureHandler$handleKeyGestureEvent$6$1.$taskInfo = globallyFocusedDesktopTask7;
                        desktopModeKeyGestureHandler$handleKeyGestureEvent$6$1.$displayLayout = displayLayout;
                        VarHandle.storeStoreFence();
                        ((HandlerExecutor) shellExecutor9).execute(desktopModeKeyGestureHandler$handleKeyGestureEvent$6$1);
                    } else {
                        logW("Display %d is not found, task displayId might be stale", Integer.valueOf(i4));
                    }
                }
                break;
        }
    }
}
