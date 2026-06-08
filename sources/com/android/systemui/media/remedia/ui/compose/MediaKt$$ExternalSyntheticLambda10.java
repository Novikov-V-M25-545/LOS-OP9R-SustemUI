package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.systemui.media.remedia.ui.viewmodel.MediaGutsButtonViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda10 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaKt$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        Object obj4 = this.f$0;
        switch (i) {
            case 0:
                MediaGutsButtonViewModel mediaGutsButtonViewModel = (MediaGutsButtonViewModel) obj4;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.CardGuts.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Media.kt:1142)");
                    }
                    String str = mediaGutsButtonViewModel.text;
                    if (str == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    long j = Color.White;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                    }
                    Typography typography = (Typography) composer.consume(TypographyKt.LocalTypography);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    TextKt.m310TextNvy7gAk(str, null, j, TextUnitKt.getSp(14), null, 0L, null, 0L, 0, false, 0, 0, typography.labelMedium, composer, 24960, 0, 131050);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                Constraints constraints = (Constraints) obj3;
                ((ParcelableSnapshotMutableIntState) ((MutableIntState) obj4)).setIntValue(Constraints.m726getMaxWidthimpl(constraints.value));
                Placeable placeableMo549measureBRTryo0 = ((Measurable) obj2).mo549measureBRTryo0(constraints.value);
                int measuredWidth = placeableMo549measureBRTryo0.getMeasuredWidth();
                int measuredHeight = placeableMo549measureBRTryo0.getMeasuredHeight();
                MediaKt$$ExternalSyntheticLambda31 mediaKt$$ExternalSyntheticLambda31 = new MediaKt$$ExternalSyntheticLambda31(0);
                mediaKt$$ExternalSyntheticLambda31.f$0 = placeableMo549measureBRTryo0;
                VarHandle.storeStoreFence();
                return MeasureScope.layout$default((MeasureScope) obj, measuredWidth, measuredHeight, null, mediaKt$$ExternalSyntheticLambda31, 4, null);
        }
    }
}
