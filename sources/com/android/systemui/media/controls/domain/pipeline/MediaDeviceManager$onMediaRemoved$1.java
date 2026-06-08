package com.android.systemui.media.controls.domain.pipeline;

import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaDeviceManager$onMediaRemoved$1 implements Runnable {
    public /* synthetic */ String $key;
    public /* synthetic */ MediaDeviceManager.Entry $token;
    public /* synthetic */ boolean $userInitiated;
    public /* synthetic */ MediaDeviceManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$token != null) {
            MediaDeviceManager mediaDeviceManager = this.this$0;
            String str = this.$key;
            boolean z = this.$userInitiated;
            Iterator it = mediaDeviceManager.listeners.iterator();
            while (it.hasNext()) {
                ((MediaDataCombineLatest) it.next()).remove(str, z);
            }
        }
    }
}
