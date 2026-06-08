package com.android.systemui.volume.ui.navigation;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.volume.panel.ui.composable.VolumePanelRootKt;
import com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeNavigator$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ VolumeNavigator f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VolumeNavigator volumeNavigator = this.f$0;
        SystemUIDialog systemUIDialog = (SystemUIDialog) obj;
        Composer composer = (Composer) obj2;
        ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.volume.ui.navigation.VolumeNavigator.createNewVolumePanelDialog.<anonymous> (VolumeNavigator.kt:113)");
        }
        boolean zChangedInstance = composer.changedInstance(systemUIDialog) | composer.changedInstance(volumeNavigator);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new VolumeNavigator$createNewVolumePanelDialog$1$1$1(systemUIDialog, volumeNavigator, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        EffectsKt.LaunchedEffect(composer, systemUIDialog, (Function2) objRememberedValue);
        Object objRememberedValue2 = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue2);
        }
        CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue2;
        boolean zChanged = composer.changed(coroutineScope);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged || objRememberedValue3 == companion.getEmpty()) {
            objRememberedValue3 = volumeNavigator.viewModelFactory.create(coroutineScope);
            composer.updateRememberedValue(objRememberedValue3);
        }
        Modifier.Companion companion2 = Modifier.Companion;
        Modifier modifier = SysuiTestTagKt.TestTagAsResourceIdModifier;
        companion2.getClass();
        VolumePanelRootKt.VolumePanelRoot((VolumePanelViewModel) objRememberedValue3, modifier, composer, 48, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
