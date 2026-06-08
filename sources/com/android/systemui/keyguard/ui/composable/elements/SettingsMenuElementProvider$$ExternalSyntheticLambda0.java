package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.composable.elements.SettingsMenuElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SettingsMenuElementProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SettingsMenuElementProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SettingsMenuElementProvider settingsMenuElementProvider = this.f$0;
        SettingsMenuElementProvider.SettingsMenuElement settingsMenuElement = new SettingsMenuElementProvider.SettingsMenuElement();
        settingsMenuElement.this$0 = settingsMenuElementProvider;
        settingsMenuElement.key = LockscreenElementKeys.INSTANCE.getSettingsMenu();
        settingsMenuElement.context = settingsMenuElementProvider.context;
        VarHandle.storeStoreFence();
        return Collections.singletonList(settingsMenuElement);
    }
}
