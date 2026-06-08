package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.StringHelpersKt;
import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SelectionAdjustmentKt {
    public static final Selection access$adjustToBoundaries(SingleSelectionLayout singleSelectionLayout, SelectionAdjustment$Companion selectionAdjustment$Companion) {
        CrossStatus crossStatus = singleSelectionLayout.getCrossStatus();
        SelectableInfo selectableInfo = singleSelectionLayout.info;
        boolean z = crossStatus == CrossStatus.CROSSED;
        return new Selection(anchorOnBoundary(selectableInfo, z, true, selectionAdjustment$Companion), anchorOnBoundary(selectableInfo, z, false, selectionAdjustment$Companion), z);
    }

    public static final Selection.AnchorInfo access$updateSelectionBoundary(SingleSelectionLayout singleSelectionLayout, SelectableInfo selectableInfo, Selection.AnchorInfo anchorInfo) {
        int i = selectableInfo.rawEndHandleOffset;
        int i2 = selectableInfo.rawStartHandleOffset;
        boolean z = singleSelectionLayout.isStartHandle;
        int i3 = z ? i2 : i;
        TextLayoutResult textLayoutResult = selectableInfo.textLayoutResult;
        int i4 = selectableInfo.rawPreviousHandleOffset;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        SelectionAdjustmentKt$$ExternalSyntheticLambda0 selectionAdjustmentKt$$ExternalSyntheticLambda0 = new SelectionAdjustmentKt$$ExternalSyntheticLambda0();
        selectionAdjustmentKt$$ExternalSyntheticLambda0.f$0 = selectableInfo;
        selectionAdjustmentKt$$ExternalSyntheticLambda0.f$1 = i3;
        VarHandle.storeStoreFence();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, selectionAdjustmentKt$$ExternalSyntheticLambda0);
        int i5 = z ? i : i2;
        SelectionAdjustmentKt$$ExternalSyntheticLambda1 selectionAdjustmentKt$$ExternalSyntheticLambda1 = new SelectionAdjustmentKt$$ExternalSyntheticLambda1();
        selectionAdjustmentKt$$ExternalSyntheticLambda1.f$0 = selectableInfo;
        selectionAdjustmentKt$$ExternalSyntheticLambda1.f$1 = i3;
        selectionAdjustmentKt$$ExternalSyntheticLambda1.f$2 = i5;
        selectionAdjustmentKt$$ExternalSyntheticLambda1.f$3 = singleSelectionLayout;
        selectionAdjustmentKt$$ExternalSyntheticLambda1.f$4 = lazy;
        VarHandle.storeStoreFence();
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, selectionAdjustmentKt$$ExternalSyntheticLambda1);
        if (1 != anchorInfo.selectableId) {
            return (Selection.AnchorInfo) lazy2.getValue();
        }
        if (i3 == i4) {
            return anchorInfo;
        }
        if (((Number) lazy.getValue()).intValue() != textLayoutResult.multiParagraph.getLineForOffset(i4)) {
            return (Selection.AnchorInfo) lazy2.getValue();
        }
        int i6 = anchorInfo.offset;
        long jM670getWordBoundaryjx7JFs = textLayoutResult.m670getWordBoundaryjx7JFs(i6);
        if (i4 != -1) {
            if (i3 != i4) {
                if (!(((i2 < i ? CrossStatus.NOT_CROSSED : i2 > i ? CrossStatus.CROSSED : CrossStatus.COLLAPSED) == CrossStatus.CROSSED) ^ z)) {
                }
            }
            return selectableInfo.anchorForOffset(i3);
        }
        int i7 = TextRange.$r8$clinit;
        return (i6 == ((int) (jM670getWordBoundaryjx7JFs >> 32)) || i6 == ((int) (4294967295L & jM670getWordBoundaryjx7JFs))) ? (Selection.AnchorInfo) lazy2.getValue() : selectableInfo.anchorForOffset(i3);
    }

    public static final Selection.AnchorInfo anchorOnBoundary(SelectableInfo selectableInfo, boolean z, boolean z2, SelectionAdjustment$Companion selectionAdjustment$Companion) {
        long jTextRange;
        long j;
        int i = z2 ? selectableInfo.rawStartHandleOffset : selectableInfo.rawEndHandleOffset;
        switch (selectionAdjustment$Companion.$r8$classId) {
            case 1:
                String str = selectableInfo.textLayoutResult.layoutInput.text.text;
                jTextRange = TextRangeKt.TextRange(StringHelpersKt.findParagraphStart(i, str), StringHelpersKt.findParagraphEnd(i, str));
                break;
            default:
                jTextRange = selectableInfo.textLayoutResult.m670getWordBoundaryjx7JFs(i);
                break;
        }
        if (z ^ z2) {
            int i2 = TextRange.$r8$clinit;
            j = jTextRange >> 32;
        } else {
            int i3 = TextRange.$r8$clinit;
            j = 4294967295L & jTextRange;
        }
        return selectableInfo.anchorForOffset((int) j);
    }

    public static final Selection.AnchorInfo changeOffset(Selection.AnchorInfo anchorInfo, SelectableInfo selectableInfo, int i) {
        ResolvedTextDirection bidiRunDirection = selectableInfo.textLayoutResult.getBidiRunDirection(i);
        long j = anchorInfo.selectableId;
        anchorInfo.getClass();
        return new Selection.AnchorInfo(bidiRunDirection, i, j);
    }

    public static final Selection ensureAtLeastOneChar(Selection selection, SingleSelectionLayout singleSelectionLayout) {
        SelectableInfo selectableInfo = singleSelectionLayout.info;
        if (selection != null) {
            Selection.AnchorInfo anchorInfo = selection.start;
            long j = anchorInfo.selectableId;
            Selection.AnchorInfo anchorInfo2 = selection.end;
            if (j != anchorInfo2.selectableId) {
                boolean z = selection.handlesCrossed;
                if ((z ? anchorInfo : anchorInfo2).offset != 0) {
                    return selection;
                }
                if (z) {
                    anchorInfo = anchorInfo2;
                }
                if (selectableInfo.textLayoutResult.layoutInput.text.text.length() != anchorInfo.offset) {
                    return selection;
                }
                new Ref$BooleanRef().element = true;
            } else if (anchorInfo.offset != anchorInfo2.offset) {
                return selection;
            }
        }
        Selection selection2 = singleSelectionLayout.previousSelection;
        String str = selectableInfo.textLayoutResult.layoutInput.text.text;
        if (selection2 == null || str.length() == 0) {
            return selection;
        }
        boolean z2 = singleSelectionLayout.isStartHandle;
        String str2 = selectableInfo.textLayoutResult.layoutInput.text.text;
        int i = selectableInfo.rawStartHandleOffset;
        int length = str2.length();
        if (i == 0) {
            int iFindFollowingBreak = StringHelpers_androidKt.findFollowingBreak(0, str2);
            return z2 ? Selection.copy$default(selection, changeOffset(selection.start, selectableInfo, iFindFollowingBreak), null, true, 2) : Selection.copy$default(selection, null, changeOffset(selection.end, selectableInfo, iFindFollowingBreak), false, 1);
        }
        if (i == length) {
            int iFindPrecedingBreak = StringHelpers_androidKt.findPrecedingBreak(length, str2);
            return z2 ? Selection.copy$default(selection, changeOffset(selection.start, selectableInfo, iFindPrecedingBreak), null, false, 2) : Selection.copy$default(selection, null, changeOffset(selection.end, selectableInfo, iFindPrecedingBreak), true, 1);
        }
        boolean z3 = selection2.handlesCrossed;
        int iFindPrecedingBreak2 = z2 ^ z3 ? StringHelpers_androidKt.findPrecedingBreak(i, str2) : StringHelpers_androidKt.findFollowingBreak(i, str2);
        return z2 ? Selection.copy$default(selection, changeOffset(selection.start, selectableInfo, iFindPrecedingBreak2), null, z3, 2) : Selection.copy$default(selection, null, changeOffset(selection.end, selectableInfo, iFindPrecedingBreak2), z3, 1);
    }
}
