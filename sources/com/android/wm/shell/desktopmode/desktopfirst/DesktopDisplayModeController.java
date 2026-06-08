package com.android.wm.shell.desktopmode.desktopfirst;

import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.content.Context;
import android.hardware.input.InputManager;
import android.provider.Settings;
import android.util.IndentingPrintWriter;
import android.view.IWindowManager;
import android.view.InputDevice;
import android.window.DesktopExperienceFlags;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.DisplayCutoutBaseView$$ExternalSyntheticOutline0;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.transition.Transitions;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.function.BiConsumer;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopDisplayModeController {
    public boolean FORCE_DESKTOP_FIRST_ON_DEFAULT_DISPLAY;
    public Context context;
    public DesktopState desktopState;
    public DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider;
    public InputManager inputManager;
    public RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    public ShellTaskOrganizer shellTaskOrganizer;
    public Transitions transitions;
    public IWindowManager windowManager;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ShellCommandHandler $shellCommandHandler;
        public /* synthetic */ DesktopDisplayModeController this$0;

        /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final /* synthetic */ class C05091 implements BiConsumer {
            public /* synthetic */ DesktopDisplayModeController $tmp0;

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                boolean z;
                PrintWriter printWriter = (PrintWriter) obj;
                String str = (String) obj2;
                DesktopDisplayModeController desktopDisplayModeController = this.$tmp0;
                RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = desktopDisplayModeController.rootTaskDisplayAreaOrganizer;
                if (DesktopExperienceFlags.ENABLE_DISPLAY_WINDOWING_MODE_SWITCHING.isTrue()) {
                    IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ", str);
                    indentingPrintWriter.println("DesktopDisplayModeController");
                    indentingPrintWriter.increaseIndent();
                    indentingPrintWriter.println("targetWindowingModeForDefaultDisplay=" + desktopDisplayModeController.getTargetWindowingModeForDefaultDisplay());
                    DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("canDesktopFirstModeBeEnabledOnDefaultDisplay=", desktopDisplayModeController.canDesktopFirstModeBeEnabledOnDefaultDisplay(), indentingPrintWriter);
                    indentingPrintWriter.println("isDefaultDisplayDesktopEligible=" + desktopDisplayModeController.desktopState.isDesktopModeSupportedOnDisplay(0));
                    indentingPrintWriter.println("isExtendedDisplayEnabled=" + desktopDisplayModeController.isExtendedDisplayEnabled());
                    int[] displayIds = rootTaskDisplayAreaOrganizer.getDisplayIds();
                    int length = displayIds.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            z = false;
                            break;
                        } else {
                            if (displayIds[i] != 0) {
                                z = true;
                                break;
                            }
                            i++;
                        }
                    }
                    DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("hasExternalDisplay=", z, indentingPrintWriter);
                    DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("FORCE_DESKTOP_FIRST_ON_DEFAULT_DISPLAY=", desktopDisplayModeController.FORCE_DESKTOP_FIRST_ON_DEFAULT_DISPLAY, indentingPrintWriter);
                    if (DesktopExperienceFlags.FORM_FACTOR_BASED_DESKTOP_FIRST_SWITCH.isTrue()) {
                        indentingPrintWriter.println("hasAnyTouchpadDevice=" + desktopDisplayModeController.hasAnyTouchpadDevice());
                        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("hasAnyPhysicalKeyboardDevice=", desktopDisplayModeController.hasAnyPhysicalKeyboardDevice(), indentingPrintWriter);
                    }
                    indentingPrintWriter.println("Current Desktop Display Modes:");
                    indentingPrintWriter.increaseIndent();
                    for (int i2 : rootTaskDisplayAreaOrganizer.getDisplayIds()) {
                        indentingPrintWriter.println("Display#" + i2 + " isDesktopFirst=" + DesktopFirstUtilsKt.isDisplayDesktopFirst(rootTaskDisplayAreaOrganizer, i2));
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            ShellCommandHandler shellCommandHandler = this.$shellCommandHandler;
            DesktopDisplayModeController desktopDisplayModeController = this.this$0;
            C05091 c05091 = new C05091();
            c05091.$tmp0 = desktopDisplayModeController;
            VarHandle.storeStoreFence();
            shellCommandHandler.addDumpCallback(c05091, desktopDisplayModeController);
        }
    }

    public static void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopDisplayModeController", objArr);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopDisplayModeController", objArr);
        ProtoLog.w(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final boolean canDesktopFirstModeBeEnabledOnDefaultDisplay() {
        boolean z;
        if (this.FORCE_DESKTOP_FIRST_ON_DEFAULT_DISPLAY) {
            logW("FORCE_DESKTOP_FIRST_ON_DEFAULT_DISPLAY is enabled. Forcing desktop-first for  testing purposes.", new Object[0]);
            return true;
        }
        boolean zIsDesktopModeSupportedOnDisplay = this.desktopState.isDesktopModeSupportedOnDisplay(0);
        logV("canDesktopFirstModeBeEnabledOnDefaultDisplay: isDefaultDisplayDesktopEligible=%s", Boolean.valueOf(zIsDesktopModeSupportedOnDisplay));
        if (zIsDesktopModeSupportedOnDisplay) {
            boolean zIsExtendedDisplayEnabled = isExtendedDisplayEnabled();
            int[] displayIds = this.rootTaskDisplayAreaOrganizer.getDisplayIds();
            int length = displayIds.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                if (displayIds[i] != 0) {
                    z = true;
                    break;
                }
                i++;
            }
            logV("canDesktopFirstModeBeEnabledOnDefaultDisplay: isExtendedDisplayEnabled=%s hasExternalDisplay=%s", Boolean.valueOf(zIsExtendedDisplayEnabled), Boolean.valueOf(z));
            if (!zIsExtendedDisplayEnabled || !z) {
                if (DesktopExperienceFlags.FORM_FACTOR_BASED_DESKTOP_FIRST_SWITCH.isTrue()) {
                    boolean zHasAnyTouchpadDevice = hasAnyTouchpadDevice();
                    boolean zHasAnyPhysicalKeyboardDevice = hasAnyPhysicalKeyboardDevice();
                    logV("canDesktopFirstModeBeEnabledOnDefaultDisplay: hasAnyTouchpadDevice=%s hasAnyPhysicalKeyboardDevice=%s", Boolean.valueOf(zHasAnyTouchpadDevice), Boolean.valueOf(zHasAnyPhysicalKeyboardDevice));
                    if (!zHasAnyTouchpadDevice || !zHasAnyPhysicalKeyboardDevice) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int getTargetWindowingModeForDefaultDisplay() {
        if (canDesktopFirstModeBeEnabledOnDefaultDisplay()) {
            return 5;
        }
        if (DesktopExperienceFlags.FORM_FACTOR_BASED_DESKTOP_FIRST_SWITCH.isTrue()) {
            return 1;
        }
        return this.windowManager.getWindowingMode(0);
    }

    public final boolean hasAnyPhysicalKeyboardDevice() {
        for (int i : this.inputManager.getInputDeviceIds()) {
            InputDevice inputDevice = this.inputManager.getInputDevice(i);
            if (inputDevice != null && !inputDevice.isVirtual() && inputDevice.isFullKeyboard() && inputDevice.isEnabled()) {
                return true;
            }
        }
        return false;
    }

    public final boolean hasAnyTouchpadDevice() {
        for (int i : this.inputManager.getInputDeviceIds()) {
            InputDevice inputDevice = this.inputManager.getInputDevice(i);
            if (inputDevice != null && inputDevice.supportsSource(1048584) && inputDevice.isEnabled()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isExtendedDisplayEnabled() {
        if (!DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue()) {
            return Settings.Global.getInt(this.context.getContentResolver(), "force_desktop_mode_on_external_displays", 0) != 0;
        }
        int[] displayIds = this.rootTaskDisplayAreaOrganizer.getDisplayIds();
        ArrayList arrayList = new ArrayList();
        for (int i : displayIds) {
            if (i != 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (this.desktopState.isDesktopModeSupportedOnDisplay(((Number) obj).intValue())) {
                return true;
            }
        }
        return false;
    }

    public final void updateDefaultDisplayWindowingMode() {
        if (DesktopExperienceFlags.ENABLE_DISPLAY_WINDOWING_MODE_SWITCHING.isTrue()) {
            updateDisplayWindowingMode(0, getTargetWindowingModeForDefaultDisplay());
        }
    }

    public final void updateDisplayWindowingMode(int i, int i2) {
        DisplayAreaInfo displayAreaInfo = this.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i);
        if (displayAreaInfo == null) {
            logW("updateDisplayWindowingMode cannot find DisplayAreaInfo for displayId=%d. This  could happen when the display is a non-trusted virtual display.", Integer.valueOf(i));
            return;
        }
        int windowingMode = displayAreaInfo.configuration.windowConfiguration.getWindowingMode();
        if (windowingMode == i2) {
            return;
        }
        logV("Changing display#%d's windowing mode from %s to %s", Integer.valueOf(i), WindowConfiguration.windowingModeToString(windowingMode), WindowConfiguration.windowingModeToString(i2));
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setWindowingMode(displayAreaInfo.token, i2);
        ArrayList runningTasks = this.shellTaskOrganizer.getRunningTasks(i);
        ArrayList arrayList = new ArrayList();
        int size = runningTasks.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = runningTasks.get(i3);
            i3++;
            if (((ActivityManager.RunningTaskInfo) obj).getActivityType() == 1) {
                arrayList.add(obj);
            }
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj2;
            if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                int windowingMode2 = runningTaskInfo.getWindowingMode();
                if (windowingMode2 == windowingMode) {
                    windowContainerTransaction.setWindowingMode(runningTaskInfo.token, windowingMode);
                } else if (windowingMode2 == i2) {
                    windowContainerTransaction.setWindowingMode(runningTaskInfo.token, 0);
                }
            } else if (runningTaskInfo.getWindowingMode() == 1) {
                if (i2 == 5) {
                    windowContainerTransaction.setWindowingMode(runningTaskInfo.token, 1);
                } else {
                    windowContainerTransaction.setWindowingMode(runningTaskInfo.token, 0);
                }
            }
        }
        WindowContainerToken token = this.desktopWallpaperActivityTokenProvider.getToken(i);
        if (token != null) {
            windowContainerTransaction.setWindowingMode(token, 1);
        }
        this.transitions.startTransition(6, windowContainerTransaction, null);
    }
}
