package com.android.wm.shell.dagger;

import android.graphics.Rect;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopModeVisualIndicator;
import com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler;
import com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler$displayTopologyListener$1;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideVisualIndicatorUpdateSchedulerFactory implements Provider {
    public static VisualIndicatorUpdateScheduler provideVisualIndicatorUpdateScheduler(ShellInit shellInit, HandlerContext handlerContext, CoroutineScope coroutineScope, DisplayController displayController) {
        VisualIndicatorUpdateScheduler visualIndicatorUpdateScheduler = new VisualIndicatorUpdateScheduler();
        visualIndicatorUpdateScheduler.mainDispatcher = handlerContext;
        visualIndicatorUpdateScheduler.bgScope = coroutineScope;
        visualIndicatorUpdateScheduler.displayController = displayController;
        visualIndicatorUpdateScheduler.previousBounds = new Rect();
        visualIndicatorUpdateScheduler.previousIndicatorType = DesktopModeVisualIndicator.IndicatorType.NO_INDICATOR;
        VisualIndicatorUpdateScheduler$displayTopologyListener$1 visualIndicatorUpdateScheduler$displayTopologyListener$1 = new VisualIndicatorUpdateScheduler$displayTopologyListener$1();
        visualIndicatorUpdateScheduler$displayTopologyListener$1.this$0 = visualIndicatorUpdateScheduler;
        VarHandle.storeStoreFence();
        visualIndicatorUpdateScheduler.displayTopologyListener = visualIndicatorUpdateScheduler$displayTopologyListener$1;
        VisualIndicatorUpdateScheduler.AnonymousClass1 anonymousClass1 = new VisualIndicatorUpdateScheduler.AnonymousClass1();
        anonymousClass1.this$0 = visualIndicatorUpdateScheduler;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, visualIndicatorUpdateScheduler);
        VarHandle.storeStoreFence();
        return visualIndicatorUpdateScheduler;
    }
}
