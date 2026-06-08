package com.android.systemui.shortcut;

import android.os.Handler;
import android.os.Message;
import com.android.internal.policy.IShortcutService;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShortcutKeyServiceProxy extends IShortcutService.Stub {
    public ShortcutKeyDispatcher mCallbacks;
    public H mHandler;
    public Object mLock;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class H extends Handler {
        public H() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            ShortcutKeyDispatcher shortcutKeyDispatcher = ShortcutKeyServiceProxy.this.mCallbacks;
            ((Long) message.obj).longValue();
            int i = shortcutKeyDispatcher.mContext.getResources().getConfiguration().orientation;
        }
    }

    public final void notifyShortcutKeyPressed(long j) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(1, Long.valueOf(j)).sendToTarget();
        }
    }
}
