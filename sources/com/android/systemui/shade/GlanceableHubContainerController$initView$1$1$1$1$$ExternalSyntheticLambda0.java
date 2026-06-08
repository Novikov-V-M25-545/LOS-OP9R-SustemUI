package com.android.systemui.shade;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.communal.ui.compose.CommunalContainerKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class GlanceableHubContainerController$initView$1$1$1$1$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GlanceableHubContainerController f$0;

    public /* synthetic */ GlanceableHubContainerController$initView$1$1$1$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        int i2 = 1;
        GlanceableHubContainerController glanceableHubContainerController = this.f$0;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.shade.GlanceableHubContainerController.initView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GlanceableHubContainerController.kt:297)");
                    }
                    GlanceableHubContainerController$initView$1$1$1$1$$ExternalSyntheticLambda0 glanceableHubContainerController$initView$1$1$1$1$$ExternalSyntheticLambda0 = new GlanceableHubContainerController$initView$1$1$1$1$$ExternalSyntheticLambda0(i2);
                    glanceableHubContainerController$initView$1$1$1$1$$ExternalSyntheticLambda0.f$0 = glanceableHubContainerController;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(1990759092, true, glanceableHubContainerController$initView$1$1$1$1$$ExternalSyntheticLambda0, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            default:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composer2.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.shade.GlanceableHubContainerController.initView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GlanceableHubContainerController.kt:298)");
                    }
                    CommunalContainerKt.CommunalContainer(null, glanceableHubContainerController.communalViewModel, glanceableHubContainerController.dataSourceDelegator, glanceableHubContainerController.communalColors, glanceableHubContainerController.communalContent, glanceableHubContainerController.ambientStatusBarSection, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
        }
        return unit;
    }
}
