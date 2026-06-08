package com.android.systemui.qs.tiles;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.net.VpnConfig;
import com.android.internal.net.VpnProfile;
import com.android.settingslib.mobile.MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.SecurityController;
import com.android.systemui.statusbar.policy.SecurityControllerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VpnTile extends QSTileImpl {
    public final Callback mCallback;
    public final SecurityController mController;
    public QSTileImpl.DrawableIconWithRes mIcon;
    public final KeyguardStateController mKeyguard;
    public final PanelInteractor mPanelInteractor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Callback implements SecurityController.SecurityControllerCallback, KeyguardStateController.Callback {
        public /* synthetic */ VpnTile this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            this.this$0.refreshState(null);
        }

        @Override // com.android.systemui.statusbar.policy.SecurityController.SecurityControllerCallback
        public final void onStateChanged() {
            this.this$0.refreshState(null);
        }
    }

    public VpnTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, SecurityController securityController, KeyguardStateController keyguardStateController, PanelInteractor panelInteractor) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mIcon = null;
        Callback callback = new Callback();
        callback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = callback;
        this.mController = securityController;
        this.mKeyguard = keyguardStateController;
        this.mPanelInteractor = panelInteractor;
    }

    public final void connectVpnOrAskForCredentials(VpnProfile vpnProfile) {
        if (!vpnProfile.isUsernamePasswordRequiredVpnProfile() || vpnProfile.saveLogin) {
            SecurityControllerImpl securityControllerImpl = (SecurityControllerImpl) this.mController;
            securityControllerImpl.getClass();
            try {
                securityControllerImpl.mVpnManager.startLegacyVpn(vpnProfile);
                return;
            } catch (IllegalStateException e) {
                Log.e("SecurityController", "Failed to connect", e);
                return;
            }
        }
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.vpn_credentials_dialog, (ViewGroup) null);
        EditText editText = (EditText) viewInflate.findViewById(R.id.username);
        EditText editText2 = (EditText) viewInflate.findViewById(R.id.password);
        ((TextView) viewInflate.findViewById(R.id.hint)).setText(this.mContext.getString(R.string.vpn_credentials_hint, vpnProfile.name));
        AlertDialog.Builder view = new AlertDialog.Builder(this.mContext).setView(viewInflate);
        VpnTile$$ExternalSyntheticLambda3 vpnTile$$ExternalSyntheticLambda3 = new VpnTile$$ExternalSyntheticLambda3();
        vpnTile$$ExternalSyntheticLambda3.f$0 = this;
        vpnTile$$ExternalSyntheticLambda3.f$1 = vpnProfile;
        vpnTile$$ExternalSyntheticLambda3.f$2 = editText;
        vpnTile$$ExternalSyntheticLambda3.f$3 = editText2;
        VarHandle.storeStoreFence();
        AlertDialog alertDialogCreate = view.setPositiveButton(R.string.vpn_credentials_dialog_connect, vpnTile$$ExternalSyntheticLambda3).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null).create();
        prepareAndShowDialog(alertDialogCreate);
        ((PanelInteractorImpl) this.mPanelInteractor).collapsePanels();
        VpnTile$$ExternalSyntheticLambda1 vpnTile$$ExternalSyntheticLambda1 = new VpnTile$$ExternalSyntheticLambda1(1);
        vpnTile$$ExternalSyntheticLambda1.f$0 = editText;
        vpnTile$$ExternalSyntheticLambda1.f$1 = editText2;
        vpnTile$$ExternalSyntheticLambda1.f$2 = alertDialogCreate;
        VarHandle.storeStoreFence();
        this.mUiHandler.post(vpnTile$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return new Intent("android.settings.VPN_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 100;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_vpn_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        KeyguardStateController keyguardStateController = this.mKeyguard;
        if (!((KeyguardStateControllerImpl) keyguardStateController).mSecure || ((KeyguardStateControllerImpl) keyguardStateController).mCanDismissLockScreen) {
            showConnectDialogOrDisconnect();
            return;
        }
        VpnTile$$ExternalSyntheticLambda0 vpnTile$$ExternalSyntheticLambda0 = new VpnTile$$ExternalSyntheticLambda0(0);
        vpnTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mActivityStarter.postQSRunnableDismissingKeyguard(vpnTile$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        if (this.DEBUG) {
            MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0.m("handleSetListening ", this.TAG, z);
        }
        KeyguardStateController keyguardStateController = this.mKeyguard;
        SecurityController securityController = this.mController;
        Callback callback = this.mCallback;
        if (z) {
            ((SecurityControllerImpl) securityController).addCallback(callback);
            ((KeyguardStateControllerImpl) keyguardStateController).addCallback(callback);
        } else {
            ((SecurityControllerImpl) securityController).removeCallback(callback);
            ((KeyguardStateControllerImpl) keyguardStateController).removeCallback(callback);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        booleanState.label = this.mContext.getString(R.string.quick_settings_vpn_label);
        SecurityControllerImpl securityControllerImpl = (SecurityControllerImpl) this.mController;
        booleanState.value = securityControllerImpl.isVpnEnabled();
        booleanState.secondaryLabel = securityControllerImpl.getPrimaryVpnName();
        booleanState.contentDescription = booleanState.label;
        if (this.mIcon == null) {
            this.mIcon = QSTileImpl.maybeLoadResourceIcon(R.drawable.ic_qs_vpn, this.mContext);
        }
        booleanState.icon = this.mIcon;
        boolean z = Arrays.asList(securityControllerImpl.mVpnManager.getAllLegacyVpns()).size() > 0 || ((ArrayList) securityControllerImpl.getVpnAppPackageNames()).size() > 0;
        if (securityControllerImpl.isVpnRestricted() || !z) {
            booleanState.state = 0;
        } else if (booleanState.value) {
            booleanState.state = 2;
        } else {
            booleanState.state = 1;
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUserSwitch(int i) {
        handleRefreshState(null);
        ((SecurityControllerImpl) this.mController).onUserSwitched$1(i);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.BooleanState();
    }

    public final void prepareAndShowDialog(Dialog dialog) {
        dialog.getWindow().setType(2009);
        SystemUIDialog.setShowForAllUsers(dialog);
        SystemUIDialog.registerDismissListener(dialog, null);
        SystemUIDialog.setWindowOnTop(dialog, ((KeyguardStateControllerImpl) this.mKeyguard).mShowing);
        VpnTile$$ExternalSyntheticLambda0 vpnTile$$ExternalSyntheticLambda0 = new VpnTile$$ExternalSyntheticLambda0(1);
        vpnTile$$ExternalSyntheticLambda0.f$0 = dialog;
        VarHandle.storeStoreFence();
        this.mUiHandler.post(vpnTile$$ExternalSyntheticLambda0);
    }

    public final void showConnectDialogOrDisconnect() {
        SecurityControllerImpl securityControllerImpl = (SecurityControllerImpl) this.mController;
        if (securityControllerImpl.isVpnRestricted()) {
            return;
        }
        if (securityControllerImpl.isVpnEnabled()) {
            VpnConfig vpnConfig = (VpnConfig) securityControllerImpl.mCurrentVpns.get(securityControllerImpl.mVpnUserId);
            if (vpnConfig != null) {
                securityControllerImpl.mVpnManager.prepareVpn(vpnConfig.legacy ? "[Legacy VPN]" : vpnConfig.user, "[Legacy VPN]", securityControllerImpl.mVpnUserId);
                return;
            }
            return;
        }
        List listAsList = Arrays.asList(securityControllerImpl.mVpnManager.getAllLegacyVpns());
        List vpnAppPackageNames = securityControllerImpl.getVpnAppPackageNames();
        if (listAsList.isEmpty() && vpnAppPackageNames.isEmpty()) {
            return;
        }
        int i = 0;
        if (listAsList.isEmpty()) {
            ArrayList arrayList = (ArrayList) vpnAppPackageNames;
            if (arrayList.size() == 1) {
                securityControllerImpl.launchVpnApp((String) arrayList.get(0));
                return;
            }
        }
        if (vpnAppPackageNames.isEmpty() && listAsList.size() == 1) {
            connectVpnOrAskForCredentials((VpnProfile) listAsList.get(0));
            return;
        }
        VpnTile$$ExternalSyntheticLambda1 vpnTile$$ExternalSyntheticLambda1 = new VpnTile$$ExternalSyntheticLambda1(i);
        vpnTile$$ExternalSyntheticLambda1.f$0 = this;
        vpnTile$$ExternalSyntheticLambda1.f$1 = listAsList;
        vpnTile$$ExternalSyntheticLambda1.f$2 = vpnAppPackageNames;
        VarHandle.storeStoreFence();
        this.mUiHandler.post(vpnTile$$ExternalSyntheticLambda1);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UsernameAndPasswordWatcher implements TextWatcher {
        public Button mOkButton;
        public EditText mPasswordEditor;
        public EditText mUserNameEditor;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            updateOkButtonState();
        }

        public final void updateOkButtonState() {
            this.mOkButton.setEnabled(this.mUserNameEditor.getText().length() > 0 && this.mPasswordEditor.getText().length() > 0);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
