package com.android.wm.shell.desktopmode.education;

import android.content.Context;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository;
import com.android.wm.shell.windowdecor.education.DesktopWindowingEducationTooltipController;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandleEducationController {
    public AppHandleEducationDatastoreRepository appHandleEducationDatastoreRepository;
    public AppHandleEducationFilter appHandleEducationFilter;
    public HandlerContext backgroundDispatcher;
    public Context context;
    public DesktopModeUiEventLogger desktopModeUiEventLogger;
    public WindowDecorCaptionRepository windowDecorCaptionRepository;
    public DesktopWindowingEducationTooltipController windowingEducationViewController;
}
