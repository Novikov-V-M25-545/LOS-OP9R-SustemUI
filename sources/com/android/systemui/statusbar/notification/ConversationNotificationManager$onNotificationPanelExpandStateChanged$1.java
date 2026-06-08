package com.android.systemui.statusbar.notification;

import com.android.systemui.statusbar.notification.ConversationNotificationManager;
import java.util.Map;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConversationNotificationManager$onNotificationPanelExpandStateChanged$1 implements BiFunction {
    public /* synthetic */ Map $expanded;

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        ConversationNotificationManager.ConversationState conversationState = (ConversationNotificationManager.ConversationState) obj2;
        return this.$expanded.containsKey((String) obj) ? new ConversationNotificationManager.ConversationState(0, conversationState.notification) : conversationState;
    }
}
