package com.android.systemui.volume.panel.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.volume.panel.ui.viewmodel.ComponentState;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HorizontalVolumePanelContentKt$$ExternalSyntheticLambda0 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ComponentState f$0;
    public /* synthetic */ VolumePanelComposeScope f$1;

    public /* synthetic */ HorizontalVolumePanelContentKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                ComponentState componentState = this.f$0;
                VolumePanelComposeScope volumePanelComposeScope = this.f$1;
                Composer composer = (Composer) obj2;
                ((Integer) obj3).getClass();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.volume.panel.ui.composable.HorizontalVolumePanelContent.<anonymous>.<anonymous>.<anonymous> (HorizontalVolumePanelContent.kt:45)");
                }
                componentState.component.Content(volumePanelComposeScope, Modifier.Companion, composer, 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            default:
                ComponentState componentState2 = this.f$0;
                VolumePanelComposeScope volumePanelComposeScope2 = this.f$1;
                Composer composer2 = (Composer) obj2;
                ((Integer) obj3).getClass();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.volume.panel.ui.composable.HorizontalVolumePanelContent.<anonymous>.<anonymous>.<anonymous> (HorizontalVolumePanelContent.kt:56)");
                }
                componentState2.component.Content(volumePanelComposeScope2, Modifier.Companion, composer2, 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
