package androidx.compose.foundation.text;

import androidx.compose.foundation.text.TextFieldKeyInput;
import androidx.compose.foundation.text.UndoManager;
import androidx.compose.foundation.text.selection.TextFieldPreparedSelection;
import androidx.compose.foundation.text.selection.TextPreparedSelectionState;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.TextFieldValue;
import com.android.app.viewcapture.data.ViewNode;
import java.util.Collections;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldKeyInput$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ KeyCommand f$0;
    public /* synthetic */ TextFieldKeyInput f$1;
    public /* synthetic */ Ref$BooleanRef f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Integer nextWordOffset;
        Integer previousWordOffset;
        Integer previousWordOffset2;
        Integer nextWordOffset2;
        TextLayoutResult textLayoutResult;
        TextLayoutResult textLayoutResult2;
        TextLayoutResultProxy textLayoutResultProxy;
        TextLayoutResultProxy textLayoutResultProxy2;
        Integer nextWordOffset3;
        Integer previousWordOffset3;
        Integer previousWordOffset4;
        Integer nextWordOffset4;
        TextLayoutResult textLayoutResult3;
        TextLayoutResult textLayoutResult4;
        TextLayoutResultProxy textLayoutResultProxy3;
        TextLayoutResultProxy textLayoutResultProxy4;
        UndoManager.Entry entry;
        KeyCommand keyCommand = this.f$0;
        TextFieldKeyInput textFieldKeyInput = this.f$1;
        Ref$BooleanRef ref$BooleanRef = this.f$2;
        TextFieldPreparedSelection textFieldPreparedSelection = (TextFieldPreparedSelection) obj;
        final int i = 4;
        final int i2 = 1;
        final int i3 = 0;
        TextFieldValue textFieldValue = null;
        switch (TextFieldKeyInput.WhenMappings.$EnumSwitchMapping$0[keyCommand.ordinal()]) {
            case 1:
                textFieldKeyInput.selectionManager.copy$foundation(false);
                break;
            case 2:
                textFieldKeyInput.selectionManager.paste$foundation();
                break;
            case 3:
                textFieldKeyInput.selectionManager.cut$foundation();
                break;
            case 4:
                textFieldPreparedSelection.state.cachedX = null;
                if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                    if (TextRange.m676getCollapsedimpl(textFieldPreparedSelection.selection)) {
                        textFieldPreparedSelection.moveCursorLeft();
                    } else if (!textFieldPreparedSelection.isLtr()) {
                        int iM678getMaximpl = TextRange.m678getMaximpl(textFieldPreparedSelection.selection);
                        textFieldPreparedSelection.setSelection(iM678getMaximpl, iM678getMaximpl);
                    } else {
                        int iM679getMinimpl = TextRange.m679getMinimpl(textFieldPreparedSelection.selection);
                        textFieldPreparedSelection.setSelection(iM679getMinimpl, iM679getMinimpl);
                    }
                }
                break;
            case 5:
                textFieldPreparedSelection.state.cachedX = null;
                if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                    if (TextRange.m676getCollapsedimpl(textFieldPreparedSelection.selection)) {
                        textFieldPreparedSelection.moveCursorRight();
                    } else if (!textFieldPreparedSelection.isLtr()) {
                        int iM679getMinimpl2 = TextRange.m679getMinimpl(textFieldPreparedSelection.selection);
                        textFieldPreparedSelection.setSelection(iM679getMinimpl2, iM679getMinimpl2);
                    } else {
                        int iM678getMaximpl2 = TextRange.m678getMaximpl(textFieldPreparedSelection.selection);
                        textFieldPreparedSelection.setSelection(iM678getMaximpl2, iM678getMaximpl2);
                    }
                }
                break;
            case 6:
                TextPreparedSelectionState textPreparedSelectionState = textFieldPreparedSelection.state;
                textPreparedSelectionState.cachedX = null;
                AnnotatedString annotatedString = textFieldPreparedSelection.annotatedString;
                if (annotatedString.text.length() > 0) {
                    if (!textFieldPreparedSelection.isLtr()) {
                        textPreparedSelectionState.cachedX = null;
                        if (annotatedString.text.length() > 0 && (nextWordOffset = textFieldPreparedSelection.getNextWordOffset()) != null) {
                            int iIntValue = nextWordOffset.intValue();
                            textFieldPreparedSelection.setSelection(iIntValue, iIntValue);
                        }
                    } else {
                        textPreparedSelectionState.cachedX = null;
                        if (annotatedString.text.length() > 0 && (previousWordOffset = textFieldPreparedSelection.getPreviousWordOffset()) != null) {
                            int iIntValue2 = previousWordOffset.intValue();
                            textFieldPreparedSelection.setSelection(iIntValue2, iIntValue2);
                        }
                    }
                }
                break;
            case 7:
                TextPreparedSelectionState textPreparedSelectionState2 = textFieldPreparedSelection.state;
                textPreparedSelectionState2.cachedX = null;
                AnnotatedString annotatedString2 = textFieldPreparedSelection.annotatedString;
                if (annotatedString2.text.length() > 0) {
                    if (!textFieldPreparedSelection.isLtr()) {
                        textPreparedSelectionState2.cachedX = null;
                        if (annotatedString2.text.length() > 0 && (previousWordOffset2 = textFieldPreparedSelection.getPreviousWordOffset()) != null) {
                            int iIntValue3 = previousWordOffset2.intValue();
                            textFieldPreparedSelection.setSelection(iIntValue3, iIntValue3);
                        }
                    } else {
                        textPreparedSelectionState2.cachedX = null;
                        if (annotatedString2.text.length() > 0 && (nextWordOffset2 = textFieldPreparedSelection.getNextWordOffset()) != null) {
                            int iIntValue4 = nextWordOffset2.intValue();
                            textFieldPreparedSelection.setSelection(iIntValue4, iIntValue4);
                        }
                    }
                }
                break;
            case 8:
                textFieldPreparedSelection.moveCursorPrevByParagraph();
                break;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                textFieldPreparedSelection.moveCursorNextByParagraph();
                break;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResult = textFieldPreparedSelection.layoutResult) != null) {
                    int iJumpByLinesOffset = textFieldPreparedSelection.jumpByLinesOffset(textLayoutResult, -1);
                    textFieldPreparedSelection.setSelection(iJumpByLinesOffset, iJumpByLinesOffset);
                }
                break;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResult2 = textFieldPreparedSelection.layoutResult) != null) {
                    int iJumpByLinesOffset2 = textFieldPreparedSelection.jumpByLinesOffset(textLayoutResult2, 1);
                    textFieldPreparedSelection.setSelection(iJumpByLinesOffset2, iJumpByLinesOffset2);
                }
                break;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResultProxy = textFieldPreparedSelection.layoutResultProxy) != null) {
                    int iJumpByPagesOffset = textFieldPreparedSelection.jumpByPagesOffset(textLayoutResultProxy, -1);
                    textFieldPreparedSelection.setSelection(iJumpByPagesOffset, iJumpByPagesOffset);
                }
                break;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResultProxy2 = textFieldPreparedSelection.layoutResultProxy) != null) {
                    int iJumpByPagesOffset2 = textFieldPreparedSelection.jumpByPagesOffset(textLayoutResultProxy2, 1);
                    textFieldPreparedSelection.setSelection(iJumpByPagesOffset2, iJumpByPagesOffset2);
                }
                break;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                textFieldPreparedSelection.moveCursorToLineStart();
                break;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                textFieldPreparedSelection.moveCursorToLineEnd();
                break;
            case 16:
                textFieldPreparedSelection.state.cachedX = null;
                if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                    if (!textFieldPreparedSelection.isLtr()) {
                        textFieldPreparedSelection.moveCursorToLineEnd();
                    } else {
                        textFieldPreparedSelection.moveCursorToLineStart();
                    }
                }
                break;
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                textFieldPreparedSelection.state.cachedX = null;
                if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                    if (!textFieldPreparedSelection.isLtr()) {
                        textFieldPreparedSelection.moveCursorToLineStart();
                    } else {
                        textFieldPreparedSelection.moveCursorToLineEnd();
                    }
                }
                break;
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                textFieldPreparedSelection.state.cachedX = null;
                if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                    textFieldPreparedSelection.setSelection(0, 0);
                }
                break;
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                textFieldPreparedSelection.state.cachedX = null;
                AnnotatedString annotatedString3 = textFieldPreparedSelection.annotatedString;
                if (annotatedString3.text.length() > 0) {
                    int length = annotatedString3.text.length();
                    textFieldPreparedSelection.setSelection(length, length);
                }
                break;
            case 20:
                List listDeleteIfSelectedOr = textFieldPreparedSelection.deleteIfSelectedOr(new Function1() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda1
                    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object invoke(java.lang.Object r9) {
                        /*
                            Method dump skipped, instruction units count: 208
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda1.invoke(java.lang.Object):java.lang.Object");
                    }
                });
                if (listDeleteIfSelectedOr != null) {
                    textFieldKeyInput.apply(listDeleteIfSelectedOr);
                }
                break;
            case 21:
                List listDeleteIfSelectedOr2 = textFieldPreparedSelection.deleteIfSelectedOr(new Function1() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda1
                    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object invoke(java.lang.Object r9) {
                        /*
                            Method dump skipped, instruction units count: 208
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda1.invoke(java.lang.Object):java.lang.Object");
                    }
                });
                if (listDeleteIfSelectedOr2 != null) {
                    textFieldKeyInput.apply(listDeleteIfSelectedOr2);
                }
                break;
            case 22:
                final int i4 = 2;
                List listDeleteIfSelectedOr3 = textFieldPreparedSelection.deleteIfSelectedOr(new Function1() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda1
                    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object invoke(java.lang.Object r9) {
                        /*
                            Method dump skipped, instruction units count: 208
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda1.invoke(java.lang.Object):java.lang.Object");
                    }
                });
                if (listDeleteIfSelectedOr3 != null) {
                    textFieldKeyInput.apply(listDeleteIfSelectedOr3);
                }
                break;
            case 23:
                final int i5 = 3;
                List listDeleteIfSelectedOr4 = textFieldPreparedSelection.deleteIfSelectedOr(new Function1() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda1
                    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object invoke(java.lang.Object r9) {
                        /*
                            Method dump skipped, instruction units count: 208
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda1.invoke(java.lang.Object):java.lang.Object");
                    }
                });
                if (listDeleteIfSelectedOr4 != null) {
                    textFieldKeyInput.apply(listDeleteIfSelectedOr4);
                }
                break;
            case 24:
                List listDeleteIfSelectedOr5 = textFieldPreparedSelection.deleteIfSelectedOr(new Function1() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda1
                    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object invoke(java.lang.Object r9) {
                        /*
                            Method dump skipped, instruction units count: 208
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda1.invoke(java.lang.Object):java.lang.Object");
                    }
                });
                if (listDeleteIfSelectedOr5 != null) {
                    textFieldKeyInput.apply(listDeleteIfSelectedOr5);
                }
                break;
            case 25:
                final int i6 = 5;
                List listDeleteIfSelectedOr6 = textFieldPreparedSelection.deleteIfSelectedOr(new Function1() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda1
                    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object invoke(java.lang.Object r9) {
                        /*
                            Method dump skipped, instruction units count: 208
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda1.invoke(java.lang.Object):java.lang.Object");
                    }
                });
                if (listDeleteIfSelectedOr6 != null) {
                    textFieldKeyInput.apply(listDeleteIfSelectedOr6);
                }
                break;
            case 26:
                if (!textFieldKeyInput.singleLine) {
                    textFieldKeyInput.apply(Collections.singletonList(new CommitTextCommand("\n", 1)));
                } else {
                    ref$BooleanRef.element = ((Boolean) textFieldKeyInput.state.onImeActionPerformedWithResult.invoke(ImeAction.m695boximpl(textFieldKeyInput.imeAction))).booleanValue();
                }
                break;
            case 27:
                if (!textFieldKeyInput.singleLine) {
                    textFieldKeyInput.apply(Collections.singletonList(new CommitTextCommand("\t", 1)));
                } else {
                    ref$BooleanRef.element = false;
                }
                break;
            case 28:
                textFieldPreparedSelection.state.cachedX = null;
                AnnotatedString annotatedString4 = textFieldPreparedSelection.annotatedString;
                if (annotatedString4.text.length() > 0) {
                    textFieldPreparedSelection.setSelection(0, annotatedString4.text.length());
                }
                break;
            case 29:
                textFieldPreparedSelection.moveCursorLeft();
                textFieldPreparedSelection.selectMovement();
                break;
            case 30:
                textFieldPreparedSelection.moveCursorRight();
                textFieldPreparedSelection.selectMovement();
                break;
            case 31:
                TextPreparedSelectionState textPreparedSelectionState3 = textFieldPreparedSelection.state;
                textPreparedSelectionState3.cachedX = null;
                AnnotatedString annotatedString5 = textFieldPreparedSelection.annotatedString;
                if (annotatedString5.text.length() > 0) {
                    if (textFieldPreparedSelection.isLtr()) {
                        textPreparedSelectionState3.cachedX = null;
                        if (annotatedString5.text.length() > 0 && (previousWordOffset3 = textFieldPreparedSelection.getPreviousWordOffset()) != null) {
                            int iIntValue5 = previousWordOffset3.intValue();
                            textFieldPreparedSelection.setSelection(iIntValue5, iIntValue5);
                        }
                    } else {
                        textPreparedSelectionState3.cachedX = null;
                        if (annotatedString5.text.length() > 0 && (nextWordOffset3 = textFieldPreparedSelection.getNextWordOffset()) != null) {
                            int iIntValue6 = nextWordOffset3.intValue();
                            textFieldPreparedSelection.setSelection(iIntValue6, iIntValue6);
                        }
                    }
                }
                textFieldPreparedSelection.selectMovement();
                break;
            case LineageHardwareManager.FEATURE_KEY_DISABLE /* 32 */:
                TextPreparedSelectionState textPreparedSelectionState4 = textFieldPreparedSelection.state;
                textPreparedSelectionState4.cachedX = null;
                AnnotatedString annotatedString6 = textFieldPreparedSelection.annotatedString;
                if (annotatedString6.text.length() > 0) {
                    if (textFieldPreparedSelection.isLtr()) {
                        textPreparedSelectionState4.cachedX = null;
                        if (annotatedString6.text.length() > 0 && (nextWordOffset4 = textFieldPreparedSelection.getNextWordOffset()) != null) {
                            int iIntValue7 = nextWordOffset4.intValue();
                            textFieldPreparedSelection.setSelection(iIntValue7, iIntValue7);
                        }
                    } else {
                        textPreparedSelectionState4.cachedX = null;
                        if (annotatedString6.text.length() > 0 && (previousWordOffset4 = textFieldPreparedSelection.getPreviousWordOffset()) != null) {
                            int iIntValue8 = previousWordOffset4.intValue();
                            textFieldPreparedSelection.setSelection(iIntValue8, iIntValue8);
                        }
                    }
                }
                textFieldPreparedSelection.selectMovement();
                break;
            case 33:
                textFieldPreparedSelection.moveCursorPrevByParagraph();
                textFieldPreparedSelection.selectMovement();
                break;
            case 34:
                textFieldPreparedSelection.moveCursorNextByParagraph();
                textFieldPreparedSelection.selectMovement();
                break;
            case 35:
                textFieldPreparedSelection.moveCursorToLineStart();
                textFieldPreparedSelection.selectMovement();
                break;
            case 36:
                textFieldPreparedSelection.moveCursorToLineEnd();
                textFieldPreparedSelection.selectMovement();
                break;
            case 37:
                textFieldPreparedSelection.state.cachedX = null;
                if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                    if (textFieldPreparedSelection.isLtr()) {
                        textFieldPreparedSelection.moveCursorToLineStart();
                    } else {
                        textFieldPreparedSelection.moveCursorToLineEnd();
                    }
                }
                textFieldPreparedSelection.selectMovement();
                break;
            case 38:
                textFieldPreparedSelection.state.cachedX = null;
                if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                    if (textFieldPreparedSelection.isLtr()) {
                        textFieldPreparedSelection.moveCursorToLineEnd();
                    } else {
                        textFieldPreparedSelection.moveCursorToLineStart();
                    }
                }
                textFieldPreparedSelection.selectMovement();
                break;
            case 39:
                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResult3 = textFieldPreparedSelection.layoutResult) != null) {
                    int iJumpByLinesOffset3 = textFieldPreparedSelection.jumpByLinesOffset(textLayoutResult3, -1);
                    textFieldPreparedSelection.setSelection(iJumpByLinesOffset3, iJumpByLinesOffset3);
                }
                textFieldPreparedSelection.selectMovement();
                break;
            case 40:
                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResult4 = textFieldPreparedSelection.layoutResult) != null) {
                    int iJumpByLinesOffset4 = textFieldPreparedSelection.jumpByLinesOffset(textLayoutResult4, 1);
                    textFieldPreparedSelection.setSelection(iJumpByLinesOffset4, iJumpByLinesOffset4);
                }
                textFieldPreparedSelection.selectMovement();
                break;
            case 41:
                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResultProxy3 = textFieldPreparedSelection.layoutResultProxy) != null) {
                    int iJumpByPagesOffset3 = textFieldPreparedSelection.jumpByPagesOffset(textLayoutResultProxy3, -1);
                    textFieldPreparedSelection.setSelection(iJumpByPagesOffset3, iJumpByPagesOffset3);
                }
                textFieldPreparedSelection.selectMovement();
                break;
            case 42:
                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResultProxy4 = textFieldPreparedSelection.layoutResultProxy) != null) {
                    int iJumpByPagesOffset4 = textFieldPreparedSelection.jumpByPagesOffset(textLayoutResultProxy4, 1);
                    textFieldPreparedSelection.setSelection(iJumpByPagesOffset4, iJumpByPagesOffset4);
                }
                textFieldPreparedSelection.selectMovement();
                break;
            case 43:
                textFieldPreparedSelection.state.cachedX = null;
                if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                    textFieldPreparedSelection.setSelection(0, 0);
                }
                textFieldPreparedSelection.selectMovement();
                break;
            case 44:
                textFieldPreparedSelection.state.cachedX = null;
                AnnotatedString annotatedString7 = textFieldPreparedSelection.annotatedString;
                if (annotatedString7.text.length() > 0) {
                    int length2 = annotatedString7.text.length();
                    textFieldPreparedSelection.setSelection(length2, length2);
                }
                textFieldPreparedSelection.selectMovement();
                break;
            case 45:
                textFieldPreparedSelection.state.cachedX = null;
                if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                    long j = textFieldPreparedSelection.selection;
                    int i7 = TextRange.$r8$clinit;
                    int i8 = (int) (j & 4294967295L);
                    textFieldPreparedSelection.setSelection(i8, i8);
                }
                break;
            case 46:
                textFieldKeyInput.undoManager.makeSnapshot(TextFieldValue.m699copy3r_uNRQ$default(textFieldPreparedSelection.currentValue, textFieldPreparedSelection.annotatedString, textFieldPreparedSelection.selection, 4));
                UndoManager undoManager = textFieldKeyInput.undoManager;
                UndoManager.Entry entry2 = undoManager.undoStack;
                if (entry2 != null && (entry = entry2.next) != null) {
                    undoManager.undoStack = entry;
                    undoManager.storedCharacters -= entry2.value.annotatedString.text.length();
                    undoManager.redoStack = new UndoManager.Entry(undoManager.redoStack, entry2.value);
                    textFieldValue = entry.value;
                }
                if (textFieldValue != null) {
                    textFieldKeyInput.onValueChange.invoke(textFieldValue);
                }
                break;
            case 47:
                UndoManager undoManager2 = textFieldKeyInput.undoManager;
                UndoManager.Entry entry3 = undoManager2.redoStack;
                if (entry3 != null) {
                    undoManager2.redoStack = entry3.next;
                    TextFieldValue textFieldValue2 = entry3.value;
                    undoManager2.undoStack = new UndoManager.Entry(undoManager2.undoStack, textFieldValue2);
                    undoManager2.storedCharacters = textFieldValue2.annotatedString.text.length() + undoManager2.storedCharacters;
                    textFieldValue = entry3.value;
                }
                if (textFieldValue != null) {
                    textFieldKeyInput.onValueChange.invoke(textFieldValue);
                }
                break;
            case 48:
            case 49:
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
