package com.android.systemui.shade.domain.interactor;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeDisplaysInteractorImpl$listenForWindowContextConfigChanges$1 implements ComponentCallbacks {
    public /* synthetic */ ShadeDisplaysInteractorImpl this$0;

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.this$0.configForwarder.onConfigurationChanged(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
