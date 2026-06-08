package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.ui.viewmodel.QuickQuickSettingsViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function7;
import kotlinx.coroutines.CoroutineScope;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QuickQuickSettingsKt$$ExternalSyntheticLambda2 implements Function7 {
    public /* synthetic */ List f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ QuickQuickSettingsViewModel f$4;
    public /* synthetic */ MutableState f$5;
    public /* synthetic */ CoroutineScope f$6;
    public /* synthetic */ Function0 f$7;

    @Override // kotlin.jvm.functions.Function7
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Composer composer, Object obj5) {
        int i;
        List list = this.f$0;
        ContentScope contentScope = this.f$1;
        List list2 = this.f$2;
        int i2 = this.f$3;
        QuickQuickSettingsViewModel quickQuickSettingsViewModel = this.f$4;
        MutableState mutableState = this.f$5;
        CoroutineScope coroutineScope = this.f$6;
        Function0 function0 = this.f$7;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
        int iIntValue3 = ((Integer) obj5).intValue();
        if ((iIntValue3 & 48) == 0) {
            i = (composer.changed(iIntValue) ? 32 : 16) | iIntValue3;
        } else {
            i = iIntValue3;
        }
        if ((iIntValue3 & 384) == 0) {
            i |= composer.changed(iIntValue2) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((iIntValue3 & 3072) == 0) {
            i |= composer.changed(zBooleanValue) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((iIntValue3 & 24576) == 0) {
            i |= composer.changed(zBooleanValue2) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if (composer.shouldExecute((74897 & i) != 74896, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.QuickQuickSettings.<anonymous>.<anonymous> (QuickQuickSettings.kt:90)");
            }
            SizedTile sizedTile = (SizedTile) list.get(iIntValue);
            ElementKey elementKey = QuickSettings$Elements.QuickSettingsContent;
            ElementKey elementKey2 = QuickSettings$Elements.toElementKey(((TileViewModel) sizedTile.getTile()).spec);
            Modifier.Companion companion = Modifier.Companion;
            QuickQuickSettingsKt$$ExternalSyntheticLambda4 quickQuickSettingsKt$$ExternalSyntheticLambda4 = new QuickQuickSettingsKt$$ExternalSyntheticLambda4();
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$0 = sizedTile;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$1 = list2;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$2 = iIntValue;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$3 = iIntValue2;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$4 = i2;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$5 = zBooleanValue;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$6 = zBooleanValue2;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$7 = quickQuickSettingsViewModel;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$8 = contentScope;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$9 = mutableState;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$10 = coroutineScope;
            quickQuickSettingsKt$$ExternalSyntheticLambda4.f$11 = function0;
            VarHandle.storeStoreFence();
            contentScope.Element(elementKey2, companion, ComposableLambdaKt.rememberComposableLambda(-880386790, true, quickQuickSettingsKt$$ExternalSyntheticLambda4, composer, 54), composer, 432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
