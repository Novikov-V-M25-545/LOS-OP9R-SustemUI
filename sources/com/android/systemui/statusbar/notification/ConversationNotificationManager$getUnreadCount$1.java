package com.android.systemui.statusbar.notification;

import android.app.Notification;
import com.android.systemui.statusbar.notification.ConversationNotificationManager;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConversationNotificationManager$getUnreadCount$1 implements BiFunction {
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ Notification.Builder $recoveredBuilder;
    public /* synthetic */ ConversationNotificationManager this$0;

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i;
        ConversationNotificationManager.ConversationState conversationState = (ConversationNotificationManager.ConversationState) obj2;
        if (conversationState != null) {
            i = conversationState.unreadCount;
            ConversationNotificationManager conversationNotificationManager = this.this$0;
            Notification.Builder builder = this.$recoveredBuilder;
            conversationNotificationManager.getClass();
            Notification notification = conversationState.notification;
            if ((notification.flags & 8) != 0 ? false : Notification.areStyledNotificationsVisiblyDifferent(Notification.Builder.recoverBuilder(conversationNotificationManager.context, notification), builder)) {
                i++;
            }
        } else {
            i = 1;
        }
        return new ConversationNotificationManager.ConversationState(i, this.$entry.mSbn.getNotification());
    }
}
