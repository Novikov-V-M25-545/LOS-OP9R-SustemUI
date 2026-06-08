package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.unit.IntSize;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    /* JADX WARN: Type inference failed for: r14v2, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function1] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        long j;
        TextLayoutResultProxy layoutResult;
        LegacyTextFieldState legacyTextFieldState;
        AnnotatedString annotatedString;
        switch (this.$r8$classId) {
            case 0:
                BuildersKt.launch$default((CoroutineScope) this.f$0, null, CoroutineStart.UNDISPATCHED, new TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$textFieldSuspendItem$1$1(null, (SuspendLambda) this.f$1), 1);
                return Unit.INSTANCE;
            default:
                TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.f$0;
                long j2 = ((IntSize) ((MutableState) this.f$1).getValue()).packedValue;
                Offset offsetM237getCurrentDragPosition_m7T9E = textFieldSelectionManager.m237getCurrentDragPosition_m7T9E();
                long jFloatToRawIntBits = 9205357640488583168L;
                if (offsetM237getCurrentDragPosition_m7T9E != null) {
                    long j3 = offsetM237getCurrentDragPosition_m7T9E.packedValue;
                    AnnotatedString transformedText$foundation = textFieldSelectionManager.getTransformedText$foundation();
                    if (transformedText$foundation != null && transformedText$foundation.text.length() != 0) {
                        Handle handle = (Handle) textFieldSelectionManager.draggingHandle$delegate.getValue();
                        int i = handle == null ? -1 : TextFieldSelectionManagerKt.WhenMappings.$EnumSwitchMapping$0[handle.ordinal()];
                        if (i != -1) {
                            if (i == 1 || i == 2) {
                                long j4 = textFieldSelectionManager.getValue$foundation().selection;
                                int i2 = TextRange.$r8$clinit;
                                j = j4 >> 32;
                            } else {
                                if (i != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                long j5 = textFieldSelectionManager.getValue$foundation().selection;
                                int i3 = TextRange.$r8$clinit;
                                j = j5 & 4294967295L;
                            }
                            int i4 = (int) j;
                            LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
                            if (legacyTextFieldState2 != null && (layoutResult = legacyTextFieldState2.getLayoutResult()) != null && (legacyTextFieldState = textFieldSelectionManager.state) != null && (annotatedString = legacyTextFieldState.textDelegate.text) != null) {
                                int iCoerceIn = RangesKt.coerceIn(textFieldSelectionManager.offsetMapping.originalToTransformed(i4), 0, annotatedString.text.length());
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (layoutResult.m201translateDecorationToInnerCoordinatesMKHz9U$foundation(j3) >> 32));
                                TextLayoutResult textLayoutResult = layoutResult.value;
                                MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
                                int lineForOffset = multiParagraph.getLineForOffset(iCoerceIn);
                                float lineLeft = textLayoutResult.getLineLeft(lineForOffset);
                                float lineRight = textLayoutResult.getLineRight(lineForOffset);
                                float fCoerceIn = RangesKt.coerceIn(fIntBitsToFloat, Math.min(lineLeft, lineRight), Math.max(lineLeft, lineRight));
                                if (IntSize.m762equalsimpl0(j2, 0L) || Math.abs(fIntBitsToFloat - fCoerceIn) <= ((int) (j2 >> 32)) / 2) {
                                    float lineTop = multiParagraph.getLineTop(lineForOffset);
                                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fCoerceIn)) << 32) | (((long) Float.floatToRawIntBits(((multiParagraph.getLineBottom(lineForOffset) - lineTop) / 2) + lineTop)) & 4294967295L);
                                }
                            }
                        }
                    }
                }
                return Offset.m379boximpl(jFloatToRawIntBits);
        }
    }
}
