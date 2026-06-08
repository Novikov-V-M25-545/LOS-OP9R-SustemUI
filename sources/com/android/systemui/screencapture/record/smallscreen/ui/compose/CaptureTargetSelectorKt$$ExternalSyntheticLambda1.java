package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.foundation.BasicMarqueeKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.screencapture.common.ui.compose.LoadIconKt;
import com.android.systemui.screencapture.common.ui.compose.LoadingIconKt;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.wm.shell.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CaptureTargetSelectorKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ DrawableLoaderViewModel f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Composer composer;
        List list = this.f$0;
        Function3 function3 = this.f$1;
        int i = this.f$2;
        DrawableLoaderViewModel drawableLoaderViewModel = this.f$3;
        RowScope rowScope = (RowScope) obj;
        Composer composer2 = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer2.changed(rowScope) ? 4 : 2;
        }
        if (composer2.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.compose.CaptureTargetSelector.<anonymous>.<anonymous> (CaptureTargetSelector.kt:75)");
            }
            if (list == null || list.isEmpty()) {
                composer = composer2;
                composer.startReplaceGroup(-1593633618);
            } else {
                composer2.startReplaceGroup(-1590490373);
                String str = (String) function3.invoke(list.get(i), composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                }
                Typography typography = (Typography) composer2.consume(TypographyKt.LocalTypography);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                TextKt.m310TextNvy7gAk(str, BasicMarqueeKt.m33basicMarquee1Mj1MLw$default(RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, null), 0, 0, 63), 0L, 0L, null, 0L, null, 0L, 0, false, 1, 0, typography.labelLarge, composer2, 0, 24576, 114684);
                composer = composer2;
                LoadingIconKt.m2543LoadingIconFNF3uiM((Icon) LoadIconKt.loadIcon(drawableLoaderViewModel, R.drawable.ic_arrow_down_24dp, null, composer, 384).getValue(), null, 0L, composer, 0, 6);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
