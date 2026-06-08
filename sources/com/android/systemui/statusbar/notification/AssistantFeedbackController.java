package com.android.systemui.statusbar.notification;

import android.R;
import android.os.Handler;
import android.provider.DeviceConfig;
import android.service.notification.NotificationListenerService;
import android.util.SparseArray;
import com.android.systemui.util.DeviceConfigProxy;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AssistantFeedbackController {
    public volatile boolean mFeedbackEnabled;
    public final Handler mHandler;
    public final SparseArray mIcons;
    public final AnonymousClass1 mPropertiesChangedListener;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.AssistantFeedbackController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DeviceConfig.OnPropertiesChangedListener {
        public /* synthetic */ AssistantFeedbackController this$0;

        public final void onPropertiesChanged(DeviceConfig.Properties properties) {
            if (properties.getKeyset().contains("enable_nas_feedback")) {
                this.this$0.mFeedbackEnabled = properties.getBoolean("enable_nas_feedback", false);
            }
        }
    }

    public AssistantFeedbackController(Handler handler, DeviceConfigProxy deviceConfigProxy) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPropertiesChangedListener = anonymousClass1;
        this.mHandler = handler;
        deviceConfigProxy.getClass();
        this.mFeedbackEnabled = DeviceConfig.getBoolean("systemui", "enable_nas_feedback", false);
        AssistantFeedbackController$$ExternalSyntheticLambda0 assistantFeedbackController$$ExternalSyntheticLambda0 = new AssistantFeedbackController$$ExternalSyntheticLambda0();
        assistantFeedbackController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        DeviceConfig.addOnPropertiesChangedListener("systemui", assistantFeedbackController$$ExternalSyntheticLambda0, anonymousClass1);
        SparseArray sparseArray = new SparseArray(4);
        this.mIcons = sparseArray;
        sparseArray.set(1, new FeedbackIcon(R.drawable.ic_fingerprint, R.string.notification_title));
        sparseArray.set(2, new FeedbackIcon(R.drawable.ic_go_search_api_holo_dark, R.string.notification_verified_content_description));
        sparseArray.set(3, new FeedbackIcon(R.drawable.ic_go_search_api_holo_light, R.string.notification_title_long_running_fgs));
        sparseArray.set(4, new FeedbackIcon(R.drawable.ic_folder_24dp, R.string.notification_title_abusive_bg_apps));
    }

    public final int getFeedbackStatus(NotificationListenerService.Ranking ranking) {
        if (!this.mFeedbackEnabled) {
            return 0;
        }
        int importance = ranking.getChannel().getImportance();
        int importance2 = ranking.getImportance();
        if (importance < 3 && importance2 >= 3) {
            return 1;
        }
        if (importance >= 3 && importance2 < 3) {
            return 2;
        }
        if (importance < importance2 || ranking.getRankingAdjustment() == 1) {
            return 3;
        }
        return (importance > importance2 || ranking.getRankingAdjustment() == -1) ? 4 : 0;
    }
}
