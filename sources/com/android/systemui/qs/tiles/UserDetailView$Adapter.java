package com.android.systemui.qs.tiles;

import android.content.Context;
import android.content.pm.UserInfo;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Trace;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.RestrictedLockUtils;
import com.android.settingslib.drawable.CircleFramedDrawable;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.QSUserSwitcherEvent;
import com.android.systemui.statusbar.policy.BaseUserSwitcherAdapter;
import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.user.data.source.UserRecord;
import com.android.systemui.user.legacyhelper.ui.LegacyUserUiHelper;
import com.android.systemui.user.ui.dialog.DialogShowerImpl;
import com.android.wm.shell.R;
import java.util.List;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserDetailView$Adapter extends BaseUserSwitcherAdapter implements View.OnClickListener {
    public final Context mContext;
    public final UserSwitcherController mController;
    public UserDetailItemView mCurrentUserView;
    public DialogShowerImpl mDialogShower;
    public final FalsingManager mFalsingManager;
    public final UiEventLogger mUiEventLogger;

    public UserDetailView$Adapter(Context context, UserSwitcherController userSwitcherController, UiEventLogger uiEventLogger, FalsingManager falsingManager) {
        super(userSwitcherController);
        this.mContext = context;
        this.mController = userSwitcherController;
        this.mUiEventLogger = uiEventLogger;
        this.mFalsingManager = falsingManager;
    }

    @Override // com.android.systemui.statusbar.policy.BaseUserSwitcherAdapter
    public final List getUsers() {
        return (List) super.getUsers().stream().filter(new UserDetailView$Adapter$$ExternalSyntheticLambda0()).collect(Collectors.toList());
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        UserInfo userInfo;
        UserRecord userRecord = (UserRecord) getUsers().get(i);
        Context context = viewGroup.getContext();
        int i2 = UserDetailItemView.$r8$clinit;
        UserDetailItemView userDetailItemView = (UserDetailItemView) (!(view instanceof UserDetailItemView) ? LayoutInflater.from(context).inflate(R.layout.qs_user_detail_item, viewGroup, false) : view);
        boolean z = userRecord.isCurrent;
        boolean z2 = userRecord.isGuest;
        boolean z3 = userRecord.isSwitchToEnabled;
        if (!z || z2) {
            userDetailItemView.setOnClickListener(this);
        } else {
            userDetailItemView.setOnClickListener(null);
            userDetailItemView.setClickable(false);
        }
        String userRecordName = LegacyUserUiHelper.getUserRecordName(this.mContext, userRecord, this.controller.getMUserSwitcherInteractor().isGuestUserAutoCreated, this.controller.getMUserSwitcherInteractor().isGuestUserResetting);
        if (userRecord.picture == null) {
            Context context2 = this.mContext;
            Drawable drawable = context2.getDrawable(LegacyUserUiHelper.getUserSwitcherActionIconResourceId(userRecord.isAddUser, userRecord.isGuest, userRecord.isAddSupervisedUser, userRecord.isSignOut, false, userRecord.isManageUsers));
            if (drawable == null) {
                throw new IllegalStateException("Required value was null.");
            }
            drawable.setTint(context2.getResources().getColor(z ? R.color.qs_user_switcher_selected_avatar_icon_color : !z3 ? R.color.GM2_grey_600 : R.color.qs_user_switcher_avatar_icon_color, context2.getTheme()));
            userDetailItemView.bind(userRecordName, new LayerDrawable(new Drawable[]{context2.getDrawable(z ? R.drawable.bg_avatar_selected : R.drawable.qs_bg_avatar), drawable}).mutate(), (z2 || (userInfo = userRecord.info) == null) ? -10000 : userInfo.id);
        } else {
            CircleFramedDrawable circleFramedDrawable = new CircleFramedDrawable(userRecord.picture, (int) this.mContext.getResources().getDimension(R.dimen.qs_framed_avatar_size));
            circleFramedDrawable.setColorFilter(z3 ? null : (ColorFilter) BaseUserSwitcherAdapter.disabledUserAvatarColorFilter$delegate.getValue());
            userDetailItemView.bind(userRecordName, circleFramedDrawable, userRecord.info.id);
        }
        userDetailItemView.setActivated(z);
        userDetailItemView.setSelected(z);
        boolean z4 = userRecord.enforcedAdmin != null;
        View view2 = userDetailItemView.mRestrictedPadlock;
        if (view2 != null) {
            view2.setVisibility(z4 ? 0 : 8);
        }
        userDetailItemView.setEnabled(!z4);
        userDetailItemView.setEnabled(z3);
        userDetailItemView.setAlpha(userDetailItemView.isEnabled() ? 1.0f : 0.38f);
        if (z) {
            this.mCurrentUserView = userDetailItemView;
        }
        userDetailItemView.setTag(userRecord);
        return userDetailItemView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.mFalsingManager.isFalseTap(1)) {
            return;
        }
        Trace.beginSection("UserDetailView.Adapter#onClick");
        UserRecord userRecord = (UserRecord) view.getTag();
        RestrictedLockUtils.EnforcedAdmin enforcedAdmin = userRecord.enforcedAdmin;
        if (enforcedAdmin != null) {
            this.mController.activityStarter.startActivity(RestrictedLockUtils.getShowAdminSupportDetailsIntent(enforcedAdmin), true);
        } else if (userRecord.isSwitchToEnabled) {
            MetricsLogger.action(this.mContext, 156);
            this.mUiEventLogger.log(QSUserSwitcherEvent.QS_USER_SWITCH);
            if (!userRecord.isAddUser && !userRecord.isRestricted && userRecord.enforcedAdmin == null) {
                UserDetailItemView userDetailItemView = this.mCurrentUserView;
                if (userDetailItemView != null) {
                    userDetailItemView.setActivated(false);
                }
                view.setActivated(true);
            }
            onUserListItemClicked(userRecord, this.mDialogShower);
        }
        Trace.endSection();
    }
}
