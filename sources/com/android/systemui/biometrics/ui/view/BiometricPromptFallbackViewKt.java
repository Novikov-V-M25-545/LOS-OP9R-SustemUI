package com.android.systemui.biometrics.ui.view;

import android.content.Context;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.material.icons.filled.PasswordKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BiometricPromptFallbackViewKt {
    public static final void BiometricPromptFallbackView(PromptViewModel promptViewModel, Spaghetti.Callback callback, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-92378886);
        int i3 = i | (composerStartRestartGroup.changedInstance(promptViewModel) ? 4 : 2) | (composerStartRestartGroup.changed(callback) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.biometrics.ui.view.BiometricPromptFallbackView (BiometricPromptFallbackView.kt:77)");
            }
            PromptFallbackViewModel promptFallbackViewModel = promptViewModel.promptFallbackViewModel;
            MutableState mutableStateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(promptFallbackViewModel.fallbackOptions, EmptyList.INSTANCE, composerStartRestartGroup, 48);
            FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = promptFallbackViewModel.showCredential;
            Boolean bool = Boolean.FALSE;
            MutableState mutableStateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(flowKt__ZipKt$combine$$inlined$unsafeFlow$1, bool, composerStartRestartGroup, 48);
            MutableState mutableStateCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(promptFallbackViewModel.credentialKindText, -1, composerStartRestartGroup, 48);
            MutableState mutableStateCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(promptFallbackViewModel.credentialKindIcon, PasswordKt.getPassword(), composerStartRestartGroup, 0);
            MutableState mutableStateCollectAsStateWithLifecycle5 = FlowExtKt.collectAsStateWithLifecycle(promptFallbackViewModel.showManageIdentityCheck, bool, composerStartRestartGroup, 48);
            MutableState mutableStateCollectAsStateWithLifecycle6 = FlowExtKt.collectAsStateWithLifecycle(promptFallbackViewModel.icCredentialButtonEnabled, bool, composerStartRestartGroup, 48);
            MutableState mutableStateCollectAsStateWithLifecycle7 = FlowExtKt.collectAsStateWithLifecycle(promptFallbackViewModel.icCredentialSubtitle, null, composerStartRestartGroup, 48);
            MutableState mutableStateCollectAsStateWithLifecycle8 = FlowExtKt.collectAsStateWithLifecycle(promptFallbackViewModel.icShowFooter, bool, composerStartRestartGroup, 48);
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.LocalContext);
            ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(composerStartRestartGroup);
            BiometricPromptFallbackViewKt$$ExternalSyntheticLambda0 biometricPromptFallbackViewKt$$ExternalSyntheticLambda0 = new BiometricPromptFallbackViewKt$$ExternalSyntheticLambda0();
            biometricPromptFallbackViewKt$$ExternalSyntheticLambda0.f$0 = scrollStateRememberScrollState;
            biometricPromptFallbackViewKt$$ExternalSyntheticLambda0.f$1 = promptViewModel;
            biometricPromptFallbackViewKt$$ExternalSyntheticLambda0.f$2 = callback;
            biometricPromptFallbackViewKt$$ExternalSyntheticLambda0.f$3 = context;
            biometricPromptFallbackViewKt$$ExternalSyntheticLambda0.f$4 = mutableStateCollectAsStateWithLifecycle2;
            biometricPromptFallbackViewKt$$ExternalSyntheticLambda0.f$5 = mutableStateCollectAsStateWithLifecycle4;
            biometricPromptFallbackViewKt$$ExternalSyntheticLambda0.f$6 = mutableStateCollectAsStateWithLifecycle3;
            biometricPromptFallbackViewKt$$ExternalSyntheticLambda0.f$7 = mutableStateCollectAsStateWithLifecycle5;
            biometricPromptFallbackViewKt$$ExternalSyntheticLambda0.f$8 = promptFallbackViewModel;
            biometricPromptFallbackViewKt$$ExternalSyntheticLambda0.f$9 = mutableStateCollectAsStateWithLifecycle;
            biometricPromptFallbackViewKt$$ExternalSyntheticLambda0.f$10 = mutableStateCollectAsStateWithLifecycle7;
            biometricPromptFallbackViewKt$$ExternalSyntheticLambda0.f$11 = mutableStateCollectAsStateWithLifecycle6;
            biometricPromptFallbackViewKt$$ExternalSyntheticLambda0.f$12 = mutableStateCollectAsStateWithLifecycle8;
            VarHandle.storeStoreFence();
            i2 = 0;
            PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(1430430916, true, biometricPromptFallbackViewKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i2 = 0;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BiometricPromptFallbackViewKt$$ExternalSyntheticLambda1 biometricPromptFallbackViewKt$$ExternalSyntheticLambda1 = new BiometricPromptFallbackViewKt$$ExternalSyntheticLambda1(i2);
            biometricPromptFallbackViewKt$$ExternalSyntheticLambda1.f$0 = promptViewModel;
            biometricPromptFallbackViewKt$$ExternalSyntheticLambda1.f$1 = callback;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(biometricPromptFallbackViewKt$$ExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IdentityCheckFooter(com.android.systemui.biometrics.ui.binder.Spaghetti.Callback r26, android.content.Context r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.view.BiometricPromptFallbackViewKt.IdentityCheckFooter(com.android.systemui.biometrics.ui.binder.Spaghetti$Callback, android.content.Context, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void OptionItem(androidx.compose.ui.graphics.vector.ImageVector r25, java.lang.String r26, int r27, int r28, java.lang.Integer r29, androidx.compose.ui.Modifier r30, boolean r31, kotlin.jvm.functions.Function0 r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 510
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.view.BiometricPromptFallbackViewKt.OptionItem(androidx.compose.ui.graphics.vector.ImageVector, java.lang.String, int, int, java.lang.Integer, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }
}
