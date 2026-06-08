package com.android.wm.shell.windowdecor;

import android.content.Intent;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HandleMenu$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ HandleMenu f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1 = this.f$0;
        HandleMenu handleMenu = this.f$1;
        Function0 function0 = this.f$2;
        Intent intent = handleMenu.openInAppOrBrowserIntent;
        intent.getClass();
        function1.invoke(intent);
        handleMenu.desktopModeUiEventLogger.log(handleMenu.taskInfo, handleMenu.isBrowserApp ? DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOWING_APP_TO_WEB_OPEN_IN_APP : DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOWING_APP_TO_WEB_OPEN_IN_BROWSER);
        function0.invoke();
        return Unit.INSTANCE;
    }
}
