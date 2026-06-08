package com.android.systemui.statusbar.notification.collection.coordinator;

import android.content.Context;
import android.os.Trace;
import android.widget.ImageView;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.notification.InflationException;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.render.BundleBarn;
import com.android.systemui.statusbar.notification.collection.render.BundleBarn$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.render.BundleBarnKt$sam$com_android_systemui_statusbar_notification_row_RowInflaterTask_RowInflationFinishedListener$0;
import com.android.systemui.statusbar.notification.icon.IconBuilder;
import com.android.systemui.statusbar.notification.icon.IconManager;
import com.android.systemui.statusbar.notification.icon.IconPack;
import com.android.systemui.statusbar.notification.row.RowInflaterTask;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleCoordinator$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ BundleCoordinator f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StatusBarIconView statusBarIconView;
        BundleEntry bundleEntry = (BundleEntry) obj;
        BundleBarn bundleBarn = this.f$0.bundleBarn;
        bundleBarn.getClass();
        if (!bundleBarn.keyToControllerMap.containsKey(bundleEntry.key)) {
            IconManager iconManager = bundleBarn.iconManager;
            Context context = bundleBarn.context;
            IconBuilder iconBuilder = iconManager.iconBuilder;
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, "IconManager.createIcons");
            }
            try {
                StatusBarIconView statusBarIconViewCreateIconView = IconBuilder.createIconView(iconBuilder.context, bundleEntry);
                ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
                statusBarIconViewCreateIconView.setScaleType(scaleType);
                if (StatusBarConnectedDisplays.FLAG.isTrue()) {
                    statusBarIconView = null;
                } else {
                    StatusBarIconView statusBarIconViewCreateIconView2 = IconBuilder.createIconView(iconBuilder.context, bundleEntry);
                    statusBarIconViewCreateIconView2.setScaleType(scaleType);
                    statusBarIconView = statusBarIconViewCreateIconView2;
                }
                StatusBarIconView statusBarIconViewCreateIconView3 = ShadeWindowGoesAround.FLAG.isTrue() ? IconBuilder.createIconView(context, bundleEntry) : IconBuilder.createIconView(iconBuilder.context, bundleEntry);
                statusBarIconViewCreateIconView3.setScaleType(scaleType);
                statusBarIconViewCreateIconView3.setVisibility(4);
                StatusBarIconView statusBarIconViewCreateIconView4 = IconBuilder.createIconView(iconBuilder.context, bundleEntry);
                statusBarIconViewCreateIconView4.setScaleType(scaleType);
                statusBarIconViewCreateIconView4.mIncreasedSize = true;
                statusBarIconViewCreateIconView4.maybeUpdateIconScaleDimens();
                Pair iconDescriptors = IconManager.getIconDescriptors(context, bundleEntry);
                StatusBarIcon statusBarIcon = (StatusBarIcon) iconDescriptors.component1();
                StatusBarIcon statusBarIcon2 = (StatusBarIcon) iconDescriptors.component2();
                try {
                    IconManager.setIcon(statusBarIcon, statusBarIconViewCreateIconView);
                    if (statusBarIconView != null) {
                        IconManager.setIcon(statusBarIcon, statusBarIconView);
                    }
                    IconManager.setIcon(statusBarIcon2, statusBarIconViewCreateIconView3);
                    IconManager.setIcon(statusBarIcon2, statusBarIconViewCreateIconView4);
                    bundleEntry.icons = new IconPack(true, statusBarIconViewCreateIconView, statusBarIconView, statusBarIconViewCreateIconView3, statusBarIconViewCreateIconView4, bundleEntry.icons);
                    if (zIsTagEnabled) {
                        Trace.traceEnd(4096L);
                    }
                    NotificationStackScrollLayout notificationStackScrollLayout = ((NotificationStackScrollLayoutController.NotificationListContainerImpl) bundleBarn.listContainer).this$0.mView;
                    notificationStackScrollLayout.getClass();
                    BundleBarn$$ExternalSyntheticLambda0 bundleBarn$$ExternalSyntheticLambda0 = new BundleBarn$$ExternalSyntheticLambda0();
                    bundleBarn$$ExternalSyntheticLambda0.f$0 = bundleEntry;
                    bundleBarn$$ExternalSyntheticLambda0.f$1 = bundleBarn;
                    VarHandle.storeStoreFence();
                    bundleBarn.keyToControllerMap.put(bundleEntry.key, null);
                    RowInflaterTask rowInflaterTask = (RowInflaterTask) bundleBarn.rowInflaterTaskProvider.get();
                    Context context2 = bundleBarn.context;
                    BundleBarnKt$sam$com_android_systemui_statusbar_notification_row_RowInflaterTask_RowInflationFinishedListener$0 bundleBarnKt$sam$com_android_systemui_statusbar_notification_row_RowInflaterTask_RowInflationFinishedListener$0 = new BundleBarnKt$sam$com_android_systemui_statusbar_notification_row_RowInflaterTask_RowInflationFinishedListener$0();
                    bundleBarnKt$sam$com_android_systemui_statusbar_notification_row_RowInflaterTask_RowInflationFinishedListener$0.function = bundleBarn$$ExternalSyntheticLambda0;
                    VarHandle.storeStoreFence();
                    rowInflaterTask.getClass();
                    rowInflaterTask.mInflateOrigin = new Throwable("inflate requested here");
                    rowInflaterTask.mBundleEntry = bundleEntry;
                    rowInflaterTask.mListener = bundleBarnKt$sam$com_android_systemui_statusbar_notification_row_RowInflaterTask_RowInflationFinishedListener$0;
                    rowInflaterTask.mAsyncRowInflater.inflate(context2, new RowInflaterTask.RowAsyncLayoutFactory(rowInflaterTask.mSystemClock, rowInflaterTask.mLogger, ((UserTrackerImpl) rowInflaterTask.mUserTracker).getUserHandle()), notificationStackScrollLayout, rowInflaterTask);
                } catch (InflationException e) {
                    bundleEntry.icons = new IconPack(false, null, null, null, null, bundleEntry.icons);
                    throw e;
                }
            } finally {
            }
        }
        return Unit.INSTANCE;
    }
}
