package com.android.systemui.accessibility;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationConnectionImpl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MagnificationConnectionImpl f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ MagnificationConnectionImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                MagnificationConnectionImpl magnificationConnectionImpl = this.f$0;
                MagnificationSettingsController magnificationSettingsController = (MagnificationSettingsController) magnificationConnectionImpl.mMagnification.mMagnificationSettingsSupplier.get(this.f$1);
                if (magnificationSettingsController != null) {
                    magnificationSettingsController.mContext.unregisterComponentCallbacks(magnificationSettingsController);
                    magnificationSettingsController.mWindowMagnificationSettings.hideSettingPanel(true);
                }
                break;
            default:
                MagnificationConnectionImpl magnificationConnectionImpl2 = this.f$0;
                int i = this.f$1;
                MagnificationImpl magnificationImpl = magnificationConnectionImpl2.mMagnification;
                magnificationImpl.mHandler.removeMessages(1);
                MagnificationModeSwitch magnificationModeSwitch = (MagnificationModeSwitch) magnificationImpl.mModeSwitchesController.mSwitchSupplier.get(i);
                if (magnificationModeSwitch != null) {
                    magnificationModeSwitch.removeButton();
                    break;
                }
                break;
        }
    }
}
