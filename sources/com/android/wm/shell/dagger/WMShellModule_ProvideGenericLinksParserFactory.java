package com.android.wm.shell.dagger;

import android.content.Context;
import android.provider.DeviceConfig;
import com.android.wm.shell.apptoweb.AppToWebGenericLinksParser;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopConfigImpl;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideGenericLinksParserFactory implements Provider {
    public static AppToWebGenericLinksParser provideGenericLinksParser(Context context, ShellExecutor shellExecutor, DesktopConfig desktopConfig) {
        AppToWebGenericLinksParser appToWebGenericLinksParser = new AppToWebGenericLinksParser();
        appToWebGenericLinksParser.context = context;
        appToWebGenericLinksParser.desktopConfig = desktopConfig;
        appToWebGenericLinksParser.genericLinksMap = new LinkedHashMap();
        if (!((DesktopConfigImpl) desktopConfig).useAppToWebBuildTimeGenericLinks) {
            AppToWebGenericLinksParser.DeviceConfigListener deviceConfigListener = new AppToWebGenericLinksParser.DeviceConfigListener();
            deviceConfigListener.this$0 = appToWebGenericLinksParser;
            DeviceConfig.addOnPropertiesChangedListener("app_compat_overrides", shellExecutor, deviceConfigListener);
            VarHandle.storeStoreFence();
        }
        appToWebGenericLinksParser.updateGenericLinksMap();
        VarHandle.storeStoreFence();
        return appToWebGenericLinksParser;
    }
}
