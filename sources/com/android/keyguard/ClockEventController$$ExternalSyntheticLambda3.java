package com.android.keyguard;

import com.android.systemui.plugins.keyguard.ui.clocks.ThemeConfig;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClockEventController$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;

    public /* synthetic */ ClockEventController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        boolean z = this.f$0;
        ThemeConfig themeConfig = (ThemeConfig) obj;
        switch (i) {
        }
        return ThemeConfig.copy$default(themeConfig, z, null, 2, null);
    }
}
