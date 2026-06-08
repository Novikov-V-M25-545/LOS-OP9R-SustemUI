package com.android.systemui.qs;

import android.app.Dialog;
import android.app.admin.DevicePolicyManager;
import android.app.admin.DevicePolicyResourcesManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.UserHandle;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.internal.net.VpnConfig;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.SecurityController;
import com.android.systemui.statusbar.policy.SecurityControllerImpl;
import com.android.systemui.supervision.data.model.SupervisionModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSSecurityFooterUtils implements DialogInterface.OnClickListener {
    public ActivityStarter mActivityStarter;
    public Handler mBgHandler;
    public Context mContext;
    public SystemUIDialog mDialog;
    public DialogTransitionAnimator mDialogTransitionAnimator;
    public DevicePolicyManager mDpm;
    public Handler mMainHandler;
    public QSSecurityFooterUtils$$ExternalSyntheticLambda0 mManagementDialogCaCertStringSupplier;
    public QSSecurityFooterUtils$$ExternalSyntheticLambda0 mManagementDialogNetworkStringSupplier;
    public QSSecurityFooterUtils$$ExternalSyntheticLambda0 mManagementDialogStringSupplier;
    public QSSecurityFooterUtils$$ExternalSyntheticLambda0 mManagementMessageSupplier;
    public QSSecurityFooterUtils$$ExternalSyntheticLambda0 mManagementMonitoringStringSupplier;
    public QSSecurityFooterUtils$$ExternalSyntheticLambda0 mManagementMultipleVpnStringSupplier;
    public QSSecurityFooterUtils$$ExternalSyntheticLambda0 mManagementTitleSupplier;
    public QSSecurityFooterUtils$$ExternalSyntheticLambda0 mMonitoringSubtitleCaCertStringSupplier;
    public QSSecurityFooterUtils$$ExternalSyntheticLambda0 mMonitoringSubtitleNetworkStringSupplier;
    public QSSecurityFooterUtils$$ExternalSyntheticLambda0 mMonitoringSubtitleVpnStringSupplier;
    public SecurityController mSecurityController;
    public ShadeDialogContextInteractorImpl mShadeDialogContextInteractor;
    public AtomicBoolean mShouldUseSettingsButton;
    public UserTracker mUserTracker;
    public QSSecurityFooterUtils$$ExternalSyntheticLambda0 mViewPoliciesButtonStringSupplier;
    public QSSecurityFooterUtils$$ExternalSyntheticLambda0 mWorkProfileDialogCaCertStringSupplier;
    public QSSecurityFooterUtils$$ExternalSyntheticLambda0 mWorkProfileDialogNetworkStringSupplier;
    public QSSecurityFooterUtils$$ExternalSyntheticLambda0 mWorkProfileMonitoringStringSupplier;
    public QSSecurityFooterUtils$$ExternalSyntheticLambda0 mWorkProfileNetworkStringSupplier;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VpnSpan extends ClickableSpan {
        public VpnSpan() {
        }

        public final boolean equals(Object obj) {
            return obj instanceof VpnSpan;
        }

        public final int hashCode() {
            return 314159257;
        }

        @Override // android.text.style.ClickableSpan
        public final void onClick(View view) {
            Intent intent = new Intent("android.settings.VPN_SETTINGS");
            QSSecurityFooterUtils.this.mDialog.dismiss();
            QSSecurityFooterUtils.this.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0);
        }
    }

    public View createDialogView(Context context) {
        VpnConfig vpnConfig;
        String string;
        SpannableStringBuilder spannableStringBuilder;
        Drawable drawable;
        TextView textView;
        CharSequence charSequence;
        CharSequence string2 = null;
        if (((SecurityControllerImpl) this.mSecurityController).isParentalControlsEnabled()) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.quick_settings_footer_dialog_parental_controls, (ViewGroup) null, false);
            SecurityControllerImpl securityControllerImpl = (SecurityControllerImpl) this.mSecurityController;
            if (securityControllerImpl.isParentalControlsEnabled()) {
                SupervisionModel supervisionModel = securityControllerImpl.mSupervisionModel;
                drawable = supervisionModel != null ? supervisionModel.icon : securityControllerImpl.mContext.getDrawable(R.drawable.ic_supervision);
            } else {
                drawable = null;
            }
            SecurityControllerImpl securityControllerImpl2 = (SecurityControllerImpl) this.mSecurityController;
            if (securityControllerImpl2.isParentalControlsEnabled()) {
                SupervisionModel supervisionModel2 = securityControllerImpl2.mSupervisionModel;
                string2 = supervisionModel2 != null ? supervisionModel2.label : securityControllerImpl2.mContext.getString(R.string.status_bar_supervision);
            }
            if (drawable != null) {
                ((ImageView) viewInflate.findViewById(R.id.parental_controls_icon)).setImageDrawable(drawable);
            }
            ((TextView) viewInflate.findViewById(R.id.parental_controls_title)).setText(string2);
            if (((SecurityControllerImpl) this.mSecurityController).mSupervisionModel != null && (textView = (TextView) viewInflate.findViewById(R.id.parental_controls_warning)) != null && (charSequence = ((SecurityControllerImpl) this.mSecurityController).mSupervisionModel.disclaimerText) != null) {
                textView.setText(charSequence);
            }
            return viewInflate;
        }
        boolean zIsDeviceManaged = ((SecurityControllerImpl) this.mSecurityController).mDevicePolicyManager.isDeviceManaged();
        SecurityControllerImpl securityControllerImpl3 = (SecurityControllerImpl) this.mSecurityController;
        boolean z = securityControllerImpl3.getWorkProfileUserId(securityControllerImpl3.mCurrentUserId) != -10000;
        CharSequence deviceOwnerOrganizationName = ((SecurityControllerImpl) this.mSecurityController).mDevicePolicyManager.getDeviceOwnerOrganizationName();
        SecurityControllerImpl securityControllerImpl4 = (SecurityControllerImpl) this.mSecurityController;
        Boolean bool = (Boolean) securityControllerImpl4.mHasCACerts.get(Integer.valueOf(securityControllerImpl4.mCurrentUserId));
        boolean z2 = bool != null && bool.booleanValue();
        boolean zHasCACertInWorkProfile = ((SecurityControllerImpl) this.mSecurityController).hasCACertInWorkProfile();
        boolean zIsNetworkLoggingEnabled = ((SecurityControllerImpl) this.mSecurityController).mDevicePolicyManager.isNetworkLoggingEnabled(null);
        String primaryVpnName = ((SecurityControllerImpl) this.mSecurityController).getPrimaryVpnName();
        SecurityControllerImpl securityControllerImpl5 = (SecurityControllerImpl) this.mSecurityController;
        int workProfileUserId = securityControllerImpl5.getWorkProfileUserId(securityControllerImpl5.mVpnUserId);
        String nameForVpnConfig = (workProfileUserId == -10000 || (vpnConfig = (VpnConfig) securityControllerImpl5.mCurrentVpns.get(workProfileUserId)) == null) ? null : securityControllerImpl5.getNameForVpnConfig(vpnConfig, UserHandle.of(workProfileUserId));
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.quick_settings_footer_dialog, (ViewGroup) null, false);
        ((TextView) viewInflate2.findViewById(R.id.device_management_subtitle)).setText(getManagementTitle(deviceOwnerOrganizationName));
        if (!zIsDeviceManaged) {
            string = null;
        } else if (deviceOwnerOrganizationName == null) {
            string = this.mDpm.getResources().getString("SystemUi.QS_DIALOG_MANAGEMENT", this.mManagementDialogStringSupplier);
        } else if (((SecurityControllerImpl) this.mSecurityController).mDevicePolicyManager.isFinancedDevice()) {
            string = this.mContext.getString(R.string.monitoring_financed_description_named_management, deviceOwnerOrganizationName, deviceOwnerOrganizationName);
        } else {
            DevicePolicyResourcesManager resources = this.mDpm.getResources();
            QSSecurityFooterUtils$$ExternalSyntheticLambda15 qSSecurityFooterUtils$$ExternalSyntheticLambda15 = new QSSecurityFooterUtils$$ExternalSyntheticLambda15(4);
            qSSecurityFooterUtils$$ExternalSyntheticLambda15.f$0 = this;
            qSSecurityFooterUtils$$ExternalSyntheticLambda15.f$1 = deviceOwnerOrganizationName;
            VarHandle.storeStoreFence();
            string = resources.getString("SystemUi.QS_DIALOG_NAMED_MANAGEMENT", qSSecurityFooterUtils$$ExternalSyntheticLambda15, deviceOwnerOrganizationName);
        }
        if (string == null) {
            viewInflate2.findViewById(R.id.device_management_disclosures).setVisibility(8);
        } else {
            viewInflate2.findViewById(R.id.device_management_disclosures).setVisibility(0);
            ((TextView) viewInflate2.findViewById(R.id.device_management_warning)).setText(string);
            this.mShouldUseSettingsButton.set(true);
        }
        String string3 = (z2 || zHasCACertInWorkProfile) ? zIsDeviceManaged ? this.mDpm.getResources().getString("SystemUi.QS_DIALOG_MANAGEMENT_CA_CERT", this.mManagementDialogCaCertStringSupplier) : zHasCACertInWorkProfile ? this.mDpm.getResources().getString("SystemUi.QS_DIALOG_WORK_PROFILE_CA_CERT", this.mWorkProfileDialogCaCertStringSupplier) : this.mContext.getString(R.string.monitoring_description_ca_certificate) : null;
        if (string3 == null) {
            viewInflate2.findViewById(R.id.ca_certs_disclosures).setVisibility(8);
        } else {
            viewInflate2.findViewById(R.id.ca_certs_disclosures).setVisibility(0);
            TextView textView2 = (TextView) viewInflate2.findViewById(R.id.ca_certs_warning);
            textView2.setText(string3);
            textView2.setMovementMethod(new LinkMovementMethod());
            ((TextView) viewInflate2.findViewById(R.id.ca_certs_subtitle)).setText(this.mDpm.getResources().getString("SystemUi.QS_DIALOG_MONITORING_CA_CERT_SUBTITLE", this.mMonitoringSubtitleCaCertStringSupplier));
        }
        String string4 = !zIsNetworkLoggingEnabled ? null : zIsDeviceManaged ? this.mDpm.getResources().getString("SystemUi.QS_DIALOG_MANAGEMENT_NETWORK", this.mManagementDialogNetworkStringSupplier) : this.mDpm.getResources().getString("SystemUi.QS_DIALOG_WORK_PROFILE_NETWORK", this.mWorkProfileDialogNetworkStringSupplier);
        if (string4 == null) {
            viewInflate2.findViewById(R.id.network_logging_disclosures).setVisibility(8);
        } else {
            viewInflate2.findViewById(R.id.network_logging_disclosures).setVisibility(0);
            ((TextView) viewInflate2.findViewById(R.id.network_logging_warning)).setText(string4);
            ((TextView) viewInflate2.findViewById(R.id.network_logging_subtitle)).setText(this.mDpm.getResources().getString("SystemUi.QS_DIALOG_MONITORING_NETWORK_SUBTITLE", this.mMonitoringSubtitleNetworkStringSupplier));
        }
        if (primaryVpnName == null && nameForVpnConfig == null) {
            spannableStringBuilder = null;
        } else {
            spannableStringBuilder = new SpannableStringBuilder();
            if (zIsDeviceManaged) {
                if (primaryVpnName == null || nameForVpnConfig == null) {
                    if (primaryVpnName == null) {
                        primaryVpnName = nameForVpnConfig;
                    }
                    DevicePolicyResourcesManager resources2 = this.mDpm.getResources();
                    QSSecurityFooterUtils$$ExternalSyntheticLambda16 qSSecurityFooterUtils$$ExternalSyntheticLambda16 = new QSSecurityFooterUtils$$ExternalSyntheticLambda16(1);
                    qSSecurityFooterUtils$$ExternalSyntheticLambda16.f$0 = this;
                    qSSecurityFooterUtils$$ExternalSyntheticLambda16.f$1 = primaryVpnName;
                    VarHandle.storeStoreFence();
                    spannableStringBuilder.append((CharSequence) resources2.getString("SystemUi.QS_DIALOG_MANAGEMENT_NAMED_VPN", qSSecurityFooterUtils$$ExternalSyntheticLambda16, primaryVpnName));
                } else {
                    DevicePolicyResourcesManager resources3 = this.mDpm.getResources();
                    QSSecurityFooterUtils$$ExternalSyntheticLambda20 qSSecurityFooterUtils$$ExternalSyntheticLambda20 = new QSSecurityFooterUtils$$ExternalSyntheticLambda20(0);
                    qSSecurityFooterUtils$$ExternalSyntheticLambda20.f$0 = this;
                    qSSecurityFooterUtils$$ExternalSyntheticLambda20.f$1 = primaryVpnName;
                    qSSecurityFooterUtils$$ExternalSyntheticLambda20.f$2 = nameForVpnConfig;
                    VarHandle.storeStoreFence();
                    spannableStringBuilder.append((CharSequence) resources3.getString("SystemUi.QS_DIALOG_MANAGEMENT_TWO_NAMED_VPN", qSSecurityFooterUtils$$ExternalSyntheticLambda20, primaryVpnName, nameForVpnConfig));
                }
            } else if (primaryVpnName != null && nameForVpnConfig != null) {
                DevicePolicyResourcesManager resources4 = this.mDpm.getResources();
                QSSecurityFooterUtils$$ExternalSyntheticLambda20 qSSecurityFooterUtils$$ExternalSyntheticLambda202 = new QSSecurityFooterUtils$$ExternalSyntheticLambda20(1);
                qSSecurityFooterUtils$$ExternalSyntheticLambda202.f$0 = this;
                qSSecurityFooterUtils$$ExternalSyntheticLambda202.f$1 = primaryVpnName;
                qSSecurityFooterUtils$$ExternalSyntheticLambda202.f$2 = nameForVpnConfig;
                VarHandle.storeStoreFence();
                spannableStringBuilder.append((CharSequence) resources4.getString("SystemUi.QS_DIALOG_MANAGEMENT_TWO_NAMED_VPN", qSSecurityFooterUtils$$ExternalSyntheticLambda202, primaryVpnName, nameForVpnConfig));
            } else if (nameForVpnConfig != null) {
                DevicePolicyResourcesManager resources5 = this.mDpm.getResources();
                QSSecurityFooterUtils$$ExternalSyntheticLambda16 qSSecurityFooterUtils$$ExternalSyntheticLambda162 = new QSSecurityFooterUtils$$ExternalSyntheticLambda16(2);
                qSSecurityFooterUtils$$ExternalSyntheticLambda162.f$0 = this;
                qSSecurityFooterUtils$$ExternalSyntheticLambda162.f$1 = nameForVpnConfig;
                VarHandle.storeStoreFence();
                spannableStringBuilder.append((CharSequence) resources5.getString("SystemUi.QS_DIALOG_WORK_PROFILE_NAMED_VPN", qSSecurityFooterUtils$$ExternalSyntheticLambda162, nameForVpnConfig));
            } else if (z) {
                DevicePolicyResourcesManager resources6 = this.mDpm.getResources();
                QSSecurityFooterUtils$$ExternalSyntheticLambda16 qSSecurityFooterUtils$$ExternalSyntheticLambda163 = new QSSecurityFooterUtils$$ExternalSyntheticLambda16(3);
                qSSecurityFooterUtils$$ExternalSyntheticLambda163.f$0 = this;
                qSSecurityFooterUtils$$ExternalSyntheticLambda163.f$1 = primaryVpnName;
                VarHandle.storeStoreFence();
                spannableStringBuilder.append((CharSequence) resources6.getString("SystemUi.QS_DIALOG_PERSONAL_PROFILE_NAMED_VPN", qSSecurityFooterUtils$$ExternalSyntheticLambda163, primaryVpnName));
            } else {
                spannableStringBuilder.append((CharSequence) this.mContext.getString(R.string.monitoring_description_named_vpn, primaryVpnName));
            }
            spannableStringBuilder.append((CharSequence) this.mContext.getString(R.string.monitoring_description_vpn_settings_separator));
            spannableStringBuilder.append(this.mContext.getString(R.string.monitoring_description_vpn_settings), new VpnSpan(), 0);
        }
        if (spannableStringBuilder == null) {
            viewInflate2.findViewById(R.id.vpn_disclosures).setVisibility(8);
        } else {
            viewInflate2.findViewById(R.id.vpn_disclosures).setVisibility(0);
            TextView textView3 = (TextView) viewInflate2.findViewById(R.id.vpn_warning);
            textView3.setText(spannableStringBuilder);
            textView3.setMovementMethod(new LinkMovementMethod());
            ((TextView) viewInflate2.findViewById(R.id.vpn_subtitle)).setText(this.mDpm.getResources().getString("SystemUi.QS_DIALOG_MONITORING_VPN_SUBTITLE", this.mMonitoringSubtitleVpnStringSupplier));
        }
        boolean z3 = string != null;
        int i = string3 != null ? 1 : 0;
        boolean z4 = string4 != null;
        boolean z5 = spannableStringBuilder != null;
        if (!z3) {
            int i2 = z4 ? i + 1 : i;
            if (z5) {
                i2++;
            }
            if (i2 == 1) {
                if (i != 0) {
                    viewInflate2.findViewById(R.id.ca_certs_subtitle).setVisibility(8);
                }
                if (z4) {
                    viewInflate2.findViewById(R.id.network_logging_subtitle).setVisibility(8);
                }
                if (z5) {
                    viewInflate2.findViewById(R.id.vpn_subtitle).setVisibility(8);
                }
            }
        }
        return viewInflate2;
    }

    public Dialog getDialog() {
        return this.mDialog;
    }

    public CharSequence getManagementTitle(CharSequence charSequence) {
        return (charSequence == null || !((SecurityControllerImpl) this.mSecurityController).mDevicePolicyManager.isFinancedDevice()) ? this.mDpm.getResources().getString("SystemUi.QS_DIALOG_MANAGEMENT_TITLE", this.mManagementTitleSupplier) : this.mContext.getString(R.string.monitoring_title_financed_device, charSequence);
    }

    public final String getMangedDeviceGeneralText(CharSequence charSequence) {
        if (charSequence == null) {
            return this.mDpm.getResources().getString("SystemUi.QS_MSG_MANAGEMENT", this.mManagementMessageSupplier);
        }
        if (((SecurityControllerImpl) this.mSecurityController).mDevicePolicyManager.isFinancedDevice()) {
            return this.mContext.getString(R.string.quick_settings_financed_disclosure_named_management, charSequence);
        }
        DevicePolicyResourcesManager resources = this.mDpm.getResources();
        QSSecurityFooterUtils$$ExternalSyntheticLambda15 qSSecurityFooterUtils$$ExternalSyntheticLambda15 = new QSSecurityFooterUtils$$ExternalSyntheticLambda15(1);
        qSSecurityFooterUtils$$ExternalSyntheticLambda15.f$0 = this;
        qSSecurityFooterUtils$$ExternalSyntheticLambda15.f$1 = charSequence;
        VarHandle.storeStoreFence();
        return resources.getString("SystemUi.QS_MSG_NAMED_MANAGEMENT", qSSecurityFooterUtils$$ExternalSyntheticLambda15, charSequence);
    }

    public String getSettingsButton() {
        return this.mDpm.getResources().getString("SystemUi.QS_DIALOG_VIEW_POLICIES", this.mViewPoliciesButtonStringSupplier);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (i == -2) {
            Intent intent = new Intent("android.settings.ENTERPRISE_PRIVACY_SETTINGS");
            dialogInterface.dismiss();
            this.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0);
        }
    }
}
