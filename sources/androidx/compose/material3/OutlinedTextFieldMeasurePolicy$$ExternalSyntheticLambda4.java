package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ OutlinedTextFieldMeasurePolicy f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Placeable f$10;
    public /* synthetic */ Placeable f$11;
    public /* synthetic */ MeasureScope f$12;
    public /* synthetic */ float f$14;
    public /* synthetic */ int f$2;
    public /* synthetic */ Placeable f$3;
    public /* synthetic */ Placeable f$4;
    public /* synthetic */ Placeable f$5;
    public /* synthetic */ Placeable f$6;
    public /* synthetic */ Placeable f$7;
    public /* synthetic */ Ref$ObjectRef f$8;
    public /* synthetic */ Placeable f$9;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LayoutDirection layoutDirection;
        float f;
        Placeable placeable;
        int i;
        Placeable placeable2;
        Placeable.PlacementScope placementScope;
        int i2;
        TextFieldLabelPosition$Attached textFieldLabelPosition$Attached;
        PaddingValues paddingValues;
        int i3;
        OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy;
        Placeable placeable3;
        float f2;
        Placeable.PlacementScope placementScope2;
        Placeable placeable4;
        int i4;
        OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy2;
        int i5;
        int i6;
        int i7;
        int i8;
        int iM;
        float f3;
        float f4;
        float f5;
        OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy3 = this.f$0;
        int i9 = this.f$1;
        int i10 = this.f$2;
        Placeable placeable5 = this.f$3;
        Placeable placeable6 = this.f$4;
        Placeable placeable7 = this.f$5;
        Placeable placeable8 = this.f$6;
        Placeable placeable9 = this.f$7;
        Ref$ObjectRef ref$ObjectRef = this.f$8;
        Placeable placeable10 = this.f$9;
        Placeable placeable11 = this.f$10;
        Placeable placeable12 = this.f$11;
        MeasureScope measureScope = this.f$12;
        float f6 = this.f$14;
        Placeable.PlacementScope placementScope3 = (Placeable.PlacementScope) obj;
        Placeable placeable13 = (Placeable) ref$ObjectRef.element;
        float density = measureScope.getDensity();
        LayoutDirection layoutDirection2 = measureScope.getLayoutDirection();
        float fMo58toPx0680j_4 = measureScope.mo58toPx0680j_4(outlinedTextFieldMeasurePolicy3.horizontalIconPadding);
        TextFieldLabelPosition$Attached textFieldLabelPosition$Attached2 = outlinedTextFieldMeasurePolicy3.labelPosition;
        PaddingValues paddingValues2 = outlinedTextFieldMeasurePolicy3.paddingValues;
        placementScope3.place(placeable11, 0, 0, 0.0f);
        int i11 = i9 - (placeable12 != null ? placeable12.height : 0);
        int iRoundToInt = MathKt.roundToInt(paddingValues2.mo115calculateTopPaddingD9Ej5fM() * density);
        if (placeable5 != null) {
            Alignment.Companion.getClass();
            f = fMo58toPx0680j_4;
            placementScope = placementScope3;
            layoutDirection = layoutDirection2;
            placeable2 = placeable12;
            textFieldLabelPosition$Attached = textFieldLabelPosition$Attached2;
            paddingValues = paddingValues2;
            i2 = 0;
            i = 1;
            placeable = placeable10;
            i3 = 0;
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable5, 0, OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m(1, 0.0f, (i11 - placeable5.height) / 2.0f), 0.0f, 4, null);
        } else {
            layoutDirection = layoutDirection2;
            f = fMo58toPx0680j_4;
            placeable = placeable10;
            i = 1;
            placeable2 = placeable12;
            placementScope = placementScope3;
            i2 = 0;
            textFieldLabelPosition$Attached = textFieldLabelPosition$Attached2;
            paddingValues = paddingValues2;
            i3 = 0;
        }
        if (placeable13 != null) {
            if (outlinedTextFieldMeasurePolicy3.singleLine) {
                Alignment.Companion.getClass();
                iM = OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m(i, 0.0f, (i11 - placeable13.height) / 2.0f);
            } else {
                iM = iRoundToInt;
            }
            int iLerp = MathHelpersKt.lerp(iM, f6, -(placeable13.height / 2));
            LayoutDirection layoutDirection3 = layoutDirection;
            PaddingValues paddingValues3 = paddingValues;
            float fCalculateStartPadding = PaddingKt.calculateStartPadding(paddingValues3, layoutDirection3) * density;
            float fCalculateEndPadding = PaddingKt.calculateEndPadding(paddingValues3, layoutDirection3) * density;
            if (placeable5 == null) {
                f4 = fCalculateStartPadding;
                f3 = 0.0f;
            } else {
                float f7 = placeable5.width;
                float f8 = fCalculateStartPadding - f;
                f3 = 0.0f;
                if (f8 < 0.0f) {
                    f8 = 0.0f;
                }
                f4 = f7 + f8;
            }
            if (placeable6 == null) {
                f5 = fCalculateEndPadding;
            } else {
                float f9 = placeable6.width;
                float f10 = fCalculateEndPadding - f;
                if (f10 < f3) {
                    f10 = 0.0f;
                }
                f5 = f9 + f10;
            }
            outlinedTextFieldMeasurePolicy = outlinedTextFieldMeasurePolicy3;
            LayoutDirection layoutDirection4 = LayoutDirection.Ltr;
            float f11 = layoutDirection3 == layoutDirection4 ? fCalculateStartPadding : fCalculateEndPadding;
            float f12 = layoutDirection3 == layoutDirection4 ? f4 : f5;
            float f13 = TextFieldImplKt.TextFieldPadding;
            float f14 = f12;
            float f15 = f5;
            TextFieldLabelPosition$Attached textFieldLabelPosition$Attached3 = textFieldLabelPosition$Attached;
            if (!(textFieldLabelPosition$Attached3 instanceof TextFieldLabelPosition$Attached)) {
                throw new IllegalArgumentException("Unknown position: " + textFieldLabelPosition$Attached3);
            }
            placeable3 = placeable9;
            int iRoundToInt2 = MathKt.roundToInt(MathHelpersKt.lerp(textFieldLabelPosition$Attached3.expandedAlignment.align(placeable13.width, i10 - MathKt.roundToInt(f4 + f15), layoutDirection3) + f14, TextFieldImplKt.getMinimizedAlignment(textFieldLabelPosition$Attached3).align(placeable13.width, i10 - MathKt.roundToInt(fCalculateStartPadding + fCalculateEndPadding), layoutDirection3) + f11, f6));
            f2 = 0.0f;
            placementScope.place(placeable13, iRoundToInt2, iLerp, 0.0f);
        } else {
            outlinedTextFieldMeasurePolicy = outlinedTextFieldMeasurePolicy3;
            placeable3 = placeable9;
            f2 = 0.0f;
        }
        if (placeable7 != null) {
            if (placeable5 != null) {
                i4 = i11;
                i8 = placeable5.width;
                outlinedTextFieldMeasurePolicy2 = outlinedTextFieldMeasurePolicy;
                i5 = iRoundToInt;
                i7 = 1;
                i6 = i2;
            } else {
                i4 = i11;
                i8 = i3;
                outlinedTextFieldMeasurePolicy2 = outlinedTextFieldMeasurePolicy;
                i5 = iRoundToInt;
                i6 = i2;
                i7 = 1;
            }
            Placeable.PlacementScope placementScope4 = placementScope;
            placeable4 = placeable8;
            Placeable.PlacementScope.placeRelative$default(placementScope4, placeable7, i8, OutlinedTextFieldMeasurePolicy.place$calculateVerticalPosition(i6, outlinedTextFieldMeasurePolicy2, i4, i5, placeable13, placeable7), 0.0f, 4, null);
            placementScope2 = placementScope4;
        } else {
            placementScope2 = placementScope;
            placeable4 = placeable8;
            i4 = i11;
            outlinedTextFieldMeasurePolicy2 = outlinedTextFieldMeasurePolicy;
            i5 = iRoundToInt;
            i6 = i2;
            i7 = 1;
        }
        int i12 = (placeable5 != null ? placeable5.width : i3) + (placeable7 != null ? placeable7.width : i3);
        Placeable.PlacementScope.placeRelative$default(placementScope2, placeable3, i12, OutlinedTextFieldMeasurePolicy.place$calculateVerticalPosition(i6, outlinedTextFieldMeasurePolicy2, i4, i5, placeable13, placeable3), 0.0f, 4, null);
        if (placeable != null) {
            Placeable placeable14 = placeable;
            Placeable.PlacementScope.placeRelative$default(placementScope2, placeable14, i12, OutlinedTextFieldMeasurePolicy.place$calculateVerticalPosition(i6, outlinedTextFieldMeasurePolicy2, i4, i5, placeable13, placeable14), 0.0f, 4, null);
        }
        if (placeable4 != null) {
            Placeable placeable15 = placeable4;
            Placeable.PlacementScope placementScope5 = placementScope2;
            Placeable.PlacementScope.placeRelative$default(placementScope5, placeable15, (i10 - (placeable6 != null ? placeable6.width : i3)) - placeable4.width, OutlinedTextFieldMeasurePolicy.place$calculateVerticalPosition(i6, outlinedTextFieldMeasurePolicy2, i4, i5, placeable13, placeable15), 0.0f, 4, null);
            placementScope2 = placementScope5;
        }
        if (placeable6 != null) {
            int i13 = i10 - placeable6.width;
            Alignment.Companion.getClass();
            Placeable.PlacementScope.placeRelative$default(placementScope2, placeable6, i13, OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m(i7, f2, (i4 - placeable6.height) / 2.0f), 0.0f, 4, null);
        }
        if (placeable2 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope2, placeable2, 0, i4, 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }
}
