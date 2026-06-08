package com.android.systemui.media.controls.domain.pipeline;

import android.app.PendingIntent;
import com.android.systemui.media.controls.shared.model.MediaNotificationAction;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaActionsKt$getNotificationActions$1$runnable$1$1 implements Runnable {
    public /* synthetic */ MediaNotificationAction $action;
    public /* synthetic */ PendingIntent $actionIntent;
    public /* synthetic */ ActivityStarter $activityStarter;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.MediaActionsKt$getNotificationActions$1$runnable$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ MediaNotificationAction $action;

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            return MediaActionsKt.access$sendPendingIntent(this.$action.actionIntent);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$actionIntent.isActivity()) {
            this.$activityStarter.startPendingIntentDismissingKeyguard(this.$action.actionIntent);
            return;
        }
        MediaNotificationAction mediaNotificationAction = this.$action;
        if (!mediaNotificationAction.isAuthenticationRequired) {
            MediaActionsKt.access$sendPendingIntent(this.$actionIntent);
            return;
        }
        ActivityStarter activityStarter = this.$activityStarter;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$action = mediaNotificationAction;
        VarHandle.storeStoreFence();
        activityStarter.dismissKeyguardThenExecute(anonymousClass1, AnonymousClass2.INSTANCE, true);
    }

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.pipeline.MediaActionsKt$getNotificationActions$1$runnable$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // java.lang.Runnable
        public final void run() {
        }
    }
}
