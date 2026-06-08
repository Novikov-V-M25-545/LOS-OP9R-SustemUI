package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OngoingActivityChipKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ OngoingActivityChipModel.Active f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        OngoingActivityChipModel.Active active = this.f$1;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        if (str != null) {
            SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, str);
        }
        if (active.content instanceof OngoingActivityChipModel.Content.Countdown) {
            SemanticsPropertiesKt.m646setLiveRegionhR3wRGc(semanticsConfiguration, 1);
        }
        return Unit.INSTANCE;
    }
}
