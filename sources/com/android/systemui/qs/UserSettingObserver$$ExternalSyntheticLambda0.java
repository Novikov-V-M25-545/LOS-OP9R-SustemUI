package com.android.systemui.qs;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UserSettingObserver$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ UserSettingObserver f$0;

    @Override // java.lang.Runnable
    public final void run() {
        UserSettingObserver userSettingObserver = this.f$0;
        userSettingObserver.mObservedValue = userSettingObserver.mSettingsProxy.getIntForUser(userSettingObserver.mDefaultValue, userSettingObserver.mSettingName, userSettingObserver.mUserId);
    }
}
