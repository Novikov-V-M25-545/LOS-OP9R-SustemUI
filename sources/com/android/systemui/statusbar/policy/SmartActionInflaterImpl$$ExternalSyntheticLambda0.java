package com.android.systemui.statusbar.policy;

import android.app.Notification;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.systemui.statusbar.NotificationClickNotifier;
import com.android.systemui.statusbar.NotificationClickNotifier$onNotificationActionClick$1;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.provider.NotificationVisibilityProviderImpl;
import com.android.systemui.statusbar.policy.SmartReplyView;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmartActionInflaterImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SmartActionInflaterImpl f$0;
    public /* synthetic */ NotificationEntry f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Notification.Action f$3;
    public /* synthetic */ SmartReplyView.SmartActions f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SmartActionInflaterImpl smartActionInflaterImpl = this.f$0;
        NotificationEntry notificationEntry = this.f$1;
        int i = this.f$2;
        Notification.Action action = this.f$3;
        SmartReplyView.SmartActions smartActions = this.f$4;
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
        return Unit.INSTANCE;
    }
}
