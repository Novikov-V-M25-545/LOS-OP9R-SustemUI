package com.android.systemui.statusbar.notification;

import com.android.internal.widget.ConversationLayout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConversationNotificationManager$updateNotificationRanking$4$1 implements Runnable {
    public /* synthetic */ boolean $important;
    public /* synthetic */ ConversationLayout $layout;

    @Override // java.lang.Runnable
    public final void run() {
        this.$layout.setIsImportantConversation(this.$important, true);
    }
}
