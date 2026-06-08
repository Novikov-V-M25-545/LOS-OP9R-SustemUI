package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.volume.dialog.sliders.ui.compose.Contents;
import com.android.systemui.volume.dialog.sliders.ui.compose.TrackMeasurePolicy;
import com.android.systemui.volume.ui.compose.slider.SliderIconKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeSliderKt$$ExternalSyntheticLambda5 implements Function4 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Icon.Loaded f$0;

    public /* synthetic */ VolumeSliderKt$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj5 = Contents.Active.TrackStartIcon.INSTANCE;
        Contents.Inactive.TrackEndIcon trackEndIcon = Contents.Inactive.TrackEndIcon.INSTANCE;
        byte b = 0;
        int i2 = 1;
        Icon.Loaded loaded = this.f$0;
        switch (i) {
            case 0:
                TrackMeasurePolicy trackMeasurePolicy = (TrackMeasurePolicy) obj2;
                Composer composer = (Composer) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= (iIntValue & 64) == 0 ? composer.changed(trackMeasurePolicy) : composer.changedInstance(trackMeasurePolicy) ? 32 : 16;
                }
                if (!composer.shouldExecute((iIntValue & 145) != 144, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.volume.ui.composable.VolumeSlider.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VolumeSlider.kt:171)");
                    }
                    VolumeSliderKt$$ExternalSyntheticLambda7 volumeSliderKt$$ExternalSyntheticLambda7 = new VolumeSliderKt$$ExternalSyntheticLambda7(i2);
                    volumeSliderKt$$ExternalSyntheticLambda7.f$0 = loaded;
                    VarHandle.storeStoreFence();
                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(367811049, true, volumeSliderKt$$ExternalSyntheticLambda7, composer, 54);
                    Map map = trackMeasurePolicy.isVisible;
                    if (!trackMeasurePolicy.shouldMirrorIcons) {
                        obj5 = trackEndIcon;
                    }
                    ((Boolean) ((MutableState) MapsKt.getValue(map, obj5)).getValue()).getClass();
                    SliderIconKt.SliderIcon(composableLambdaRememberComposableLambda, !r1.booleanValue(), null, composer, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            default:
                TrackMeasurePolicy trackMeasurePolicy2 = (TrackMeasurePolicy) obj2;
                Composer composer2 = (Composer) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= (iIntValue2 & 64) == 0 ? composer2.changed(trackMeasurePolicy2) : composer2.changedInstance(trackMeasurePolicy2) ? 32 : 16;
                }
                if (!composer2.shouldExecute((iIntValue2 & 145) != 144, iIntValue2 & 1)) {
                    composer2.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.volume.ui.composable.VolumeSlider.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VolumeSlider.kt:191)");
                    }
                    VolumeSliderKt$$ExternalSyntheticLambda7 volumeSliderKt$$ExternalSyntheticLambda72 = new VolumeSliderKt$$ExternalSyntheticLambda7(b == true ? 1 : 0);
                    volumeSliderKt$$ExternalSyntheticLambda72.f$0 = loaded;
                    VarHandle.storeStoreFence();
                    ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1679334363, true, volumeSliderKt$$ExternalSyntheticLambda72, composer2, 54);
                    Map map2 = trackMeasurePolicy2.isVisible;
                    if (!trackMeasurePolicy2.shouldMirrorIcons) {
                        obj5 = trackEndIcon;
                    }
                    Boolean bool = (Boolean) ((MutableState) MapsKt.getValue(map2, obj5)).getValue();
                    bool.getClass();
                    SliderIconKt.SliderIcon(composableLambdaRememberComposableLambda2, bool.booleanValue(), null, composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
        }
        return unit;
    }
}
