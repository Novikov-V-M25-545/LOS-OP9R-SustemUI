package com.android.systemui.media.controls.domain.pipeline;

import android.content.Context;
import com.android.systemui.settings.UserTracker;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LegacyMediaDataFilterImpl$userTrackerCallback$1 implements UserTracker.Callback {
    public /* synthetic */ LegacyMediaDataFilterImpl this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onProfilesChanged(List list) {
        this.this$0.handleProfileChanged$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        this.this$0.handleUserSwitched$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
    }
}
