package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.clientfullscreenrequest.ClientFullscreenRequestTransitionHandler;
import com.android.wm.shell.desktopmode.clientfullscreenrequest.ClientFullscreenRequestTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideClientFullscreenRequestTransitionHandlerFactory implements Provider {
    public static ClientFullscreenRequestTransitionHandler provideClientFullscreenRequestTransitionHandler(Context context, DesktopUserRepositories desktopUserRepositories, DesksOrganizer desksOrganizer, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, DisplayController displayController) {
        ClientFullscreenRequestTransitionHandler$$ExternalSyntheticLambda0 clientFullscreenRequestTransitionHandler$$ExternalSyntheticLambda0 = new ClientFullscreenRequestTransitionHandler$$ExternalSyntheticLambda0();
        ClientFullscreenRequestTransitionHandler clientFullscreenRequestTransitionHandler = new ClientFullscreenRequestTransitionHandler();
        clientFullscreenRequestTransitionHandler.context = context;
        clientFullscreenRequestTransitionHandler.desktopUserRepositories = desktopUserRepositories;
        clientFullscreenRequestTransitionHandler.desksOrganizer = desksOrganizer;
        clientFullscreenRequestTransitionHandler.desktopWallpaperActivityTokenProvider = desktopWallpaperActivityTokenProvider;
        clientFullscreenRequestTransitionHandler.displayController = displayController;
        clientFullscreenRequestTransitionHandler.transactionSupplier = clientFullscreenRequestTransitionHandler$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        return clientFullscreenRequestTransitionHandler;
    }
}
