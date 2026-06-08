package com.android.systemui.statusbar.notification.collection.render;

import android.view.View;
import com.android.systemui.statusbar.notification.collection.PipelineDumpable;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.util.Assert;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RootNodeController implements NodeController, PipelineDumpable {
    public NotificationListContainer listContainer;
    public View view;

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void addChildAt(NodeController nodeController, int i) {
        NotificationListContainer notificationListContainer = this.listContainer;
        View view = nodeController.getView();
        NotificationStackScrollLayout notificationStackScrollLayout = ((NotificationStackScrollLayoutController.NotificationListContainerImpl) notificationListContainer).this$0.mView;
        notificationStackScrollLayout.getClass();
        Assert.isMainThread();
        if (view.getParent() != null && (view instanceof ExpandableView)) {
            ((ExpandableView) view).removeFromTransientContainerForAdditionTo(notificationStackScrollLayout);
        }
        notificationStackScrollLayout.addView(view, i);
        notificationStackScrollLayout.mSpeedBumpIndexDirty = true;
        notificationListContainer.getClass();
        View view2 = nodeController.getView();
        ExpandableNotificationRow expandableNotificationRow = view2 instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) view2 : null;
        if (expandableNotificationRow != null) {
            expandableNotificationRow.mChangingPosition = false;
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public final void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump(this.listContainer, "listContainer");
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final View getChildAt(int i) {
        return ((NotificationStackScrollLayoutController.NotificationListContainerImpl) this.listContainer).this$0.mView.getChildAt(i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final int getChildCount() {
        return ((NotificationStackScrollLayoutController.NotificationListContainerImpl) this.listContainer).this$0.mView.getChildCount();
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final String getNodeLabel() {
        return "<root>";
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final View getView() {
        return this.view;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void moveChildTo(NodeController nodeController, int i) {
        NotificationListContainer notificationListContainer = this.listContainer;
        ((NotificationStackScrollLayoutController.NotificationListContainerImpl) notificationListContainer).this$0.mView.changeViewPosition((ExpandableView) nodeController.getView(), i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final boolean offerToKeepInParentForAnimation() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void removeChild(NodeController nodeController, boolean z) {
        NotificationListContainer notificationListContainer = this.listContainer;
        if (z) {
            NotificationStackScrollLayout notificationStackScrollLayout = ((NotificationStackScrollLayoutController.NotificationListContainerImpl) notificationListContainer).this$0.mView;
            notificationStackScrollLayout.getClass();
            Assert.isMainThread();
            notificationStackScrollLayout.mChildTransferInProgress = true;
            View view = nodeController.getView();
            ExpandableNotificationRow expandableNotificationRow = view instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) view : null;
            if (expandableNotificationRow != null) {
                expandableNotificationRow.mChangingPosition = true;
            }
        }
        View view2 = nodeController.getView();
        NotificationStackScrollLayoutController.NotificationListContainerImpl notificationListContainerImpl = (NotificationStackScrollLayoutController.NotificationListContainerImpl) notificationListContainer;
        NotificationStackScrollLayout notificationStackScrollLayout2 = notificationListContainerImpl.this$0.mView;
        notificationStackScrollLayout2.getClass();
        Assert.isMainThread();
        notificationStackScrollLayout2.removeView(view2);
        notificationStackScrollLayout2.mSpeedBumpIndexDirty = true;
        if (z) {
            NotificationStackScrollLayout notificationStackScrollLayout3 = notificationListContainerImpl.this$0.mView;
            notificationStackScrollLayout3.getClass();
            Assert.isMainThread();
            notificationStackScrollLayout3.mChildTransferInProgress = false;
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final boolean removeFromParentIfKeptForAnimation() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void resetKeepInParentForAnimation() {
    }
}
