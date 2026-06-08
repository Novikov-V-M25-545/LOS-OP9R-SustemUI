package com.android.keyguard;

import android.view.View;
import com.android.keyguard.PasswordTextView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPinBasedInputViewController$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardPinBasedInputViewController f$0;

    public /* synthetic */ KeyguardPinBasedInputViewController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        KeyguardPinBasedInputViewController keyguardPinBasedInputViewController = this.f$0;
        switch (i) {
            case 0:
                if (keyguardPinBasedInputViewController.mPasswordEntry.isEnabled()) {
                    PasswordTextView passwordTextView = keyguardPinBasedInputViewController.mPasswordEntry;
                    int length = passwordTextView.mText.length();
                    if (length > 0) {
                        CharSequence transformedText = passwordTextView.getTransformedText();
                        int i2 = length - 1;
                        passwordTextView.mText = passwordTextView.mText.substring(0, i2);
                        if (i2 >= passwordTextView.mTextChars.size()) {
                            passwordTextView.reset(false, false);
                        } else {
                            ((PasswordTextView.CharState) passwordTextView.mTextChars.get(i2)).startRemoveAnimation(0L, 0L);
                        }
                        PinShapeInput pinShapeInput = passwordTextView.mPinShapeInput;
                        if (pinShapeInput != null) {
                            pinShapeInput.delete();
                        }
                        passwordTextView.sendAccessibilityEventTypeViewTextChanged(((StringBuilder) transformedText).length() - 1, 1, 0, transformedText);
                    }
                    BasePasswordTextView$UserActivityListener basePasswordTextView$UserActivityListener = passwordTextView.mUserActivityListener;
                    if (basePasswordTextView$UserActivityListener != null) {
                        basePasswordTextView$UserActivityListener.onUserActivity();
                    }
                }
                break;
            default:
                if (keyguardPinBasedInputViewController.mPasswordEntry.isEnabled()) {
                    keyguardPinBasedInputViewController.verifyPasswordAndUnlock();
                }
                break;
        }
    }
}
