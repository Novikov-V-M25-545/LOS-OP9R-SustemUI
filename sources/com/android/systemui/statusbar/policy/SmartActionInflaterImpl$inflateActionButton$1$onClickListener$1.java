package com.android.systemui.statusbar.policy;

import android.app.Notification;
import android.app.PendingIntent;
import android.view.View;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.NotificationClickNotifier;
import com.android.systemui.statusbar.NotificationClickNotifier$onNotificationActionClick$1;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.provider.NotificationVisibilityProviderImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.policy.SmartReplyView;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SmartActionInflaterImpl$inflateActionButton$1$onClickListener$1 implements View.OnClickListener {
    public /* synthetic */ Notification.Action $action;
    public /* synthetic */ int $actionIndex;
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ SmartReplyView.SmartActions $smartActions;
    public /* synthetic */ SmartActionInflaterImpl this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SmartActionInflaterImpl smartActionInflaterImpl = this.this$0;
        NotificationEntry notificationEntry = this.$entry;
        SmartReplyView.SmartActions smartActions = this.$smartActions;
        int i = this.$actionIndex;
        Notification.Action action = this.$action;
        if (!smartActions.fromAssistant || 11 != action.getSemanticAction()) {
            ActivityStarter activityStarter = smartActionInflaterImpl.activityStarter;
            PendingIntent pendingIntent = action.actionIntent;
            ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
            SmartActionInflaterImpl$$ExternalSyntheticLambda0 smartActionInflaterImpl$$ExternalSyntheticLambda0 = new SmartActionInflaterImpl$$ExternalSyntheticLambda0();
            smartActionInflaterImpl$$ExternalSyntheticLambda0.f$0 = smartActionInflaterImpl;
            smartActionInflaterImpl$$ExternalSyntheticLambda0.f$1 = notificationEntry;
            smartActionInflaterImpl$$ExternalSyntheticLambda0.f$2 = i;
            smartActionInflaterImpl$$ExternalSyntheticLambda0.f$3 = action;
            smartActionInflaterImpl$$ExternalSyntheticLambda0.f$4 = smartActions;
            VarHandle.storeStoreFence();
            ThreadPoolExecutor threadPoolExecutor = SmartReplyStateInflaterKt.iconTaskThreadPool;
            SmartReplyStateInflaterKt$startPendingIntentDismissingKeyguard$1 smartReplyStateInflaterKt$startPendingIntentDismissingKeyguard$1 = new SmartReplyStateInflaterKt$startPendingIntentDismissingKeyguard$1();
            smartReplyStateInflaterKt$startPendingIntentDismissingKeyguard$1.$tmp0 = smartActionInflaterImpl$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            activityStarter.startPendingIntentDismissingKeyguard(pendingIntent, smartReplyStateInflaterKt$startPendingIntentDismissingKeyguard$1, expandableNotificationRow);
            return;
        }
        ExpandableNotificationRow expandableNotificationRow2 = notificationEntry.row;
        expandableNotificationRow2.doSmartActionClick(((int) expandableNotificationRow2.getX()) / 2, ((int) notificationEntry.row.getY()) / 2);
        SmartReplyController smartReplyController = smartActionInflaterImpl.smartReplyController;
        boolean z = smartActions.fromAssistant;
        NotificationVisibility notificationVisibilityObtain = ((NotificationVisibilityProviderImpl) smartReplyController.mVisibilityProvider).obtain(notificationEntry);
        NotificationClickNotifier notificationClickNotifier = smartReplyController.mClickNotifier;
        String str = notificationEntry.key;
        Executor executor = notificationClickNotifier.backgroundExecutor;
        NotificationClickNotifier$onNotificationActionClick$1 notificationClickNotifier$onNotificationActionClick$1 = new NotificationClickNotifier$onNotificationActionClick$1();
        notificationClickNotifier$onNotificationActionClick$1.this$0 = notificationClickNotifier;
        notificationClickNotifier$onNotificationActionClick$1.$key = str;
        notificationClickNotifier$onNotificationActionClick$1.$actionIndex = i;
        notificationClickNotifier$onNotificationActionClick$1.$action = action;
        notificationClickNotifier$onNotificationActionClick$1.$visibility = notificationVisibilityObtain;
        notificationClickNotifier$onNotificationActionClick$1.$generatedByAssistant = z;
        VarHandle.storeStoreFence();
        executor.execute(notificationClickNotifier$onNotificationActionClick$1);
    }
}
