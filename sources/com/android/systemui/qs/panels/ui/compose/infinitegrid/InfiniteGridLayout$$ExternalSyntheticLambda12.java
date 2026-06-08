package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.qs.panels.shared.model.SizedTileImpl;
import com.android.systemui.qs.panels.ui.viewmodel.TextFeedbackContentViewModel;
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
public final /* synthetic */ class InfiniteGridLayout$$ExternalSyntheticLambda12 implements Function7 {
    public /* synthetic */ List f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ InfiniteGridLayout f$2;
    public /* synthetic */ List f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ TextFeedbackContentViewModel f$5;
    public /* synthetic */ MutableState f$6;
    public /* synthetic */ CoroutineScope f$7;
    public /* synthetic */ Function0 f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function7
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Composer composer, Object obj5) {
        int i;
        List list = this.f$0;
        ContentScope contentScope = this.f$1;
        InfiniteGridLayout infiniteGridLayout = this.f$2;
        List list2 = this.f$3;
        int i2 = this.f$4;
        TextFeedbackContentViewModel textFeedbackContentViewModel = this.f$5;
        MutableState mutableState = this.f$6;
        CoroutineScope coroutineScope = this.f$7;
        Function0 function0 = this.f$8;
        boolean z = this.f$9;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
        int iIntValue3 = ((Integer) obj5).intValue();
        if ((iIntValue3 & 48) == 0) {
            i = iIntValue3 | (composer.changed(iIntValue) ? 32 : 16);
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
        if (composer.shouldExecute((i & 74897) != 74896, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.InfiniteGridLayout.TileGrid.<anonymous> (InfiniteGridLayout.kt:134)");
            }
            SizedTileImpl sizedTileImpl = (SizedTileImpl) list.get(iIntValue);
            ElementKey elementKey = QuickSettings$Elements.QuickSettingsContent;
            ElementKey elementKey2 = QuickSettings$Elements.toElementKey(((TileViewModel) sizedTileImpl.tile).spec);
            Modifier.Companion companion = Modifier.Companion;
            InfiniteGridLayout$$ExternalSyntheticLambda14 infiniteGridLayout$$ExternalSyntheticLambda14 = new InfiniteGridLayout$$ExternalSyntheticLambda14();
            infiniteGridLayout$$ExternalSyntheticLambda14.f$0 = sizedTileImpl;
            infiniteGridLayout$$ExternalSyntheticLambda14.f$1 = infiniteGridLayout;
            infiniteGridLayout$$ExternalSyntheticLambda14.f$2 = list2;
            infiniteGridLayout$$ExternalSyntheticLambda14.f$3 = iIntValue;
            infiniteGridLayout$$ExternalSyntheticLambda14.f$4 = iIntValue2;
            infiniteGridLayout$$ExternalSyntheticLambda14.f$5 = i2;
            infiniteGridLayout$$ExternalSyntheticLambda14.f$6 = zBooleanValue;
            infiniteGridLayout$$ExternalSyntheticLambda14.f$7 = zBooleanValue2;
            infiniteGridLayout$$ExternalSyntheticLambda14.f$8 = textFeedbackContentViewModel;
            infiniteGridLayout$$ExternalSyntheticLambda14.f$9 = contentScope;
            infiniteGridLayout$$ExternalSyntheticLambda14.f$10 = mutableState;
            infiniteGridLayout$$ExternalSyntheticLambda14.f$11 = coroutineScope;
            infiniteGridLayout$$ExternalSyntheticLambda14.f$12 = function0;
            infiniteGridLayout$$ExternalSyntheticLambda14.f$13 = z;
            VarHandle.storeStoreFence();
            contentScope.Element(elementKey2, companion, ComposableLambdaKt.rememberComposableLambda(-1327139851, true, infiniteGridLayout$$ExternalSyntheticLambda14, composer, 54), composer, 432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
