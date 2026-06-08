package com.android.systemui.statusbar.notification.logging.dagger;

import com.android.app.tracing.TrackGroupUtils;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.statusbar.notification.NotifPipelineFlags;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationsLogModule_ProvideNotificationsLogBufferFactory implements Provider {
    public static LogBuffer provideNotificationsLogBuffer(LogBufferFactory logBufferFactory, NotifPipelineFlags notifPipelineFlags) {
        return LogBufferFactory.create$default(logBufferFactory, "NotifLog", ((FeatureFlagsClassicDebug) notifPipelineFlags.featureFlags).isEnabledInternal(Flags.NOTIFICATION_PIPELINE_DEVELOPER_LOGGING) ? 10000 : 1000, true, TrackGroupUtils.trackGroup("Notification pipeline", "NotifLog"), 8);
    }
}
