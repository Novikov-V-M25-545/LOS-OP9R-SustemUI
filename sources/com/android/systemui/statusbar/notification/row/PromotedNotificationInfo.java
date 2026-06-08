package com.android.systemui.statusbar.notification.row;

import android.app.INotificationManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.statusbar.notification.AssistantFeedbackController;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.PackageDemotionInteractor;
import com.android.systemui.statusbar.notification.row.NotificationInfo;
import com.android.systemui.statusbar.notification.row.icon.AppIconProvider;
import com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProvider;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class PromotedNotificationInfo extends NotificationInfo {
    public static final /* synthetic */ int $r8$clinit = 0;
    public INotificationManager mNotificationManager;
    public PackageDemotionInteractor mPackageDemotionInteractor;
    public UiEventLogger mUiEventLogger;

    public PromotedNotificationInfo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationInfo
    public final void bindNotification(PackageManager packageManager, INotificationManager iNotificationManager, AppIconProvider appIconProvider, NotificationIconStyleProvider notificationIconStyleProvider, OnUserInteractionCallbackImpl onUserInteractionCallbackImpl, ChannelEditorDialogController channelEditorDialogController, PackageDemotionInteractor packageDemotionInteractor, String str, NotificationListenerService.Ranking ranking, StatusBarNotification statusBarNotification, EntryAdapter entryAdapter, NotificationInfo.OnSettingsClickListener onSettingsClickListener, NotificationGutsManager$$ExternalSyntheticLambda3 notificationGutsManager$$ExternalSyntheticLambda3, NotificationGutsManager$$ExternalSyntheticLambda2 notificationGutsManager$$ExternalSyntheticLambda2, UiEventLogger uiEventLogger, boolean z, boolean z2, boolean z3, boolean z4, AssistantFeedbackController assistantFeedbackController, MetricsLogger metricsLogger, ExpandableNotificationRow$$ExternalSyntheticLambda4 expandableNotificationRow$$ExternalSyntheticLambda4) {
        super.bindNotification(packageManager, iNotificationManager, appIconProvider, notificationIconStyleProvider, onUserInteractionCallbackImpl, channelEditorDialogController, packageDemotionInteractor, str, ranking, statusBarNotification, entryAdapter, onSettingsClickListener, notificationGutsManager$$ExternalSyntheticLambda3, notificationGutsManager$$ExternalSyntheticLambda2, uiEventLogger, z, z2, z3, z4, assistantFeedbackController, metricsLogger, expandableNotificationRow$$ExternalSyntheticLambda4);
        this.mNotificationManager = iNotificationManager;
        this.mPackageDemotionInteractor = packageDemotionInteractor;
        this.mUiEventLogger = uiEventLogger;
        TextView textView = (TextView) findViewById(R.id.promoted_demote);
        PromotedNotificationInfo$$ExternalSyntheticLambda0 promotedNotificationInfo$$ExternalSyntheticLambda0 = new PromotedNotificationInfo$$ExternalSyntheticLambda0();
        promotedNotificationInfo$$ExternalSyntheticLambda0.f$0 = this;
        promotedNotificationInfo$$ExternalSyntheticLambda0.f$1 = str;
        promotedNotificationInfo$$ExternalSyntheticLambda0.f$2 = statusBarNotification;
        VarHandle.storeStoreFence();
        textView.setOnClickListener(promotedNotificationInfo$$ExternalSyntheticLambda0);
        textView.setVisibility(textView.hasOnClickListeners() ? 0 : 8);
        Resources resources = ((LinearLayout) this).mContext.getResources();
        String string = resources.getString(R.string.notification_inline_disable_promotion);
        Drawable drawable = ((LinearLayout) this).mContext.getDrawable(R.drawable.ic_keep_off);
        drawable.setTint(((LinearLayout) this).mContext.getColor(android.R.color.materialColorSecondary));
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_demote_button_icon_size);
        drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        ImageSpan imageSpan = new ImageSpan(drawable, 2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append("  ", imageSpan, 0);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) string);
        textView.setText(spannableStringBuilder);
        findViewById(R.id.interruptiveness_settings).setVisibility(8);
        findViewById(R.id.turn_off_notifications).setVisibility(8);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationInfo, com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final void setGutsParent(NotificationGuts notificationGuts) {
        this.mGutsContainer = notificationGuts;
    }
}
