package com.android.systemui.media.controls.ui.controller;

import android.provider.Settings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselController$setUpListenersAndCallbacks$5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaCarouselController this$0;

    public /* synthetic */ MediaCarouselController$setUpListenersAndCallbacks$5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.globalSettings.registerContentObserverSync(Settings.Global.getUriFor("animator_duration_scale"), false, this.this$0.animationScaleObserver);
                break;
            default:
                this.this$0.updateHostVisibility.invoke();
                break;
        }
    }
}
