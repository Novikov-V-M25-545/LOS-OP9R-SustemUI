package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.collection.provider.NotificationDismissibilityProviderImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DismissibilityCoordinator implements Coordinator {
    public KeyguardStateController keyguardStateController;
    public NotificationDismissibilityProviderImpl provider;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.DismissibilityCoordinator$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeRenderListListener {
        public /* synthetic */ DismissibilityCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
        public final void onBeforeRenderList$1(List list) {
            DismissibilityCoordinator dismissibilityCoordinator = this.$tmp0;
            boolean z = !dismissibilityCoordinator.keyguardStateController.isUnlocked();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            DismissibilityCoordinator.markNonDismissibleEntries(linkedHashSet, list, z);
            NotificationDismissibilityProviderImpl notificationDismissibilityProviderImpl = dismissibilityCoordinator.provider;
            synchronized (notificationDismissibilityProviderImpl) {
                notificationDismissibilityProviderImpl.nonDismissableEntryKeys = CollectionsKt.toSet(linkedHashSet);
            }
        }
    }

    public static boolean markNonDismissibleEntries(Set set, List list, boolean z) {
        Iterator it = list.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof BundleEntry) {
                if (markNonDismissibleEntries(set, ((BundleEntry) pipelineEntry).children, z)) {
                    set.add(pipelineEntry.key);
                    z2 = true;
                }
            } else {
                if (!(pipelineEntry instanceof ListEntry)) {
                    throw new NoWhenBranchMatchedException();
                }
                NotificationEntry representativeEntry = ((ListEntry) pipelineEntry).getRepresentativeEntry();
                if (representativeEntry != null && (representativeEntry.mSbn.isNonDismissable() || (representativeEntry.mSbn.isOngoing() && z))) {
                    set.add(representativeEntry.key);
                    z2 = true;
                }
                if (pipelineEntry instanceof GroupEntry) {
                    GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                    if (markNonDismissibleEntries(set, groupEntry.mUnmodifiableChildren, z)) {
                        NotificationEntry notificationEntry = groupEntry.mSummary;
                        if (notificationEntry != null) {
                            set.add(notificationEntry.key);
                        }
                        z2 = true;
                    }
                }
            }
        }
        return z2;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeRenderListListener(anonymousClass1);
    }
}
