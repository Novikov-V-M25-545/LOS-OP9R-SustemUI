package com.android.systemui.qs;

import android.content.IntentFilter;
import android.view.View;
import com.android.systemui.broadcast.BroadcastDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeaderPrivacyIconsController$attachStateChangeListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ HeaderPrivacyIconsController this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        HeaderPrivacyIconsController headerPrivacyIconsController = this.this$0;
        BroadcastDispatcher.registerReceiver$default(headerPrivacyIconsController.broadcastDispatcher, headerPrivacyIconsController.safetyCenterReceiver, new IntentFilter("android.safetycenter.action.SAFETY_CENTER_ENABLED_CHANGED"), this.this$0.backgroundExecutor, null, 0, 56);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        HeaderPrivacyIconsController headerPrivacyIconsController = this.this$0;
        headerPrivacyIconsController.broadcastDispatcher.unregisterReceiver(headerPrivacyIconsController.safetyCenterReceiver);
    }
}
