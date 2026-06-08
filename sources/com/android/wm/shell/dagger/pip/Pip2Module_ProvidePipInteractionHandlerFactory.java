package com.android.wm.shell.dagger.pip;

import android.content.Context;
import android.os.Handler;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.pip2.phone.PipInteractionHandler;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pip2Module_ProvidePipInteractionHandlerFactory implements Provider {
    public static PipInteractionHandler providePipInteractionHandler(Context context, Handler handler) {
        InteractionJankMonitor interactionJankMonitor = InteractionJankMonitor.getInstance();
        PipInteractionHandler pipInteractionHandler = new PipInteractionHandler();
        pipInteractionHandler.mContext = context;
        pipInteractionHandler.mHandler = handler;
        pipInteractionHandler.mInteractionJankMonitor = interactionJankMonitor;
        VarHandle.storeStoreFence();
        return pipInteractionHandler;
    }
}
