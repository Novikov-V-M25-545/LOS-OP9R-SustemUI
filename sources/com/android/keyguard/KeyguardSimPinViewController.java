package com.android.keyguard;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.telephony.PinResult;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.android.systemui.util.PluralMessageFormaterKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSimPinViewController extends KeyguardPinBasedInputViewController {
    public AnonymousClass2 mCheckSimPinThread;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public int mRemainingAttempts;
    public AlertDialog mRemainingAttemptsDialog;
    public boolean mShowDefaultMessage;
    public ImageView mSimImageView;
    public ProgressDialog mSimUnlockProgressDialog;
    public int mSubId;
    public TelephonyManager mTelephonyManager;
    public KeyguardUpdateMonitorCallback mUpdateMonitorCallback;

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardSimPinViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardSimPinViewController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSimStateChanged(int i, int i2, int i3) {
            KeyguardSimPinViewController keyguardSimPinViewController = this.this$0;
            if (i == keyguardSimPinViewController.mSubId && i3 == 3) {
                keyguardSimPinViewController.getKeyguardSecurityCallback().showCurrentSecurityScreen();
            } else if (i3 != 5) {
                keyguardSimPinViewController.resetState();
            } else {
                keyguardSimPinViewController.mRemainingAttempts = -1;
                keyguardSimPinViewController.resetState();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardSimPinViewController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends Thread {
        public final /* synthetic */ int $r8$classId;
        public final String mPin;
        public final int mSubId;
        public final /* synthetic */ KeyguardSimPinViewController this$0;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(KeyguardSimPinViewController keyguardSimPinViewController, String str, int i) {
            this(str, i, (byte) 0);
            this.$r8$classId = 0;
            this.this$0 = keyguardSimPinViewController;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            KeyguardSimPinViewController.this.getClass();
            TelephonyManager telephonyManagerCreateForSubscriptionId = KeyguardSimPinViewController.this.mTelephonyManager.createForSubscriptionId(this.mSubId);
            if (telephonyManagerCreateForSubscriptionId == null) {
                Log.w("KeyguardSimPinView", "Null telephonyManager, cannot validate SimPin");
                return;
            }
            PinResult pinResultSupplyIccLockPin = telephonyManagerCreateForSubscriptionId.supplyIccLockPin(this.mPin);
            pinResultSupplyIccLockPin.toString();
            KeyguardSimPinView keyguardSimPinView = (KeyguardSimPinView) KeyguardSimPinViewController.this.mView;
            KeyguardSimPinViewController$2$$ExternalSyntheticLambda0 keyguardSimPinViewController$2$$ExternalSyntheticLambda0 = new KeyguardSimPinViewController$2$$ExternalSyntheticLambda0(1);
            keyguardSimPinViewController$2$$ExternalSyntheticLambda0.f$0 = this;
            keyguardSimPinViewController$2$$ExternalSyntheticLambda0.f$1 = pinResultSupplyIccLockPin;
            VarHandle.storeStoreFence();
            keyguardSimPinView.post(keyguardSimPinViewController$2$$ExternalSyntheticLambda0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(KeyguardSimPinViewController keyguardSimPinViewController, int i) {
            this("", i, (byte) 0);
            this.$r8$classId = 1;
            this.this$0 = keyguardSimPinViewController;
        }

        public AnonymousClass2(String str, int i, byte b) {
            this.mPin = str;
            this.mSubId = i;
        }
    }

    public final String getPinPasswordErrorMessage(int i) {
        String string = i == 0 ? ((KeyguardSimPinView) this.mView).getResources().getString(R.string.kg_password_wrong_pin_code_pukked) : i > 0 ? PluralMessageFormaterKt.icuMessageFormat(((KeyguardSimPinView) this.mView).getResources(), R.string.kg_password_wrong_pin_code, i) : ((KeyguardSimPinView) this.mView).getResources().getString(R.string.kg_password_pin_failed);
        if (KeyguardEsimArea.isEsimLocked(this.mSubId, ((KeyguardSimPinView) this.mView).getContext())) {
            string = ((KeyguardSimPinView) this.mView).getResources().getString(R.string.kg_sim_lock_esim_instructions, string);
        }
        Log.d("KeyguardSimPinView", "getPinPasswordErrorMessage: attemptsRemaining=" + i + " displayMessage=" + string);
        return string;
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.mSimUnlockProgressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.mSimUnlockProgressDialog = null;
        }
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onResume(int i) {
        super.onResume(i);
        ((KeyguardSimPinView) this.mView).getClass();
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputViewController, com.android.keyguard.KeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        super.onViewAttached();
        this.mKeyguardUpdateMonitor.registerCallback(this.mUpdateMonitorCallback);
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        super.onViewDetached();
        this.mKeyguardUpdateMonitor.removeCallback(this.mUpdateMonitorCallback);
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputViewController, com.android.keyguard.KeyguardAbsKeyInputViewController
    public final void resetState() {
        super.resetState();
        int nextSubIdForState = this.mKeyguardUpdateMonitor.getNextSubIdForState(2);
        if (nextSubIdForState != this.mSubId && SubscriptionManager.isValidSubscriptionId(nextSubIdForState)) {
            this.mSubId = nextSubIdForState;
            this.mShowDefaultMessage = true;
            this.mRemainingAttempts = -1;
        }
        this.mMessageAreaController.setMessage("", true);
        if (this.mShowDefaultMessage) {
            setLockedSimMessage();
            if (this.mRemainingAttempts < 0) {
                new AnonymousClass2(this, this.mSubId).start();
            }
        }
        KeyguardSimPinView keyguardSimPinView = (KeyguardSimPinView) this.mView;
        keyguardSimPinView.setESimLocked(this.mSubId, KeyguardEsimArea.isEsimLocked(this.mSubId, keyguardSimPinView.getContext()));
    }

    public final void setLockedSimMessage() {
        String string;
        boolean zIsEsimLocked = KeyguardEsimArea.isEsimLocked(this.mSubId, ((KeyguardSimPinView) this.mView).getContext());
        TelephonyManager telephonyManager = this.mTelephonyManager;
        int activeModemCount = telephonyManager != null ? telephonyManager.getActiveModemCount() : 1;
        Resources resources = ((KeyguardSimPinView) this.mView).getResources();
        TypedArray typedArrayObtainStyledAttributes = ((KeyguardSimPinView) this.mView).getContext().obtainStyledAttributes(new int[]{android.R.attr.textColor});
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        if (activeModemCount < 2) {
            string = resources.getString(R.string.kg_sim_pin_instructions);
        } else {
            SubscriptionInfo subscriptionInfoForSubId = this.mKeyguardUpdateMonitor.getSubscriptionInfoForSubId(this.mSubId);
            String displayName = subscriptionInfoForSubId != null ? subscriptionInfoForSubId.getDisplayName() : "";
            String string2 = !TextUtils.isEmpty(displayName) ? resources.getString(R.string.kg_sim_pin_instructions_multi, displayName) : resources.getString(R.string.kg_sim_pin_instructions);
            if (subscriptionInfoForSubId != null) {
                color = subscriptionInfoForSubId.getIconTint();
            }
            string = string2;
        }
        if (zIsEsimLocked) {
            string = resources.getString(R.string.kg_sim_lock_esim_instructions, string);
        }
        if (((KeyguardSimPinView) this.mView).getVisibility() == 0) {
            this.mMessageAreaController.setMessage(string, true);
        }
        this.mSimImageView.setImageTintList(ColorStateList.valueOf(color));
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final boolean startDisappearAnimation(Runnable runnable) {
        return false;
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void updateMessageAreaVisibility() {
        KeyguardMessageAreaController keyguardMessageAreaController = this.mMessageAreaController;
        if (keyguardMessageAreaController == null) {
            return;
        }
        keyguardMessageAreaController.setIsVisible(true);
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController
    public final void verifyPasswordAndUnlock() {
        String str = this.mPasswordEntry.mText;
        if (str.length() < 4 || str.length() > 8) {
            ((KeyguardSimPinView) this.mView).resetPasswordText(true, true);
            getKeyguardSecurityCallback().userActivity();
            this.mMessageAreaController.setMessage(R.string.kg_invalid_sim_pin_hint);
            return;
        }
        if (this.mSimUnlockProgressDialog == null) {
            ProgressDialog progressDialog = new ProgressDialog(((KeyguardSimPinView) this.mView).getContext());
            this.mSimUnlockProgressDialog = progressDialog;
            progressDialog.setMessage(((KeyguardSimPinView) this.mView).getResources().getString(R.string.kg_sim_unlock_progress_dialog_message));
            this.mSimUnlockProgressDialog.setIndeterminate(true);
            this.mSimUnlockProgressDialog.setCancelable(false);
            this.mSimUnlockProgressDialog.getWindow().setType(2009);
        }
        this.mSimUnlockProgressDialog.show();
        if (this.mCheckSimPinThread == null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this, this.mPasswordEntry.mText, this.mSubId);
            this.mCheckSimPinThread = anonymousClass2;
            anonymousClass2.start();
        }
    }
}
