package com.android.internal.protolog;

import android.os.ServiceManager;
import android.util.Log;
import com.android.internal.protolog.common.IProtoLog;
import com.android.internal.protolog.common.IProtoLogGroup;
import com.android.internal.protolog.common.LogLevel;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.io.File;
import java.util.TreeMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ProtoLogImpl_1322769534 {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static IProtoLog sServiceInstance;
    private static final TreeMap sLogGroups = createLogGroupsMap();
    private static final ProtoLogCacheUpdater sCacheUpdater = new ProtoLogImpl_1322769534$$ExternalSyntheticLambda0();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Cache {
        public static boolean[] WM_SHELL_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_INIT_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_TASK_ORG_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_TASK_ORG_NOISY_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_TRANSITIONS_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_IME_CONTROLLER_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_RECENTS_TRANSITION_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_DRAG_AND_DROP_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_STARTING_WINDOW_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_REMOVE_STARTING_TRACKER_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_BACK_PREVIEW_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_RECENT_TASKS_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_TASK_OBSERVER_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_PICTURE_IN_PICTURE_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_SPLIT_SCREEN_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_SYSUI_EVENTS_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_DESKTOP_MODE_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_WINDOW_DECORATION_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_FLOATING_APPS_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_FOLDABLE_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_BUBBLES_NOISY_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_BUBBLES_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_COMPAT_UI_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_APP_COMPAT_enabled = {true, true, true, true, true, true};
        public static boolean[] WM_SHELL_APP_HANDLES_enabled = {true, true, true, true, true, true};
        public static boolean[] TEST_GROUP_enabled = {true, true, true, true, true, true};

        /* JADX INFO: Access modifiers changed from: private */
        public static void update(IProtoLog iProtoLog) {
            boolean[] zArr = WM_SHELL_enabled;
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL;
            LogLevel logLevel = LogLevel.VERBOSE;
            zArr[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup, logLevel);
            boolean[] zArr2 = WM_SHELL_enabled;
            LogLevel logLevel2 = LogLevel.DEBUG;
            zArr2[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup, logLevel2);
            boolean[] zArr3 = WM_SHELL_enabled;
            LogLevel logLevel3 = LogLevel.INFO;
            zArr3[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup, logLevel3);
            boolean[] zArr4 = WM_SHELL_enabled;
            LogLevel logLevel4 = LogLevel.WARN;
            zArr4[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup, logLevel4);
            boolean[] zArr5 = WM_SHELL_enabled;
            LogLevel logLevel5 = LogLevel.ERROR;
            zArr5[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup, logLevel5);
            boolean[] zArr6 = WM_SHELL_enabled;
            LogLevel logLevel6 = LogLevel.WTF;
            zArr6[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup, logLevel6);
            boolean[] zArr7 = WM_SHELL_INIT_enabled;
            ShellProtoLogGroup shellProtoLogGroup2 = ShellProtoLogGroup.WM_SHELL_INIT;
            zArr7[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup2, logLevel);
            WM_SHELL_INIT_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup2, logLevel2);
            WM_SHELL_INIT_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup2, logLevel3);
            WM_SHELL_INIT_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup2, logLevel4);
            WM_SHELL_INIT_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup2, logLevel5);
            WM_SHELL_INIT_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup2, logLevel6);
            boolean[] zArr8 = WM_SHELL_TASK_ORG_enabled;
            ShellProtoLogGroup shellProtoLogGroup3 = ShellProtoLogGroup.WM_SHELL_TASK_ORG;
            zArr8[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup3, logLevel);
            WM_SHELL_TASK_ORG_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup3, logLevel2);
            WM_SHELL_TASK_ORG_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup3, logLevel3);
            WM_SHELL_TASK_ORG_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup3, logLevel4);
            WM_SHELL_TASK_ORG_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup3, logLevel5);
            WM_SHELL_TASK_ORG_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup3, logLevel6);
            boolean[] zArr9 = WM_SHELL_TASK_ORG_NOISY_enabled;
            ShellProtoLogGroup shellProtoLogGroup4 = ShellProtoLogGroup.WM_SHELL_TASK_ORG_NOISY;
            zArr9[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup4, logLevel);
            WM_SHELL_TASK_ORG_NOISY_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup4, logLevel2);
            WM_SHELL_TASK_ORG_NOISY_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup4, logLevel3);
            WM_SHELL_TASK_ORG_NOISY_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup4, logLevel4);
            WM_SHELL_TASK_ORG_NOISY_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup4, logLevel5);
            WM_SHELL_TASK_ORG_NOISY_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup4, logLevel6);
            boolean[] zArr10 = WM_SHELL_TRANSITIONS_enabled;
            ShellProtoLogGroup shellProtoLogGroup5 = ShellProtoLogGroup.WM_SHELL_TRANSITIONS;
            zArr10[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup5, logLevel);
            WM_SHELL_TRANSITIONS_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup5, logLevel2);
            WM_SHELL_TRANSITIONS_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup5, logLevel3);
            WM_SHELL_TRANSITIONS_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup5, logLevel4);
            WM_SHELL_TRANSITIONS_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup5, logLevel5);
            WM_SHELL_TRANSITIONS_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup5, logLevel6);
            boolean[] zArr11 = WM_SHELL_IME_CONTROLLER_enabled;
            ShellProtoLogGroup shellProtoLogGroup6 = ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER;
            zArr11[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup6, logLevel);
            WM_SHELL_IME_CONTROLLER_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup6, logLevel2);
            WM_SHELL_IME_CONTROLLER_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup6, logLevel3);
            WM_SHELL_IME_CONTROLLER_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup6, logLevel4);
            WM_SHELL_IME_CONTROLLER_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup6, logLevel5);
            WM_SHELL_IME_CONTROLLER_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup6, logLevel6);
            boolean[] zArr12 = WM_SHELL_RECENTS_TRANSITION_enabled;
            ShellProtoLogGroup shellProtoLogGroup7 = ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION;
            zArr12[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup7, logLevel);
            WM_SHELL_RECENTS_TRANSITION_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup7, logLevel2);
            WM_SHELL_RECENTS_TRANSITION_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup7, logLevel3);
            WM_SHELL_RECENTS_TRANSITION_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup7, logLevel4);
            WM_SHELL_RECENTS_TRANSITION_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup7, logLevel5);
            WM_SHELL_RECENTS_TRANSITION_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup7, logLevel6);
            boolean[] zArr13 = WM_SHELL_DRAG_AND_DROP_enabled;
            ShellProtoLogGroup shellProtoLogGroup8 = ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP;
            zArr13[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup8, logLevel);
            WM_SHELL_DRAG_AND_DROP_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup8, logLevel2);
            WM_SHELL_DRAG_AND_DROP_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup8, logLevel3);
            WM_SHELL_DRAG_AND_DROP_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup8, logLevel4);
            WM_SHELL_DRAG_AND_DROP_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup8, logLevel5);
            WM_SHELL_DRAG_AND_DROP_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup8, logLevel6);
            boolean[] zArr14 = WM_SHELL_STARTING_WINDOW_enabled;
            ShellProtoLogGroup shellProtoLogGroup9 = ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW;
            zArr14[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup9, logLevel);
            WM_SHELL_STARTING_WINDOW_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup9, logLevel2);
            WM_SHELL_STARTING_WINDOW_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup9, logLevel3);
            WM_SHELL_STARTING_WINDOW_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup9, logLevel4);
            WM_SHELL_STARTING_WINDOW_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup9, logLevel5);
            WM_SHELL_STARTING_WINDOW_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup9, logLevel6);
            boolean[] zArr15 = WM_SHELL_REMOVE_STARTING_TRACKER_enabled;
            ShellProtoLogGroup shellProtoLogGroup10 = ShellProtoLogGroup.WM_SHELL_REMOVE_STARTING_TRACKER;
            zArr15[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup10, logLevel);
            WM_SHELL_REMOVE_STARTING_TRACKER_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup10, logLevel2);
            WM_SHELL_REMOVE_STARTING_TRACKER_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup10, logLevel3);
            WM_SHELL_REMOVE_STARTING_TRACKER_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup10, logLevel4);
            WM_SHELL_REMOVE_STARTING_TRACKER_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup10, logLevel5);
            WM_SHELL_REMOVE_STARTING_TRACKER_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup10, logLevel6);
            boolean[] zArr16 = WM_SHELL_BACK_PREVIEW_enabled;
            ShellProtoLogGroup shellProtoLogGroup11 = ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW;
            zArr16[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup11, logLevel);
            WM_SHELL_BACK_PREVIEW_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup11, logLevel2);
            WM_SHELL_BACK_PREVIEW_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup11, logLevel3);
            WM_SHELL_BACK_PREVIEW_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup11, logLevel4);
            WM_SHELL_BACK_PREVIEW_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup11, logLevel5);
            WM_SHELL_BACK_PREVIEW_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup11, logLevel6);
            boolean[] zArr17 = WM_SHELL_RECENT_TASKS_enabled;
            ShellProtoLogGroup shellProtoLogGroup12 = ShellProtoLogGroup.WM_SHELL_RECENT_TASKS;
            zArr17[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup12, logLevel);
            WM_SHELL_RECENT_TASKS_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup12, logLevel2);
            WM_SHELL_RECENT_TASKS_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup12, logLevel3);
            WM_SHELL_RECENT_TASKS_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup12, logLevel4);
            WM_SHELL_RECENT_TASKS_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup12, logLevel5);
            WM_SHELL_RECENT_TASKS_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup12, logLevel6);
            boolean[] zArr18 = WM_SHELL_TASK_OBSERVER_enabled;
            ShellProtoLogGroup shellProtoLogGroup13 = ShellProtoLogGroup.WM_SHELL_TASK_OBSERVER;
            zArr18[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup13, logLevel);
            WM_SHELL_TASK_OBSERVER_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup13, logLevel2);
            WM_SHELL_TASK_OBSERVER_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup13, logLevel3);
            WM_SHELL_TASK_OBSERVER_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup13, logLevel4);
            WM_SHELL_TASK_OBSERVER_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup13, logLevel5);
            WM_SHELL_TASK_OBSERVER_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup13, logLevel6);
            boolean[] zArr19 = WM_SHELL_PICTURE_IN_PICTURE_enabled;
            ShellProtoLogGroup shellProtoLogGroup14 = ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE;
            zArr19[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup14, logLevel);
            WM_SHELL_PICTURE_IN_PICTURE_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup14, logLevel2);
            WM_SHELL_PICTURE_IN_PICTURE_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup14, logLevel3);
            WM_SHELL_PICTURE_IN_PICTURE_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup14, logLevel4);
            WM_SHELL_PICTURE_IN_PICTURE_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup14, logLevel5);
            WM_SHELL_PICTURE_IN_PICTURE_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup14, logLevel6);
            boolean[] zArr20 = WM_SHELL_SPLIT_SCREEN_enabled;
            ShellProtoLogGroup shellProtoLogGroup15 = ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN;
            zArr20[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup15, logLevel);
            WM_SHELL_SPLIT_SCREEN_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup15, logLevel2);
            WM_SHELL_SPLIT_SCREEN_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup15, logLevel3);
            WM_SHELL_SPLIT_SCREEN_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup15, logLevel4);
            WM_SHELL_SPLIT_SCREEN_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup15, logLevel5);
            WM_SHELL_SPLIT_SCREEN_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup15, logLevel6);
            boolean[] zArr21 = WM_SHELL_SYSUI_EVENTS_enabled;
            ShellProtoLogGroup shellProtoLogGroup16 = ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS;
            zArr21[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup16, logLevel);
            WM_SHELL_SYSUI_EVENTS_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup16, logLevel2);
            WM_SHELL_SYSUI_EVENTS_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup16, logLevel3);
            WM_SHELL_SYSUI_EVENTS_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup16, logLevel4);
            WM_SHELL_SYSUI_EVENTS_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup16, logLevel5);
            WM_SHELL_SYSUI_EVENTS_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup16, logLevel6);
            boolean[] zArr22 = WM_SHELL_DESKTOP_MODE_enabled;
            ShellProtoLogGroup shellProtoLogGroup17 = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
            zArr22[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup17, logLevel);
            WM_SHELL_DESKTOP_MODE_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup17, logLevel2);
            WM_SHELL_DESKTOP_MODE_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup17, logLevel3);
            WM_SHELL_DESKTOP_MODE_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup17, logLevel4);
            WM_SHELL_DESKTOP_MODE_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup17, logLevel5);
            WM_SHELL_DESKTOP_MODE_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup17, logLevel6);
            boolean[] zArr23 = WM_SHELL_WINDOW_DECORATION_enabled;
            ShellProtoLogGroup shellProtoLogGroup18 = ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION;
            zArr23[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup18, logLevel);
            WM_SHELL_WINDOW_DECORATION_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup18, logLevel2);
            WM_SHELL_WINDOW_DECORATION_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup18, logLevel3);
            WM_SHELL_WINDOW_DECORATION_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup18, logLevel4);
            WM_SHELL_WINDOW_DECORATION_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup18, logLevel5);
            WM_SHELL_WINDOW_DECORATION_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup18, logLevel6);
            boolean[] zArr24 = WM_SHELL_FLOATING_APPS_enabled;
            ShellProtoLogGroup shellProtoLogGroup19 = ShellProtoLogGroup.WM_SHELL_FLOATING_APPS;
            zArr24[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup19, logLevel);
            WM_SHELL_FLOATING_APPS_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup19, logLevel2);
            WM_SHELL_FLOATING_APPS_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup19, logLevel3);
            WM_SHELL_FLOATING_APPS_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup19, logLevel4);
            WM_SHELL_FLOATING_APPS_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup19, logLevel5);
            WM_SHELL_FLOATING_APPS_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup19, logLevel6);
            boolean[] zArr25 = WM_SHELL_FOLDABLE_enabled;
            ShellProtoLogGroup shellProtoLogGroup20 = ShellProtoLogGroup.WM_SHELL_FOLDABLE;
            zArr25[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup20, logLevel);
            WM_SHELL_FOLDABLE_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup20, logLevel2);
            WM_SHELL_FOLDABLE_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup20, logLevel3);
            WM_SHELL_FOLDABLE_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup20, logLevel4);
            WM_SHELL_FOLDABLE_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup20, logLevel5);
            WM_SHELL_FOLDABLE_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup20, logLevel6);
            boolean[] zArr26 = WM_SHELL_BUBBLES_NOISY_enabled;
            ShellProtoLogGroup shellProtoLogGroup21 = ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY;
            zArr26[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup21, logLevel);
            WM_SHELL_BUBBLES_NOISY_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup21, logLevel2);
            WM_SHELL_BUBBLES_NOISY_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup21, logLevel3);
            WM_SHELL_BUBBLES_NOISY_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup21, logLevel4);
            WM_SHELL_BUBBLES_NOISY_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup21, logLevel5);
            WM_SHELL_BUBBLES_NOISY_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup21, logLevel6);
            boolean[] zArr27 = WM_SHELL_BUBBLES_enabled;
            ShellProtoLogGroup shellProtoLogGroup22 = ShellProtoLogGroup.WM_SHELL_BUBBLES;
            zArr27[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup22, logLevel);
            WM_SHELL_BUBBLES_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup22, logLevel2);
            WM_SHELL_BUBBLES_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup22, logLevel3);
            WM_SHELL_BUBBLES_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup22, logLevel4);
            WM_SHELL_BUBBLES_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup22, logLevel5);
            WM_SHELL_BUBBLES_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup22, logLevel6);
            boolean[] zArr28 = WM_SHELL_COMPAT_UI_enabled;
            ShellProtoLogGroup shellProtoLogGroup23 = ShellProtoLogGroup.WM_SHELL_COMPAT_UI;
            zArr28[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup23, logLevel);
            WM_SHELL_COMPAT_UI_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup23, logLevel2);
            WM_SHELL_COMPAT_UI_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup23, logLevel3);
            WM_SHELL_COMPAT_UI_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup23, logLevel4);
            WM_SHELL_COMPAT_UI_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup23, logLevel5);
            WM_SHELL_COMPAT_UI_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup23, logLevel6);
            boolean[] zArr29 = WM_SHELL_APP_COMPAT_enabled;
            ShellProtoLogGroup shellProtoLogGroup24 = ShellProtoLogGroup.WM_SHELL_APP_COMPAT;
            zArr29[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup24, logLevel);
            WM_SHELL_APP_COMPAT_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup24, logLevel2);
            WM_SHELL_APP_COMPAT_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup24, logLevel3);
            WM_SHELL_APP_COMPAT_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup24, logLevel4);
            WM_SHELL_APP_COMPAT_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup24, logLevel5);
            WM_SHELL_APP_COMPAT_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup24, logLevel6);
            boolean[] zArr30 = WM_SHELL_APP_HANDLES_enabled;
            ShellProtoLogGroup shellProtoLogGroup25 = ShellProtoLogGroup.WM_SHELL_APP_HANDLES;
            zArr30[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup25, logLevel);
            WM_SHELL_APP_HANDLES_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup25, logLevel2);
            WM_SHELL_APP_HANDLES_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup25, logLevel3);
            WM_SHELL_APP_HANDLES_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup25, logLevel4);
            WM_SHELL_APP_HANDLES_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup25, logLevel5);
            WM_SHELL_APP_HANDLES_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup25, logLevel6);
            boolean[] zArr31 = TEST_GROUP_enabled;
            ShellProtoLogGroup shellProtoLogGroup26 = ShellProtoLogGroup.TEST_GROUP;
            zArr31[0] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup26, logLevel);
            TEST_GROUP_enabled[1] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup26, logLevel2);
            TEST_GROUP_enabled[2] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup26, logLevel3);
            TEST_GROUP_enabled[3] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup26, logLevel4);
            TEST_GROUP_enabled[4] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup26, logLevel5);
            TEST_GROUP_enabled[5] = ProtoLogImpl_1322769534.isEnabled(iProtoLog, shellProtoLogGroup26, logLevel6);
        }
    }

    private static final TreeMap createLogGroupsMap() {
        TreeMap treeMap = new TreeMap();
        treeMap.put("WM_SHELL", ShellProtoLogGroup.WM_SHELL);
        treeMap.put("WM_SHELL_INIT", ShellProtoLogGroup.WM_SHELL_INIT);
        treeMap.put("WM_SHELL_TASK_ORG", ShellProtoLogGroup.WM_SHELL_TASK_ORG);
        treeMap.put("WM_SHELL_TASK_ORG_NOISY", ShellProtoLogGroup.WM_SHELL_TASK_ORG_NOISY);
        treeMap.put("WM_SHELL_TRANSITIONS", ShellProtoLogGroup.WM_SHELL_TRANSITIONS);
        treeMap.put("WM_SHELL_IME_CONTROLLER", ShellProtoLogGroup.WM_SHELL_IME_CONTROLLER);
        treeMap.put("WM_SHELL_RECENTS_TRANSITION", ShellProtoLogGroup.WM_SHELL_RECENTS_TRANSITION);
        treeMap.put("WM_SHELL_DRAG_AND_DROP", ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP);
        treeMap.put("WM_SHELL_STARTING_WINDOW", ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW);
        treeMap.put("WM_SHELL_REMOVE_STARTING_TRACKER", ShellProtoLogGroup.WM_SHELL_REMOVE_STARTING_TRACKER);
        treeMap.put("WM_SHELL_BACK_PREVIEW", ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW);
        treeMap.put("WM_SHELL_RECENT_TASKS", ShellProtoLogGroup.WM_SHELL_RECENT_TASKS);
        treeMap.put("WM_SHELL_TASK_OBSERVER", ShellProtoLogGroup.WM_SHELL_TASK_OBSERVER);
        treeMap.put("WM_SHELL_PICTURE_IN_PICTURE", ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE);
        treeMap.put("WM_SHELL_SPLIT_SCREEN", ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN);
        treeMap.put("WM_SHELL_SYSUI_EVENTS", ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS);
        treeMap.put("WM_SHELL_DESKTOP_MODE", ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE);
        treeMap.put("WM_SHELL_WINDOW_DECORATION", ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION);
        treeMap.put("WM_SHELL_FLOATING_APPS", ShellProtoLogGroup.WM_SHELL_FLOATING_APPS);
        treeMap.put("WM_SHELL_FOLDABLE", ShellProtoLogGroup.WM_SHELL_FOLDABLE);
        treeMap.put("WM_SHELL_BUBBLES_NOISY", ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY);
        treeMap.put("WM_SHELL_BUBBLES", ShellProtoLogGroup.WM_SHELL_BUBBLES);
        treeMap.put("WM_SHELL_COMPAT_UI", ShellProtoLogGroup.WM_SHELL_COMPAT_UI);
        treeMap.put("WM_SHELL_APP_COMPAT", ShellProtoLogGroup.WM_SHELL_APP_COMPAT);
        treeMap.put("WM_SHELL_APP_HANDLES", ShellProtoLogGroup.WM_SHELL_APP_HANDLES);
        treeMap.put("TEST_GROUP", ShellProtoLogGroup.TEST_GROUP);
        return treeMap;
    }

    public static void d(IProtoLogGroup iProtoLogGroup, long j, int i, Object... objArr) {
        getSingleInstance().log(LogLevel.DEBUG, iProtoLogGroup, j, i, objArr);
    }

    public static void e(IProtoLogGroup iProtoLogGroup, long j, int i, Object... objArr) {
        getSingleInstance().log(LogLevel.ERROR, iProtoLogGroup, j, i, objArr);
    }

    public static synchronized IProtoLog getSingleInstance() {
        try {
            if (sServiceInstance == null) {
                Log.i("ProtoLogImpl", "Setting up ProtoLogImpl with viewerConfigPath = /system_ext/etc/wmshell.protolog.pb");
                IProtoLogGroup[] iProtoLogGroupArr = (IProtoLogGroup[]) sLogGroups.values().toArray(new IProtoLogGroup[0]);
                if (new File("/system_ext/etc/wmshell.protolog.pb").exists()) {
                    try {
                        ProcessedPerfettoProtoLogImpl processedPerfettoProtoLogImpl = new ProcessedPerfettoProtoLogImpl(ProtoLog.getSharedSingleInstanceDataSource(), "/system_ext/etc/wmshell.protolog.pb", sCacheUpdater, iProtoLogGroupArr);
                        sServiceInstance = processedPerfettoProtoLogImpl;
                        processedPerfettoProtoLogImpl.enable();
                    } catch (ServiceManager.ServiceNotFoundException e) {
                        throw new RuntimeException((Throwable) e);
                    }
                } else {
                    Log.e("ProtoLogImpl", "Failed to find viewer config file /system_ext/etc/wmshell.protolog.pb when setting up ProtoLogImpl. ProtoLog will not work here!");
                    sServiceInstance = new NoViewerConfigProtoLogImpl();
                }
                sCacheUpdater.update(sServiceInstance);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sServiceInstance;
    }

    public static void i(IProtoLogGroup iProtoLogGroup, long j, int i, Object... objArr) {
        getSingleInstance().log(LogLevel.INFO, iProtoLogGroup, j, i, objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isEnabled(IProtoLog iProtoLog, IProtoLogGroup iProtoLogGroup, LogLevel logLevel) {
        return iProtoLog.isEnabled(iProtoLogGroup, logLevel);
    }

    public static synchronized void setSingleInstance(IProtoLog iProtoLog) {
        sServiceInstance = iProtoLog;
    }

    public static void v(IProtoLogGroup iProtoLogGroup, long j, int i, Object... objArr) {
        getSingleInstance().log(LogLevel.VERBOSE, iProtoLogGroup, j, i, objArr);
    }

    public static void w(IProtoLogGroup iProtoLogGroup, long j, int i, Object... objArr) {
        getSingleInstance().log(LogLevel.WARN, iProtoLogGroup, j, i, objArr);
    }

    public static void wtf(IProtoLogGroup iProtoLogGroup, long j, int i, Object... objArr) {
        getSingleInstance().log(LogLevel.WTF, iProtoLogGroup, j, i, objArr);
    }
}
