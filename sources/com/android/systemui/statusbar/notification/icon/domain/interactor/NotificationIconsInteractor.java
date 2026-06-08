package com.android.systemui.statusbar.notification.icon.domain.interactor;

import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationListRepository;
import com.android.systemui.statusbar.notification.data.repository.NotificationsKeyguardViewStateRepository;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationIconInteractor;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.AODPromotedNotificationInteractor;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationEntryModel;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationGroupModel;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationIconsInteractor {
    public final ActiveNotificationListRepository activeNotificationsRepository;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 aodPromotedKeyToHide;
    public final Optional bubbles;
    public final HeadsUpNotificationIconInteractor headsUpNotificationIconInteractor;
    public final NotificationsKeyguardViewStateRepository keyguardViewStateRepository;

    public NotificationIconsInteractor(ActiveNotificationListRepository activeNotificationListRepository, Optional optional, HeadsUpNotificationIconInteractor headsUpNotificationIconInteractor, AODPromotedNotificationInteractor aODPromotedNotificationInteractor, NotificationsKeyguardViewStateRepository notificationsKeyguardViewStateRepository) {
        this.activeNotificationsRepository = activeNotificationListRepository;
        this.bubbles = optional;
        this.headsUpNotificationIconInteractor = headsUpNotificationIconInteractor;
        this.keyguardViewStateRepository = notificationsKeyguardViewStateRepository;
        this.aodPromotedKeyToHide = FlowKt.flowCombine(aODPromotedNotificationInteractor.content, aODPromotedNotificationInteractor.isPresent, new NotificationIconsInteractor$aodPromotedKeyToHide$1(3, null));
    }

    public static boolean areAllChildrenSuppressed(List list) {
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ActiveNotificationEntryModel activeNotificationEntryModel = (ActiveNotificationEntryModel) it.next();
            if ((activeNotificationEntryModel instanceof ActiveNotificationModel) && !((ActiveNotificationModel) activeNotificationEntryModel).isSuppressedFromStatusBar) {
                return false;
            }
            if ((activeNotificationEntryModel instanceof ActiveNotificationGroupModel) && !areAllChildrenSuppressed(((ActiveNotificationGroupModel) activeNotificationEntryModel).children)) {
                return false;
            }
        }
        return true;
    }

    public static FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 filteredNotifSet$default(NotificationIconsInteractor notificationIconsInteractor, boolean z, boolean z2, int i) {
        boolean z3 = (i & 1) == 0;
        boolean z4 = (i & 2) != 0;
        boolean z5 = (i & 4) != 0 ? true : z;
        boolean z6 = (i & 8) != 0;
        boolean z7 = (i & 16) != 0;
        boolean z8 = (i & 32) != 0 ? true : z2;
        return FlowKt.combine(notificationIconsInteractor.activeNotificationsRepository.activeNotifications, notificationIconsInteractor.headsUpNotificationIconInteractor.isolatedNotification, (i & 64) != 0 ? FlowKt.flowOf(null) : notificationIconsInteractor.aodPromotedKeyToHide, notificationIconsInteractor.keyguardViewStateRepository.areNotificationsFullyHidden, new NotificationIconsInteractor$filteredNotifSet$1(notificationIconsInteractor, z4, z5, z3, z6, z7, z8, null));
    }
}
