package com.android.systemui.statusbar.notification.stack;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.statusbar.notification.row.StackScrollerDecorView;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class OnboardingAffordanceView extends StackScrollerDecorView implements LaunchableView {
    public ViewGroup mContents;
    public TextView mDismissButton;
    public NotificationActivityStarterScope$startSettingsIntent$2$1 mOnActivityLaunchEndListener;
    public View.OnClickListener mOnDismissClickListener;
    public TextView mTurnOnButton;
    public View.OnClickListener mTurnOnClickListener;

    public OnboardingAffordanceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTurnOnClickListener = null;
        this.mOnDismissClickListener = null;
        this.mOnActivityLaunchEndListener = null;
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView
    public final View findContentView() {
        return this.mContents;
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView
    public final View findSecondaryView() {
        return null;
    }

    @Override // com.android.systemui.animation.LaunchableView
    public final void onActivityLaunchAnimationEnd() {
        NotificationActivityStarterScope$startSettingsIntent$2$1 notificationActivityStarterScope$startSettingsIntent$2$1 = this.mOnActivityLaunchEndListener;
        if (notificationActivityStarterScope$startSettingsIntent$2$1 != null) {
            notificationActivityStarterScope$startSettingsIntent$2$1.run();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.StackScrollerDecorView, android.view.View
    public final void onFinishInflate() {
        this.mContents = (ViewGroup) requireViewById(R.id.content);
        TextView textView = (TextView) requireViewById(R.id.btn_dismiss);
        this.mDismissButton = textView;
        View.OnClickListener onClickListener = this.mOnDismissClickListener;
        if (onClickListener != null) {
            textView.setOnClickListener(onClickListener);
        }
        TextView textView2 = (TextView) requireViewById(R.id.btn_turn_on);
        this.mTurnOnButton = textView2;
        View.OnClickListener onClickListener2 = this.mTurnOnClickListener;
        if (onClickListener2 != null) {
            textView2.setOnClickListener(onClickListener2);
        }
        super.onFinishInflate();
        setVisible(true, false, null);
    }

    @Override // com.android.systemui.animation.LaunchableView
    public final void setShouldBlockVisibilityChanges(boolean z) {
    }
}
