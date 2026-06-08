package com.android.systemui.util.settings.repository;

import android.content.pm.UserInfo;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserAwareSettingsRepository$intSetting$1$1 implements Function0 {
    public /* synthetic */ int $defaultValue;
    public /* synthetic */ String $name;
    public /* synthetic */ UserInfo $userInfo;
    public /* synthetic */ UserAwareSettingsRepository this$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Integer.valueOf(this.this$0.userSettings.getIntForUser(this.$defaultValue, this.$name, this.$userInfo.id));
    }
}
