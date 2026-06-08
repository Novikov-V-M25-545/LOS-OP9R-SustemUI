package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda46 implements Function2 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ SliderColors f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SliderState sliderState = this.f$0;
        boolean z = this.f$1;
        SliderColors sliderColors = this.f$2;
        Modifier modifier = this.f$3;
        float f = this.f$4;
        float f2 = this.f$5;
        float f3 = this.f$6;
        int i = this.f$7;
        ((Integer) obj2).getClass();
        MediaKt.m2336SeekBarTrackugZX9yg(sliderState, z, sliderColors, modifier, f, f2, f3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
