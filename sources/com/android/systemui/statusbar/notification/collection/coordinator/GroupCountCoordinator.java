package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.ArrayMap;
import android.util.Log;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderGroupListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GroupCountCoordinator implements Coordinator {
    public ArrayMap untruncatedChildCounts;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.GroupCountCoordinator$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeFinalizeFilterListener {
        public /* synthetic */ GroupCountCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener
        public final void onBeforeFinalizeFilter(List list) {
            GroupCountCoordinator groupCountCoordinator = this.$tmp0;
            groupCountCoordinator.untruncatedChildCounts.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PipelineEntry pipelineEntry = (PipelineEntry) it.next();
                if (pipelineEntry instanceof GroupEntry) {
                    GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                    groupCountCoordinator.untruncatedChildCounts.put(groupEntry, Integer.valueOf(groupEntry.mUnmodifiableChildren.size()));
                } else if (pipelineEntry instanceof BundleEntry) {
                    for (ListEntry listEntry : ((BundleEntry) pipelineEntry).children) {
                        if (listEntry instanceof GroupEntry) {
                            GroupEntry groupEntry2 = (GroupEntry) listEntry;
                            groupCountCoordinator.untruncatedChildCounts.put(groupEntry2, Integer.valueOf(groupEntry2.mUnmodifiableChildren.size()));
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.GroupCountCoordinator$attach$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass2 implements OnAfterRenderGroupListener {
        public /* synthetic */ GroupCountCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderGroupListener
        public final void onAfterRenderGroup(GroupEntry groupEntry, ExpandableNotificationRowController expandableNotificationRowController) {
            Integer num = (Integer) this.$tmp0.untruncatedChildCounts.get(groupEntry);
            if (num == null) {
                throw new IllegalStateException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("No untruncated child count for group: ", groupEntry.key).toString());
            }
            int iIntValue = num.intValue();
            ExpandableNotificationRow expandableNotificationRow = expandableNotificationRowController.mView;
            if (!expandableNotificationRow.mIsSummaryWithChildren) {
                Log.w("NotifRowController", "Called setUntruncatedChildCount(" + iIntValue + ") on a leaf row");
                return;
            }
            if (expandableNotificationRow.mChildrenContainer == null) {
                expandableNotificationRow.mChildrenContainerStub.inflate();
            }
            NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
            notificationChildrenContainer.mUntruncatedChildCount = iIntValue;
            notificationChildrenContainer.updateGroupOverflow();
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeFinalizeFilterListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.mRenderStageManager.onAfterRenderGroupListeners.add(anonymousClass2);
    }
}
