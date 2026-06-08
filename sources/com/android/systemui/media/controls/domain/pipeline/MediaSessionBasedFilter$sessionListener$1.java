package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.MediaSessionManager;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaSessionBasedFilter$sessionListener$1 implements MediaSessionManager.OnActiveSessionsChangedListener {
    public /* synthetic */ MediaSessionBasedFilter this$0;

    @Override // android.media.session.MediaSessionManager.OnActiveSessionsChangedListener
    public final void onActiveSessionsChanged(List list) {
        MediaSessionBasedFilter.access$handleControllersChanged(this.this$0, list);
    }
}
