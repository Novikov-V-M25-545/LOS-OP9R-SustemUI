package com.android.systemui.util.kotlin;

import android.content.SharedPreferences;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SharedPreferencesExt$observe$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SharedPreferences f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.unregisterOnSharedPreferenceChangeListener((SharedPreferencesExt$observe$1$listener$1) this.f$1);
                break;
            default:
                this.f$0.unregisterOnSharedPreferenceChangeListener((SharedPreferencesExt$observeBoolean$1$listener$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
