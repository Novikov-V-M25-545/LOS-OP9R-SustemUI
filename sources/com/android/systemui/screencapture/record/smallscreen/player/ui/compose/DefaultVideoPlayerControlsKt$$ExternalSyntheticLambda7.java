package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.screencapture.common.ui.compose.LoadIconKt;
import com.android.systemui.screencapture.common.ui.compose.LoadingIconKt;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultVideoPlayerControlsKt$$ExternalSyntheticLambda7 implements Function3 {
    public /* synthetic */ DrawableLoaderViewModel f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DrawableLoaderViewModel drawableLoaderViewModel = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.player.ui.compose.PlayerButton.<anonymous> (DefaultVideoPlayerControls.kt:146)");
            }
            LoadingIconKt.m2543LoadingIconFNF3uiM((Icon) LoadIconKt.loadIcon(drawableLoaderViewModel, i, new ContentDescription.Loaded(StringResources_androidKt.stringResource(composer, i2)), composer, 0).getValue(), SizeKt.m139size3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(24)), 0L, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
