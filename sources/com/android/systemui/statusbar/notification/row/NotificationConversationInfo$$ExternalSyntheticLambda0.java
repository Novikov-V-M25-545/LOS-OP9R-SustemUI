package com.android.systemui.statusbar.notification.row;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.RemoteViews;
import com.android.systemui.people.widget.PeopleSpaceWidgetManager;
import com.android.systemui.people.widget.PeopleSpaceWidgetPinnedReceiver;
import com.android.systemui.people.widget.PeopleSpaceWidgetProvider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationConversationInfo$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationConversationInfo f$0;

    public /* synthetic */ NotificationConversationInfo$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        NotificationConversationInfo notificationConversationInfo = this.f$0;
        switch (i) {
            case 0:
                int i2 = NotificationConversationInfo.$r8$clinit;
                notificationConversationInfo.setSelectedAction(2);
                notificationConversationInfo.updateToggleActions(notificationConversationInfo.mSelectedAction, true);
                break;
            case 1:
                int i3 = NotificationConversationInfo.$r8$clinit;
                notificationConversationInfo.setSelectedAction(0);
                notificationConversationInfo.updateToggleActions(notificationConversationInfo.mSelectedAction, true);
                break;
            case 2:
                int i4 = NotificationConversationInfo.$r8$clinit;
                notificationConversationInfo.setSelectedAction(4);
                notificationConversationInfo.updateToggleActions(notificationConversationInfo.mSelectedAction, true);
                break;
            default:
                notificationConversationInfo.mPressedApply = true;
                if (notificationConversationInfo.mSelectedAction == 2 && notificationConversationInfo.getPriority() != notificationConversationInfo.mSelectedAction) {
                    notificationConversationInfo.mShadeController.animateCollapseShade(0);
                    if (notificationConversationInfo.mUm.isSameProfileGroup(0, notificationConversationInfo.mSbn.getNormalizedUserId())) {
                        PeopleSpaceWidgetManager peopleSpaceWidgetManager = notificationConversationInfo.mPeopleSpaceWidgetManager;
                        ShortcutInfo shortcutInfo = notificationConversationInfo.mShortcutInfo;
                        Bundle bundle = new Bundle();
                        if (!peopleSpaceWidgetManager.mAppWidgetManagerOptional.isEmpty()) {
                            RemoteViews preview = peopleSpaceWidgetManager.getPreview(shortcutInfo.getId(), shortcutInfo.getUserHandle(), shortcutInfo.getPackage(), bundle);
                            if (preview == null) {
                                Log.w("PeopleSpaceWidgetMgr", "Skipping pinning widget: no tile for shortcutId: " + shortcutInfo.getId());
                            } else {
                                Bundle bundle2 = new Bundle();
                                bundle2.putParcelable("appWidgetPreview", preview);
                                Context context = peopleSpaceWidgetManager.mContext;
                                int i5 = PeopleSpaceWidgetPinnedReceiver.$r8$clinit;
                                Intent intentAddFlags = new Intent(context, (Class<?>) PeopleSpaceWidgetPinnedReceiver.class).addFlags(268435456);
                                intentAddFlags.putExtra("android.intent.extra.shortcut.ID", shortcutInfo.getId());
                                intentAddFlags.putExtra("android.intent.extra.USER_ID", shortcutInfo.getUserId());
                                intentAddFlags.putExtra("android.intent.extra.PACKAGE_NAME", shortcutInfo.getPackage());
                                ((AppWidgetManager) peopleSpaceWidgetManager.mAppWidgetManagerOptional.get()).requestPinAppWidget(new ComponentName(peopleSpaceWidgetManager.mContext, (Class<?>) PeopleSpaceWidgetProvider.class), bundle2, PendingIntent.getBroadcast(context, 0, intentAddFlags, 167772160));
                            }
                        }
                    }
                }
                notificationConversationInfo.mGutsContainer.closeControls(view, true);
                break;
        }
    }
}
