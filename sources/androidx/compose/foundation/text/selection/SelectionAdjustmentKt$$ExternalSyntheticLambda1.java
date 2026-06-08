package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SelectionAdjustmentKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ SelectableInfo f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ SingleSelectionLayout f$3;
    public /* synthetic */ Lazy f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SelectableInfo selectableInfo = this.f$0;
        TextLayoutResult textLayoutResult = selectableInfo.textLayoutResult;
        int i = this.f$1;
        int i2 = this.f$2;
        SingleSelectionLayout singleSelectionLayout = this.f$3;
        int iIntValue = ((Number) this.f$4.getValue()).intValue();
        boolean z = singleSelectionLayout.isStartHandle;
        boolean z2 = singleSelectionLayout.getCrossStatus() == CrossStatus.CROSSED;
        long jM670getWordBoundaryjx7JFs = textLayoutResult.m670getWordBoundaryjx7JFs(i);
        int i3 = TextRange.$r8$clinit;
        int lineStart = (int) (jM670getWordBoundaryjx7JFs >> 32);
        MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
        MultiParagraph multiParagraph2 = textLayoutResult.multiParagraph;
        int lineForOffset = multiParagraph.getLineForOffset(lineStart);
        int i4 = multiParagraph.lineCount;
        if (lineForOffset != iIntValue) {
            lineStart = iIntValue >= i4 ? textLayoutResult.getLineStart(i4 - 1) : textLayoutResult.getLineStart(iIntValue);
        }
        int lineEnd = (int) (jM670getWordBoundaryjx7JFs & 4294967295L);
        if (multiParagraph.getLineForOffset(lineEnd) != iIntValue) {
            lineEnd = iIntValue >= i4 ? multiParagraph2.getLineEnd(i4 - 1, false) : multiParagraph2.getLineEnd(iIntValue, false);
        }
        if (lineStart == i2) {
            return selectableInfo.anchorForOffset(lineEnd);
        }
        if (lineEnd == i2) {
            return selectableInfo.anchorForOffset(lineStart);
        }
        if (!(z ^ z2) ? i >= lineStart : i > lineEnd) {
            lineStart = lineEnd;
        }
        return selectableInfo.anchorForOffset(lineStart);
    }
}
