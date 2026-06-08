package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.PlatformSliderColors;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColumnVolumeSlidersKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ PlatformSliderColors f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Modifier f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        ColumnVolumeSlidersKt.ColumnVolumeSliders(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
