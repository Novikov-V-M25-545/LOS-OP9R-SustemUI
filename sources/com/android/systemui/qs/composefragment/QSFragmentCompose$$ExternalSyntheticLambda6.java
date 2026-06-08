package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ QSFragmentCompose f$2;

    public /* synthetic */ QSFragmentCompose$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                ContentScope contentScope = this.f$0;
                Modifier modifier = this.f$1;
                QSFragmentCompose qSFragmentCompose = this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.qs.composefragment.QSFragmentCompose.QuickSettingsElement.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QSFragmentCompose.kt:873)");
                    }
                    ElementKey elementKey = QuickSettings$Elements.BrightnessSlider;
                    QSFragmentCompose$$ExternalSyntheticLambda14 qSFragmentCompose$$ExternalSyntheticLambda14 = new QSFragmentCompose$$ExternalSyntheticLambda14(1);
                    qSFragmentCompose$$ExternalSyntheticLambda14.f$0 = qSFragmentCompose;
                    qSFragmentCompose$$ExternalSyntheticLambda14.f$1 = contentScope;
                    VarHandle.storeStoreFence();
                    contentScope.Element(elementKey, modifier, ComposableLambdaKt.rememberComposableLambda(2007211788, true, qSFragmentCompose$$ExternalSyntheticLambda14, composer, 54), composer, 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            case 1:
                ContentScope contentScope2 = this.f$0;
                Modifier modifier2 = this.f$1;
                QSFragmentCompose qSFragmentCompose2 = this.f$2;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composer2.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.qs.composefragment.QSFragmentCompose.QuickQuickSettingsElement.<anonymous>.<anonymous>.<anonymous> (QSFragmentCompose.kt:748)");
                    }
                    ElementKey elementKey2 = QuickSettings$Elements.BrightnessSlider;
                    QSFragmentCompose$$ExternalSyntheticLambda14 qSFragmentCompose$$ExternalSyntheticLambda142 = new QSFragmentCompose$$ExternalSyntheticLambda14(0);
                    qSFragmentCompose$$ExternalSyntheticLambda142.f$0 = qSFragmentCompose2;
                    qSFragmentCompose$$ExternalSyntheticLambda142.f$1 = contentScope2;
                    VarHandle.storeStoreFence();
                    contentScope2.Element(elementKey2, modifier2, ComposableLambdaKt.rememberComposableLambda(1251337836, true, qSFragmentCompose$$ExternalSyntheticLambda142, composer2, 54), composer2, 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                this.f$2.QuickQuickSettingsElement(this.f$0, this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                ((Integer) obj2).getClass();
                this.f$2.QuickSettingsElement(this.f$0, this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
