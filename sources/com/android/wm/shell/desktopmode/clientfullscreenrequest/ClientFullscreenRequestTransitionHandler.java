package com.android.wm.shell.desktopmode.clientfullscreenrequest;

import android.content.Context;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ClientFullscreenRequestTransitionHandler {
    public Context context;
    public DesksOrganizer desksOrganizer;
    public DesktopTasksController desktopTasksController;
    public DesktopUserRepositories desktopUserRepositories;
    public DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider;
    public DisplayController displayController;
    public DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl onTaskResizeAnimationListener;
    public ClientFullscreenRequestTransitionHandler$$ExternalSyntheticLambda0 transactionSupplier;

    public static void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "ClientFullscreenRequestTransitionHandler", objArr);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean shouldHandleRequest(android.window.TransitionRequestInfo r13) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.clientfullscreenrequest.ClientFullscreenRequestTransitionHandler.shouldHandleRequest(android.window.TransitionRequestInfo):boolean");
    }
}
