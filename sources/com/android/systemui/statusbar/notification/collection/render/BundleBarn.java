package com.android.systemui.statusbar.notification.collection.render;

import android.content.Context;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.PipelineDumpable;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;
import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator;
import com.android.systemui.statusbar.notification.icon.IconManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import dagger.Lazy;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Provider;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleBarn implements PipelineDumpable {
    public final DaggerReferenceGlobalRootComponent.BundleRowComponentFactory bundleRowComponentFactory;
    public final Context context;
    public final IconManager iconManager;
    public final Map keyToControllerMap = new LinkedHashMap();
    public final NotificationListContainer listContainer;
    public final Lazy presenterLazy;
    public final DaggerReferenceGlobalRootComponent.ExpandableNotificationRowComponentBuilder rowComponent;
    public final Provider rowInflaterTaskProvider;

    public BundleBarn(DaggerReferenceGlobalRootComponent.ExpandableNotificationRowComponentBuilder expandableNotificationRowComponentBuilder, DaggerReferenceGlobalRootComponent.BundleRowComponentFactory bundleRowComponentFactory, dagger.internal.Provider provider, NotificationListContainer notificationListContainer, Context context, Lazy lazy, IconManager iconManager) {
        this.rowComponent = expandableNotificationRowComponentBuilder;
        this.bundleRowComponentFactory = bundleRowComponentFactory;
        this.rowInflaterTaskProvider = provider;
        this.listContainer = notificationListContainer;
        this.context = context;
        this.presenterLazy = lazy;
        this.iconManager = iconManager;
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public final void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump(Integer.valueOf(this.keyToControllerMap.size()), "trackedBundleCount");
        if (this.keyToControllerMap.isEmpty()) {
            pipelineDumper.println("No bundles tracked.");
            return;
        }
        pipelineDumper.println("Bundle Inflation States:");
        for (Map.Entry entry : this.keyToControllerMap.entrySet()) {
            String str = (String) entry.getKey();
            pipelineDumper.dump(((ExpandableNotificationRowController) entry.getValue()) == null ? "INFLATING" : ContentInViewNode$Request$$ExternalSyntheticOutline0.m("INFLATED (Controller: ", Reflection.getOrCreateKotlinClass(ExpandableNotificationRowController.class).getSimpleName(), ")"), "Bundle key:" + str);
        }
    }

    public final ExpandableNotificationRowController requireNodeController(BundleEntry bundleEntry) {
        String str = BundleCoordinator.debugBundleAppName;
        ExpandableNotificationRowController expandableNotificationRowController = (ExpandableNotificationRowController) this.keyToControllerMap.get(bundleEntry.key);
        if (expandableNotificationRowController != null) {
            return expandableNotificationRowController;
        }
        throw new IllegalStateException(("No view has been registered for bundle: " + bundleEntry.key).toString());
    }
}
