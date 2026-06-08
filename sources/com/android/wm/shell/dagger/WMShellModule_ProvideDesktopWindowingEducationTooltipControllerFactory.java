package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalSystemViewContainer;
import com.android.wm.shell.windowdecor.education.DesktopWindowingEducationTooltipController;
import com.android.wm.shell.windowdecor.education.DesktopWindowingEducationTooltipController$$ExternalSyntheticLambda0;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopWindowingEducationTooltipControllerFactory implements Provider {
    public static DesktopWindowingEducationTooltipController provideDesktopWindowingEducationTooltipController(Context context, AdditionalSystemViewContainer.Factory factory, DisplayController displayController) {
        DesktopWindowingEducationTooltipController desktopWindowingEducationTooltipController = new DesktopWindowingEducationTooltipController();
        desktopWindowingEducationTooltipController.context = context;
        desktopWindowingEducationTooltipController.additionalSystemViewContainerFactory = factory;
        desktopWindowingEducationTooltipController.displayController = displayController;
        desktopWindowingEducationTooltipController.springConfig$delegate = LazyKt__LazyJVMKt.lazy(new DesktopWindowingEducationTooltipController$$ExternalSyntheticLambda0());
        VarHandle.storeStoreFence();
        return desktopWindowingEducationTooltipController;
    }
}
