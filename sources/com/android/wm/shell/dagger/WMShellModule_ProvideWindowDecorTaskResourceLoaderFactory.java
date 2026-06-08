package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.R;
import com.android.wm.shell.common.UserProfileContexts;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideWindowDecorTaskResourceLoaderFactory implements Provider {
    public static WindowDecorTaskResourceLoaderImpl provideWindowDecorTaskResourceLoader(Context context, ShellInit shellInit, ShellController shellController, Handler handler, CoroutineScope coroutineScope, HandlerContext handlerContext, HandlerContext handlerContext2, ShellCommandHandler shellCommandHandler, UserProfileContexts userProfileContexts) {
        IconProvider iconProvider = new IconProvider(context);
        BaseIconFactory baseIconFactory = new BaseIconFactory(context, context.getResources().getDisplayMetrics().densityDpi, context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_caption_icon_radius), null, 24);
        BaseIconFactory baseIconFactory2 = new BaseIconFactory(context, context.getResources().getDisplayMetrics().densityDpi, context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_resize_veil_icon_size), null, 24);
        WindowDecorTaskResourceLoaderImpl windowDecorTaskResourceLoaderImpl = new WindowDecorTaskResourceLoaderImpl();
        windowDecorTaskResourceLoaderImpl.shellController = shellController;
        windowDecorTaskResourceLoaderImpl.mainHandler = handler;
        windowDecorTaskResourceLoaderImpl.mainScope = coroutineScope;
        windowDecorTaskResourceLoaderImpl.mainDispatcher = handlerContext;
        windowDecorTaskResourceLoaderImpl.bgDispatcher = handlerContext2;
        windowDecorTaskResourceLoaderImpl.shellCommandHandler = shellCommandHandler;
        windowDecorTaskResourceLoaderImpl.userProfilesContexts = userProfileContexts;
        windowDecorTaskResourceLoaderImpl.iconProvider = iconProvider;
        windowDecorTaskResourceLoaderImpl.headerIconFactory = baseIconFactory;
        windowDecorTaskResourceLoaderImpl.veilIconFactory = baseIconFactory2;
        windowDecorTaskResourceLoaderImpl.taskToResourceCache = new HashMap();
        windowDecorTaskResourceLoaderImpl.existingTasks = new LinkedHashSet();
        windowDecorTaskResourceLoaderImpl.localeListOnCache = new HashMap();
        WindowDecorTaskResourceLoaderImpl.AnonymousClass1 anonymousClass1 = new WindowDecorTaskResourceLoaderImpl.AnonymousClass1();
        anonymousClass1.$tmp0 = windowDecorTaskResourceLoaderImpl;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, windowDecorTaskResourceLoaderImpl);
        VarHandle.storeStoreFence();
        return windowDecorTaskResourceLoaderImpl;
    }
}
