package com.android.keyguard;

import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.classifier.FalsingCollector;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0 implements View.OnTouchListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardPinBasedInputViewController f$0;

    public /* synthetic */ KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.$r8$classId;
        KeyguardPinBasedInputViewController keyguardPinBasedInputViewController = this.f$0;
        switch (i) {
            case 0:
                keyguardPinBasedInputViewController.getClass();
                if (motionEvent.getActionMasked() == 0) {
                    keyguardPinBasedInputViewController.mFalsingCollector.avoidGesture();
                }
                break;
            case 1:
                if (motionEvent.getActionMasked() == 0) {
                    keyguardPinBasedInputViewController.mFalsingCollector.avoidGesture();
                    MSDLPlayer mSDLPlayer = (MSDLPlayer) keyguardPinBasedInputViewController.mBouncerHapticPlayer.msdlPlayer.get();
                    MSDLToken mSDLToken = MSDLToken.KEYPRESS_DELETE;
                    MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                    mSDLPlayer.playToken(mSDLToken, null);
                }
                break;
            default:
                keyguardPinBasedInputViewController.getClass();
                if (motionEvent.getActionMasked() == 0) {
                    FalsingCollector falsingCollector = keyguardPinBasedInputViewController.mFalsingCollector;
                    if (falsingCollector != null) {
                        falsingCollector.avoidGesture();
                    }
                    ((KeyguardPinBasedInputView) keyguardPinBasedInputViewController.mView).performHapticFeedback(1, 1);
                }
                break;
        }
        return false;
    }
}
