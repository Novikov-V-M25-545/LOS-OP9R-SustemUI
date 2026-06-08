package com.android.systemui.statusbar;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpStatusBarView$$ExternalSyntheticLambda0 implements PipelineEntry.OnSensitivityChangedListener {
    public /* synthetic */ HeadsUpStatusBarView f$0;

    @Override // com.android.systemui.statusbar.notification.collection.PipelineEntry.OnSensitivityChangedListener
    public final void onSensitivityChanged(NotificationEntry notificationEntry) {
        HeadsUpStatusBarView headsUpStatusBarView = this.f$0;
        NotificationEntry notificationEntry2 = headsUpStatusBarView.mShowingEntry;
        if (notificationEntry != notificationEntry2) {
            throw new IllegalStateException("Got a sensitivity change for " + notificationEntry + " but mShowingEntry is " + headsUpStatusBarView.mShowingEntry);
        }
        if (notificationEntry2 != null) {
            notificationEntry2.mOnSensitivityChangedListeners.remove(headsUpStatusBarView.mOnSensitivityChangedListener);
        }
        headsUpStatusBarView.mShowingEntry = notificationEntry;
        CharSequence charSequence = (CharSequence) notificationEntry.mHeadsUpStatusBarText.getValue();
        if (((Boolean) notificationEntry.mSensitive.getValue()).booleanValue()) {
            charSequence = (CharSequence) notificationEntry.mHeadsUpStatusBarTextPublic.getValue();
        }
        headsUpStatusBarView.mTextView.setText(charSequence);
        headsUpStatusBarView.mShowingEntry.mOnSensitivityChangedListeners.addIfAbsent(headsUpStatusBarView.mOnSensitivityChangedListener);
    }
}
