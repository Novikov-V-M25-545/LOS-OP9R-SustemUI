package com.android.systemui.statusbar.notification.collection.render;

import com.android.systemui.statusbar.notification.NotificationSectionsFeatureManager;
import com.android.systemui.statusbar.notification.OnboardingAffordanceManager;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.provider.SectionHeaderVisibilityProvider;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NodeSpecBuilder {
    public BundleBarn bundleBarn;
    public OnboardingAffordanceManager bundleOnboardingAffordanceManager;
    public Set lastSections;
    public NodeSpecBuilderLogger logger;
    public MediaContainerController mediaContainerController;
    public SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider;
    public NotificationSectionsFeatureManager sectionsFeatureManager;
    public OnboardingAffordanceManager summaryOnboardingAffordanceManager;
    public NotifViewBarn viewBarn;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016e  */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.systemui.statusbar.notification.collection.render.NodeSpecImpl buildNodeSpec(com.android.systemui.statusbar.notification.collection.render.NodeController r21, java.util.List r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.render.NodeSpecBuilder.buildNodeSpec(com.android.systemui.statusbar.notification.collection.render.NodeController, java.util.List):com.android.systemui.statusbar.notification.collection.render.NodeSpecImpl");
    }

    public final NodeSpecImpl buildNotifNode(NodeSpecImpl nodeSpecImpl, PipelineEntry pipelineEntry) {
        NotifViewBarn notifViewBarn = this.viewBarn;
        if (pipelineEntry instanceof NotificationEntry) {
            return new NodeSpecImpl(nodeSpecImpl, notifViewBarn.requireNodeController(pipelineEntry));
        }
        if (!(pipelineEntry instanceof GroupEntry)) {
            if (!(pipelineEntry instanceof BundleEntry)) {
                throw new RuntimeException("Unexpected entry: " + pipelineEntry);
            }
            BundleEntry bundleEntry = (BundleEntry) pipelineEntry;
            NodeSpecImpl nodeSpecImpl2 = new NodeSpecImpl(nodeSpecImpl, this.bundleBarn.requireNodeController(bundleEntry));
            Iterator it = bundleEntry.children.iterator();
            while (it.hasNext()) {
                nodeSpecImpl2.children.add(buildNotifNode(nodeSpecImpl2, (ListEntry) it.next()));
            }
            return nodeSpecImpl2;
        }
        GroupEntry groupEntry = (GroupEntry) pipelineEntry;
        NotificationEntry notificationEntry = groupEntry.mSummary;
        if (notificationEntry == null) {
            throw new IllegalStateException("Required value was null.");
        }
        NodeSpecImpl nodeSpecImpl3 = new NodeSpecImpl(nodeSpecImpl, notifViewBarn.requireNodeController(notificationEntry));
        for (NotificationEntry notificationEntry2 : groupEntry.mUnmodifiableChildren) {
            List list = nodeSpecImpl3.children;
            notificationEntry2.getClass();
            list.add(buildNotifNode(nodeSpecImpl3, notificationEntry2));
        }
        return nodeSpecImpl3;
    }
}
