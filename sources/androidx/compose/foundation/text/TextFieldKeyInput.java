package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextPreparedSelectionState;
import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.FinishComposingTextCommand;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldKeyInput {
    public boolean editable;
    public int imeAction;
    public DeadKeyCombiner keyCombiner;
    public KeyMapping keyMapping;
    public OffsetMapping offsetMapping;
    public Function1 onValueChange;
    public TextPreparedSelectionState preparedSelectionState;
    public TextFieldSelectionManager selectionManager;
    public boolean singleLine;
    public LegacyTextFieldState state;
    public UndoManager undoManager;
    public TextFieldValue value;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KeyCommand.values().length];
            try {
                KeyCommand keyCommand = KeyCommand.LEFT_CHAR;
                iArr[17] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                KeyCommand keyCommand2 = KeyCommand.LEFT_CHAR;
                iArr[18] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                KeyCommand keyCommand3 = KeyCommand.LEFT_CHAR;
                iArr[19] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                KeyCommand keyCommand4 = KeyCommand.LEFT_CHAR;
                iArr[0] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                KeyCommand keyCommand5 = KeyCommand.LEFT_CHAR;
                iArr[1] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                KeyCommand keyCommand6 = KeyCommand.LEFT_CHAR;
                iArr[3] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                KeyCommand keyCommand7 = KeyCommand.LEFT_CHAR;
                iArr[2] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                KeyCommand keyCommand8 = KeyCommand.LEFT_CHAR;
                iArr[5] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                KeyCommand keyCommand9 = KeyCommand.LEFT_CHAR;
                iArr[4] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                KeyCommand keyCommand10 = KeyCommand.LEFT_CHAR;
                iArr[10] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                KeyCommand keyCommand11 = KeyCommand.LEFT_CHAR;
                iArr[11] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                KeyCommand keyCommand12 = KeyCommand.LEFT_CHAR;
                iArr[13] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                KeyCommand keyCommand13 = KeyCommand.LEFT_CHAR;
                iArr[14] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                KeyCommand keyCommand14 = KeyCommand.LEFT_CHAR;
                iArr[6] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                KeyCommand keyCommand15 = KeyCommand.LEFT_CHAR;
                iArr[7] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                KeyCommand keyCommand16 = KeyCommand.LEFT_CHAR;
                iArr[8] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                KeyCommand keyCommand17 = KeyCommand.LEFT_CHAR;
                iArr[9] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                KeyCommand keyCommand18 = KeyCommand.LEFT_CHAR;
                iArr[15] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                KeyCommand keyCommand19 = KeyCommand.LEFT_CHAR;
                iArr[16] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                KeyCommand keyCommand20 = KeyCommand.LEFT_CHAR;
                iArr[20] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                KeyCommand keyCommand21 = KeyCommand.LEFT_CHAR;
                iArr[21] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                KeyCommand keyCommand22 = KeyCommand.LEFT_CHAR;
                iArr[22] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                KeyCommand keyCommand23 = KeyCommand.LEFT_CHAR;
                iArr[23] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                KeyCommand keyCommand24 = KeyCommand.LEFT_CHAR;
                iArr[24] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                KeyCommand keyCommand25 = KeyCommand.LEFT_CHAR;
                iArr[25] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                KeyCommand keyCommand26 = KeyCommand.LEFT_CHAR;
                iArr[44] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                KeyCommand keyCommand27 = KeyCommand.LEFT_CHAR;
                iArr[45] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                KeyCommand keyCommand28 = KeyCommand.LEFT_CHAR;
                iArr[26] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                KeyCommand keyCommand29 = KeyCommand.LEFT_CHAR;
                iArr[27] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                KeyCommand keyCommand30 = KeyCommand.LEFT_CHAR;
                iArr[28] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                KeyCommand keyCommand31 = KeyCommand.LEFT_CHAR;
                iArr[35] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                KeyCommand keyCommand32 = KeyCommand.LEFT_CHAR;
                iArr[36] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                KeyCommand keyCommand33 = KeyCommand.LEFT_CHAR;
                iArr[38] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                KeyCommand keyCommand34 = KeyCommand.LEFT_CHAR;
                iArr[37] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                KeyCommand keyCommand35 = KeyCommand.LEFT_CHAR;
                iArr[39] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                KeyCommand keyCommand36 = KeyCommand.LEFT_CHAR;
                iArr[40] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                KeyCommand keyCommand37 = KeyCommand.LEFT_CHAR;
                iArr[41] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                KeyCommand keyCommand38 = KeyCommand.LEFT_CHAR;
                iArr[42] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                KeyCommand keyCommand39 = KeyCommand.LEFT_CHAR;
                iArr[29] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                KeyCommand keyCommand40 = KeyCommand.LEFT_CHAR;
                iArr[30] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                KeyCommand keyCommand41 = KeyCommand.LEFT_CHAR;
                iArr[31] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                KeyCommand keyCommand42 = KeyCommand.LEFT_CHAR;
                iArr[32] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                KeyCommand keyCommand43 = KeyCommand.LEFT_CHAR;
                iArr[33] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                KeyCommand keyCommand44 = KeyCommand.LEFT_CHAR;
                iArr[34] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                KeyCommand keyCommand45 = KeyCommand.LEFT_CHAR;
                iArr[43] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                KeyCommand keyCommand46 = KeyCommand.LEFT_CHAR;
                iArr[46] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                KeyCommand keyCommand47 = KeyCommand.LEFT_CHAR;
                iArr[47] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                KeyCommand keyCommand48 = KeyCommand.LEFT_CHAR;
                iArr[48] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                KeyCommand keyCommand49 = KeyCommand.LEFT_CHAR;
                iArr[12] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void apply(List list) {
        EditProcessor editProcessor = this.state.processor;
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(0, new FinishComposingTextCommand());
        this.onValueChange.invoke(editProcessor.apply(arrayList));
    }
}
