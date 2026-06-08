package com.android.systemui.statusbar.notification.dagger;

import com.android.systemui.statusbar.notification.promoted.PromotedNotificationContentExtractor;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationsModule_ProvidesPromotedNotificationContentExtractorFactory implements Provider {
    public static PromotedNotificationContentExtractor providesPromotedNotificationContentExtractor(Provider provider) {
        PromotedNotificationContentExtractor promotedNotificationContentExtractor = (PromotedNotificationContentExtractor) provider.get();
        promotedNotificationContentExtractor.getClass();
        return promotedNotificationContentExtractor;
    }
}
