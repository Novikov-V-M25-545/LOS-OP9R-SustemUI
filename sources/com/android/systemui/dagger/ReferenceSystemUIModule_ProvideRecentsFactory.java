package com.android.systemui.dagger;

import android.content.Context;
import com.android.systemui.recents.Recents;
import com.android.systemui.recents.RecentsImplementation;
import com.android.systemui.statusbar.CommandQueue;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ReferenceSystemUIModule_ProvideRecentsFactory implements Provider {
    public static Recents provideRecents(Context context, RecentsImplementation recentsImplementation, CommandQueue commandQueue) {
        Recents recents = new Recents();
        recents.mContext = context;
        recents.mImpl = recentsImplementation;
        recents.mCommandQueue = commandQueue;
        VarHandle.storeStoreFence();
        return recents;
    }
}
