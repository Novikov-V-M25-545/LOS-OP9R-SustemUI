package com.android.systemui.qs.tiles.dialog;

import android.app.AlertDialog;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.android.systemui.Prefs;
import com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wifitrackerlib.MergedCarrierEntry;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda7 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InternetDialogDelegateLegacy f$0;
    public /* synthetic */ SystemUIDialog f$1;

    public /* synthetic */ InternetDialogDelegateLegacy$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SystemUIDialog systemUIDialog;
        switch (this.$r8$classId) {
            case 0:
                InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
                SystemUIDialog systemUIDialog2 = this.f$1;
                InternetDetailsContentController internetDetailsContentController = internetDialogDelegateLegacy.mInternetDetailsContentController;
                int i = internetDialogDelegateLegacy.mDataInternetContent.getValue() != null ? ((InternetDialogDelegateLegacy.InternetContent) internetDialogDelegateLegacy.mDataInternetContent.getValue()).mActiveAutoSwitchNonDdsSubId : -1;
                if (i != -1) {
                    Context context = systemUIDialog2.getContext();
                    CharSequence mobileNetworkTitle = internetDetailsContentController.getMobileNetworkTitle(internetDialogDelegateLegacy.mDefaultDataSubId);
                    if (TextUtils.isEmpty(mobileNetworkTitle)) {
                        mobileNetworkTitle = context.getString(R.string.mobile_data_disable_message_default_carrier);
                    }
                    AlertDialog.Builder negativeButton = new AlertDialog.Builder(context).setTitle(context.getString(R.string.auto_data_switch_disable_title, mobileNetworkTitle)).setMessage(R.string.auto_data_switch_disable_message).setNegativeButton(R.string.auto_data_switch_dialog_negative_button, new InternetDialogDelegateLegacy$$ExternalSyntheticLambda20());
                    InternetDialogDelegateLegacy$$ExternalSyntheticLambda22 internetDialogDelegateLegacy$$ExternalSyntheticLambda22 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda22();
                    internetDialogDelegateLegacy$$ExternalSyntheticLambda22.f$0 = internetDialogDelegateLegacy;
                    internetDialogDelegateLegacy$$ExternalSyntheticLambda22.f$1 = i;
                    VarHandle.storeStoreFence();
                    AlertDialog alertDialogCreate = negativeButton.setPositiveButton(R.string.auto_data_switch_dialog_positive_button, internetDialogDelegateLegacy$$ExternalSyntheticLambda22).create();
                    internetDialogDelegateLegacy.mAlertDialog = alertDialogCreate;
                    alertDialogCreate.getWindow().setType(2009);
                    SystemUIDialog.setShowForAllUsers(internetDialogDelegateLegacy.mAlertDialog);
                    SystemUIDialog.registerDismissListener(internetDialogDelegateLegacy.mAlertDialog, null);
                    SystemUIDialog.setWindowOnTop(internetDialogDelegateLegacy.mAlertDialog, ((KeyguardStateControllerImpl) internetDialogDelegateLegacy.mKeyguard).mShowing);
                    internetDialogDelegateLegacy.mDialogTransitionAnimator.showFromDialog(internetDialogDelegateLegacy.mAlertDialog, systemUIDialog2, null);
                }
                boolean z = InternetDetailsContentController.DEBUG;
                if (!internetDetailsContentController.mIsMobileDataEnabled) {
                    if (z) {
                        Log.d("InternetDetailsContentController", "Fail to connect carrier network : settings OFF");
                    }
                } else if (!internetDetailsContentController.isDeviceLocked()) {
                    if (!internetDetailsContentController.activeNetworkIsCellular()) {
                        MergedCarrierEntry mergedCarrierEntry = internetDetailsContentController.mAccessPointController.getMergedCarrierEntry();
                        if (mergedCarrierEntry == null) {
                            Log.e("InternetDetailsContentController", "Fail to connect carrier network : no merged entry");
                        } else if (!mergedCarrierEntry.canConnect()) {
                            Log.w("InternetDetailsContentController", "Fail to connect carrier network : merged entry connect state " + mergedCarrierEntry.getConnectedState());
                        } else {
                            mergedCarrierEntry.connect(null, false);
                            internetDetailsContentController.makeOverlayToast(R.string.wifi_wont_autoconnect_for_now);
                        }
                    } else {
                        Log.d("InternetDetailsContentController", "Fail to connect carrier network : already active");
                    }
                } else if (z) {
                    Log.d("InternetDetailsContentController", "Fail to connect carrier network : device locked");
                }
                break;
            default:
                InternetDialogDelegateLegacy internetDialogDelegateLegacy2 = this.f$0;
                SystemUIDialog systemUIDialog3 = this.f$1;
                InternetDetailsContentController internetDetailsContentController2 = internetDialogDelegateLegacy2.mInternetDetailsContentController;
                boolean zIsChecked = internetDialogDelegateLegacy2.mMobileDataToggle.isChecked();
                if (!zIsChecked && (systemUIDialog = internetDialogDelegateLegacy2.mDialog) != null) {
                    boolean z2 = Prefs.getBoolean(systemUIDialog.getContext(), "QsHasTurnedOffMobileData");
                    if (internetDetailsContentController2.mIsMobileDataEnabled && !z2) {
                        internetDialogDelegateLegacy2.mMobileDataToggle.setChecked(true);
                        Context context2 = systemUIDialog3.getContext();
                        CharSequence mobileNetworkTitle2 = internetDetailsContentController2.getMobileNetworkTitle(internetDialogDelegateLegacy2.mDefaultDataSubId);
                        boolean zIsVoiceStateInService = internetDetailsContentController2.isVoiceStateInService(internetDialogDelegateLegacy2.mDefaultDataSubId);
                        if (TextUtils.isEmpty(mobileNetworkTitle2) || !zIsVoiceStateInService) {
                            mobileNetworkTitle2 = context2.getString(R.string.mobile_data_disable_message_default_carrier);
                        }
                        AlertDialog.Builder negativeButton2 = new AlertDialog.Builder(context2).setTitle(R.string.mobile_data_disable_title).setMessage(context2.getString(R.string.mobile_data_disable_message, mobileNetworkTitle2)).setNegativeButton(android.R.string.cancel, new InternetDialogDelegateLegacy$$ExternalSyntheticLambda20());
                        InternetDialogDelegateLegacy$$ExternalSyntheticLambda21 internetDialogDelegateLegacy$$ExternalSyntheticLambda21 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda21();
                        internetDialogDelegateLegacy$$ExternalSyntheticLambda21.f$0 = internetDialogDelegateLegacy2;
                        internetDialogDelegateLegacy$$ExternalSyntheticLambda21.f$1 = context2;
                        VarHandle.storeStoreFence();
                        AlertDialog alertDialogCreate2 = negativeButton2.setPositiveButton(android.R.string.allow, internetDialogDelegateLegacy$$ExternalSyntheticLambda21).create();
                        internetDialogDelegateLegacy2.mAlertDialog = alertDialogCreate2;
                        alertDialogCreate2.getWindow().setType(2009);
                        SystemUIDialog.setShowForAllUsers(internetDialogDelegateLegacy2.mAlertDialog);
                        SystemUIDialog.registerDismissListener(internetDialogDelegateLegacy2.mAlertDialog, null);
                        SystemUIDialog.setWindowOnTop(internetDialogDelegateLegacy2.mAlertDialog, ((KeyguardStateControllerImpl) internetDialogDelegateLegacy2.mKeyguard).mShowing);
                        internetDialogDelegateLegacy2.mDialogTransitionAnimator.showFromDialog(internetDialogDelegateLegacy2.mAlertDialog, systemUIDialog3, null);
                    }
                }
                if (internetDetailsContentController2.mIsMobileDataEnabled != zIsChecked) {
                    internetDetailsContentController2.setMobileDataEnabled(internetDialogDelegateLegacy2.mDefaultDataSubId, systemUIDialog3.getContext(), zIsChecked);
                }
                break;
        }
    }
}
