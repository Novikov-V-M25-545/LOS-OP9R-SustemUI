package com.android.systemui.statusbar.notification.icon.domain.interactor;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ NotificationIconsInteractor f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ String f$7;
    public /* synthetic */ String f$8;
    public /* synthetic */ boolean f$9;

    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r11) {
        /*
            r10 = this;
            com.android.systemui.statusbar.notification.icon.domain.interactor.NotificationIconsInteractor r0 = r10.f$0
            boolean r1 = r10.f$1
            boolean r2 = r10.f$2
            boolean r3 = r10.f$3
            boolean r4 = r10.f$4
            boolean r5 = r10.f$5
            boolean r6 = r10.f$6
            java.lang.String r7 = r10.f$7
            java.lang.String r8 = r10.f$8
            boolean r10 = r10.f$9
            com.android.systemui.statusbar.notification.shared.ActiveNotificationModel r11 = (com.android.systemui.statusbar.notification.shared.ActiveNotificationModel) r11
            r0.getClass()
            r9 = 0
            if (r1 == 0) goto L25
            java.lang.String r1 = r11.key
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r1 == 0) goto L25
            goto L70
        L25:
            if (r2 != 0) goto L2c
            boolean r1 = r11.isAmbient
            if (r1 == 0) goto L2c
            goto L6f
        L2c:
            if (r3 != 0) goto L33
            boolean r1 = r11.isSilent
            if (r1 == 0) goto L33
            goto L6f
        L33:
            if (r4 != 0) goto L3a
            boolean r1 = r11.isRowDismissed
            if (r1 == 0) goto L3a
            goto L6f
        L3a:
            if (r5 != 0) goto L41
            boolean r1 = r11.isLastMessageFromReply
            if (r1 == 0) goto L41
            goto L6f
        L41:
            if (r2 != 0) goto L48
            boolean r1 = r11.isSuppressedFromStatusBar
            if (r1 == 0) goto L48
            goto L6f
        L48:
            if (r6 != 0) goto L51
            boolean r1 = r11.isPulsing
            if (r1 == 0) goto L51
            if (r10 != 0) goto L51
            goto L6f
        L51:
            java.lang.String r10 = r11.key
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r8)
            if (r10 == 0) goto L5a
            goto L6f
        L5a:
            java.util.Optional r10 = r0.bubbles
            java.lang.Object r10 = r10.orElse(r9)
            com.android.wm.shell.bubbles.Bubbles r10 = (com.android.wm.shell.bubbles.Bubbles) r10
            if (r10 == 0) goto L70
            java.lang.String r0 = r11.key
            com.android.wm.shell.bubbles.BubbleController$BubblesImpl r10 = (com.android.wm.shell.bubbles.BubbleController.BubblesImpl) r10
            boolean r10 = r10.isBubbleExpanded(r0)
            r0 = 1
            if (r10 != r0) goto L70
        L6f:
            r11 = r9
        L70:
            if (r11 == 0) goto L86
            java.lang.String r2 = r11.groupKey
            if (r2 == 0) goto L86
            com.android.systemui.statusbar.notification.icon.domain.interactor.ActiveNotificationIconModel r0 = new com.android.systemui.statusbar.notification.icon.domain.interactor.ActiveNotificationIconModel
            java.lang.String r1 = r11.key
            android.graphics.drawable.Icon r3 = r11.shelfIcon
            android.graphics.drawable.Icon r4 = r11.statusBarIcon
            android.graphics.drawable.Icon r5 = r11.aodIcon
            boolean r6 = r11.isAmbient
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        L86:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.icon.domain.interactor.NotificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.invoke(java.lang.Object):java.lang.Object");
    }
}
