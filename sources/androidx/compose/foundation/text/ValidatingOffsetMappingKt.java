package androidx.compose.foundation.text;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation$Companion$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ValidatingOffsetMappingKt {
    public static final ValidatingOffsetMapping ValidatingEmptyOffsetMappingIdentity = new ValidatingOffsetMapping(0, 0);

    public static final TransformedText filterWithValidation(VisualTransformation$Companion$$ExternalSyntheticLambda0 visualTransformation$Companion$$ExternalSyntheticLambda0, AnnotatedString annotatedString) {
        visualTransformation$Companion$$ExternalSyntheticLambda0.getClass();
        int length = annotatedString.text.length();
        int length2 = annotatedString.text.length();
        int iMin = Math.min(length, 100);
        for (int i = 0; i < iMin; i++) {
            validateOriginalToTransformed(i, length2, i);
        }
        validateOriginalToTransformed(length, length2, length);
        int iMin2 = Math.min(length2, 100);
        for (int i2 = 0; i2 < iMin2; i2++) {
            validateTransformedToOriginal(i2, length, i2);
        }
        validateTransformedToOriginal(length2, length, length2);
        return new TransformedText(annotatedString, new ValidatingOffsetMapping(annotatedString.text.length(), annotatedString.text.length()));
    }

    public static final void validateOriginalToTransformed(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i3, i, "OffsetMapping.originalToTransformed returned invalid mapping: ", " -> ", " is not in range of transformed text [0, ");
        sbM.append(i2);
        sbM.append(']');
        InlineClassHelperKt.throwIllegalStateException(sbM.toString());
    }

    public static final void validateTransformedToOriginal(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i3, i, "OffsetMapping.transformedToOriginal returned invalid mapping: ", " -> ", " is not in range of original text [0, ");
        sbM.append(i2);
        sbM.append(']');
        InlineClassHelperKt.throwIllegalStateException(sbM.toString());
    }
}
