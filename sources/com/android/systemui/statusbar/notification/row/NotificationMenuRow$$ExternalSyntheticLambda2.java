package com.android.systemui.statusbar.notification.row;

import android.app.NotificationManager;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationMenuRow$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ NotificationMenuRow f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List attachedChildren;
        NotificationMenuRow notificationMenuRow = this.f$0;
        Integer num = (Integer) obj;
        Boolean bool = (Boolean) obj2;
        notificationMenuRow.getClass();
        try {
            ((NotificationManager) notificationMenuRow.mContext.getSystemService(NotificationManager.class)).setAssistantClassificationTypeState(num.intValue(), bool.booleanValue());
            if (!bool.booleanValue() && (attachedChildren = notificationMenuRow.mParent.getAttachedChildren()) != null) {
                Iterator it = attachedChildren.iterator();
                while (it.hasNext()) {
                    ((ExpandableNotificationRow) it.next()).mEntryAdapter.onBundleDisabledForEntry();
                }
            }
        } catch (Exception e) {
            Log.e("NotificationMenuRow", "Couldn't set bundle state", e);
        }
        return Unit.INSTANCE;
    }
}
