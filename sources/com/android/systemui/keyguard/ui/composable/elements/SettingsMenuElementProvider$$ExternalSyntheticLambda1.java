package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SettingsMenuElementProvider$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ SettingsMenuElementProvider f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        SettingsMenuElementProvider settingsMenuElementProvider = this.f$1;
        View viewInflate = LayoutInflater.from((Context) obj).inflate(R.layout.keyguard_settings_popup_menu, (ViewGroup) null);
        viewInflate.getClass();
        viewInflate.setVisibility(8);
        viewInflate.setAlpha(0.0f);
        function1.invoke(KeyguardSettingsViewBinder.bind(viewInflate, settingsMenuElementProvider.viewModel, settingsMenuElementProvider.touchHandlingViewModelFactory, null, settingsMenuElementProvider.vibratorHelper, settingsMenuElementProvider.activityStarter));
        return viewInflate;
    }
}
