package com.android.wm.shell.dagger;

import android.R;
import android.content.Context;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.desktopmode.education.AppHandleEducationController;
import com.android.wm.shell.desktopmode.education.AppHandleEducationFilter;
import com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.windowdecor.education.DesktopWindowingEducationTooltipController;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideAppHandleEducationControllerFactory implements Provider {
    public static AppHandleEducationController provideAppHandleEducationController(Context context, AppHandleEducationFilter appHandleEducationFilter, AppHandleEducationDatastoreRepository appHandleEducationDatastoreRepository, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopWindowingEducationTooltipController desktopWindowingEducationTooltipController, CoroutineScope coroutineScope, HandlerContext handlerContext, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopState desktopState) {
        AppHandleEducationController appHandleEducationController = new AppHandleEducationController();
        appHandleEducationController.context = context;
        appHandleEducationController.appHandleEducationFilter = appHandleEducationFilter;
        appHandleEducationController.appHandleEducationDatastoreRepository = appHandleEducationDatastoreRepository;
        appHandleEducationController.windowDecorCaptionRepository = windowDecorCaptionRepository;
        appHandleEducationController.windowingEducationViewController = desktopWindowingEducationTooltipController;
        appHandleEducationController.backgroundDispatcher = handlerContext;
        appHandleEducationController.desktopModeUiEventLogger = desktopModeUiEventLogger;
        context.getColor(R.color.materialColorPaletteKeyColorNeutral);
        context.getColor(R.color.material_blue_grey_800);
        desktopState.canEnterDesktopMode();
        VarHandle.storeStoreFence();
        return appHandleEducationController;
    }
}
