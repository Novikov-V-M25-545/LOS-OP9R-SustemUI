package com.android.systemui.accessibility;

import android.os.RemoteException;
import android.util.Log;
import android.view.accessibility.IMagnificationConnectionCallback;
import com.android.systemui.accessibility.MagnificationImpl;
import com.android.systemui.accessibility.MagnificationSettingsController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationImpl$4$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MagnificationSettingsController.Callback f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ MagnificationImpl$4$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IMagnificationConnectionCallback iMagnificationConnectionCallback;
        switch (this.$r8$classId) {
            case 0:
                MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) this.f$0;
                int i = this.f$1;
                int i2 = this.f$2;
                MagnificationImpl magnificationImpl = anonymousClass3.this$0;
                if (((WindowMagnificationController) magnificationImpl.mWindowMagnificationControllerSupplier.get(i)).isActivated() ^ (i2 == 2)) {
                    MagnificationSettingsController magnificationSettingsController = (MagnificationSettingsController) magnificationImpl.mMagnificationSettingsSupplier.get(i);
                    if (magnificationSettingsController != null) {
                        magnificationSettingsController.mContext.unregisterComponentCallbacks(magnificationSettingsController);
                        magnificationSettingsController.mWindowMagnificationSettings.hideSettingPanel(true);
                    }
                    MagnificationConnectionImpl magnificationConnectionImpl = magnificationImpl.mMagnificationConnectionImpl;
                    if (magnificationConnectionImpl != null && (iMagnificationConnectionCallback = magnificationConnectionImpl.mConnectionCallback) != null) {
                        try {
                            iMagnificationConnectionCallback.onChangeMagnificationMode(i, i2);
                        } catch (RemoteException e) {
                            Log.e("WindowMagnificationConnectionImpl", "Failed to inform changing magnification mode", e);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 1:
                MagnificationImpl.AnonymousClass3 anonymousClass32 = (MagnificationImpl.AnonymousClass3) this.f$0;
                int i3 = this.f$1;
                int i4 = this.f$2;
                WindowMagnificationController windowMagnificationController = (WindowMagnificationController) anonymousClass32.this$0.mWindowMagnificationControllerSupplier.get(i3);
                if (windowMagnificationController != null && windowMagnificationController.mMagnificationSizeScaleOptions.contains(i4)) {
                    windowMagnificationController.mSettingsButtonIndex = i4;
                    int magnificationWindowSizeFromIndex = windowMagnificationController.getMagnificationWindowSizeFromIndex(i4);
                    windowMagnificationController.setWindowSizeAndCenter(Float.NaN, Float.NaN, magnificationWindowSizeFromIndex, magnificationWindowSizeFromIndex);
                    break;
                }
                break;
            default:
                MagnificationImpl.AnonymousClass3 anonymousClass33 = (MagnificationImpl.AnonymousClass3) this.f$0;
                int i5 = this.f$1;
                int i6 = this.f$2;
                MagnificationSettingsController magnificationSettingsController2 = (MagnificationSettingsController) anonymousClass33.this$0.mMagnificationSettingsSupplier.get(i5);
                if (magnificationSettingsController2 != null) {
                    magnificationSettingsController2.mWindowMagnificationSettings.updateSelectedButton(i6);
                }
                break;
        }
    }
}
