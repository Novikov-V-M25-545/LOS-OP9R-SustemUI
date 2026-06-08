package com.android.systemui.statusbar.notification.row;

import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.statusbar.notification.row.icon.NotificationRowIconViewInflaterFactory;
import dagger.internal.Provider;
import kotlin.collections.builders.SetBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifRemoteViewsFactoryContainerImpl {
    public final SetBuilder factories;

    public NotifRemoteViewsFactoryContainerImpl(FeatureFlags featureFlags, PrecomputedTextViewFactory precomputedTextViewFactory, BigPictureLayoutInflaterFactory bigPictureLayoutInflaterFactory, NotificationOptimizedLinearLayoutFactory notificationOptimizedLinearLayoutFactory, Provider provider, NotificationRowIconViewInflaterFactory notificationRowIconViewInflaterFactory) {
        SetBuilder setBuilder = new SetBuilder();
        setBuilder.add(precomputedTextViewFactory);
        if (((FeatureFlagsClassicDebug) featureFlags).isEnabledInternal(Flags.BIGPICTURE_NOTIFICATION_LAZY_LOADING)) {
            setBuilder.add(bigPictureLayoutInflaterFactory);
        }
        setBuilder.add(notificationOptimizedLinearLayoutFactory);
        setBuilder.add(provider.get());
        setBuilder.add(notificationRowIconViewInflaterFactory);
        this.factories = setBuilder.build();
    }
}
