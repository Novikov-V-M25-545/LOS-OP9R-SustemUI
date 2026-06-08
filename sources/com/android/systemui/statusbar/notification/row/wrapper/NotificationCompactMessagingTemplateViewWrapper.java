package com.android.systemui.statusbar.notification.row.wrapper;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import com.android.internal.widget.CachingIconView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationCompactMessagingTemplateViewWrapper extends NotificationCompactHeadsUpTemplateViewWrapper {
    public ViewGroup compactMessagingView;
    public CachingIconView conversationIconView;
    public View expandBtn;
    public View facePileBottom;
    public View facePileBottomBg;
    public View facePileTop;
    public View headerTextSecondary;
    public View subText;
    public View titleView;

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper, com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public final void onContentUpdated(ExpandableNotificationRow expandableNotificationRow) {
        this.conversationIconView = this.compactMessagingView.requireViewById(R.id.conversation_face_pile_top);
        this.titleView = this.compactMessagingView.findViewById(R.id.title);
        this.headerTextSecondary = this.compactMessagingView.findViewById(R.id.hardware);
        this.subText = this.compactMessagingView.findViewById(R.id.hard_keyboard_section);
        this.facePileTop = this.compactMessagingView.findViewById(R.id.conversation_face_pile_bottom);
        this.facePileBottom = this.compactMessagingView.findViewById(R.id.controlScreen_title);
        this.facePileBottomBg = this.compactMessagingView.findViewById(R.id.conversation_face_pile);
        this.expandBtn = this.compactMessagingView.requireViewById(R.id.expandChallengeHandle);
        super.onContentUpdated(expandableNotificationRow);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper, com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper
    public final void updateTransformedTypes() {
        super.updateTransformedTypes();
        addViewsTransformingToSimilar(this.conversationIconView, this.titleView, this.headerTextSecondary, this.subText, this.facePileTop, this.facePileBottom, this.facePileBottomBg, this.expandBtn);
    }
}
