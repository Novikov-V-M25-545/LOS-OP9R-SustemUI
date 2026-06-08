package androidx.compose.foundation.text.input.internal;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.platform.PlatformTextInputMethodRequest;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.intl.Locale;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.emoji2.text.EmojiCompat;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LegacyTextInputMethodRequest implements PlatformTextInputMethodRequest {
    public Lazy baseInputConnection$delegate;
    public LegacyCursorAnchorInfoController cursorAnchorInfoController;
    public Rect focusedRect;
    public List ics;
    public ImeOptions imeOptions;
    public InputMethodManager inputMethodManager;
    public LegacyTextFieldState legacyTextFieldState;
    public Function1 onEditCommand;
    public Function1 onImeActionPerformed;
    public TextFieldValue state;
    public TextFieldSelectionManager textFieldSelectionManager;
    public View view;
    public ViewConfiguration viewConfiguration;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest$createInputConnection$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public /* synthetic */ LegacyTextInputMethodRequest this$0;
    }

    @Override // androidx.compose.ui.platform.PlatformTextInputMethodRequest
    public final InputConnection createInputConnection(EditorInfo editorInfo) {
        int i;
        int i2;
        TextFieldValue textFieldValue = this.state;
        String str = textFieldValue.annotatedString.text;
        long j = textFieldValue.selection;
        ImeOptions imeOptions = this.imeOptions;
        int i3 = imeOptions.imeAction;
        int i4 = imeOptions.keyboardType;
        boolean z = imeOptions.singleLine;
        if (i3 == 1) {
            i = z ? 6 : 0;
        } else if (i3 == 0) {
            i = 1;
        } else if (i3 == 2) {
            i = 2;
        } else if (i3 == 6) {
            i = 5;
        } else if (i3 == 5) {
            i = 7;
        } else if (i3 == 3) {
            i = 3;
        } else if (i3 == 4) {
            i = 4;
        } else {
            if (i3 != 7) {
                throw new IllegalStateException("invalid ImeAction");
            }
        }
        editorInfo.imeOptions = i;
        LocaleList localeList = imeOptions.hintLocales;
        if (Intrinsics.areEqual(localeList, LocaleList.Empty)) {
            editorInfo.hintLocales = null;
        } else {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(localeList, 10));
            Iterator it = localeList.localeList.iterator();
            while (it.hasNext()) {
                arrayList.add(((Locale) it.next()).platformLocale);
            }
            java.util.Locale[] localeArr = (java.util.Locale[]) arrayList.toArray(new java.util.Locale[0]);
            editorInfo.hintLocales = new android.os.LocaleList((java.util.Locale[]) Arrays.copyOf(localeArr, localeArr.length));
        }
        if (i4 == 1) {
            i2 = 1;
        } else if (i4 == 2) {
            editorInfo.imeOptions |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            i2 = 1;
        } else if (i4 == 3) {
            i2 = 2;
        } else if (i4 == 4) {
            i2 = 3;
        } else if (i4 == 5) {
            i2 = 17;
        } else if (i4 == 6) {
            i2 = 33;
        } else if (i4 == 7) {
            i2 = 129;
        } else if (i4 == 8) {
            i2 = 18;
        } else {
            if (i4 != 9) {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
            i2 = 8194;
        }
        editorInfo.inputType = i2;
        if (!z && (i2 & 1) == 1) {
            editorInfo.inputType = 131072 | i2;
            if (imeOptions.imeAction == 1) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        int i5 = editorInfo.inputType;
        if ((i5 & 1) == 1) {
            int i6 = imeOptions.capitalization;
            if (i6 == 1) {
                editorInfo.inputType = i5 | LineageHardwareManager.FEATURE_AUTO_CONTRAST;
            } else if (i6 == 2) {
                editorInfo.inputType = i5 | LineageHardwareManager.FEATURE_DISPLAY_MODES;
            } else if (i6 == 3) {
                editorInfo.inputType = i5 | LineageHardwareManager.FEATURE_READING_ENHANCEMENT;
            }
            if (imeOptions.autoCorrect) {
                editorInfo.inputType |= 32768;
            }
        }
        int i7 = TextRange.$r8$clinit;
        editorInfo.initialSelStart = (int) (j >> 32);
        editorInfo.initialSelEnd = (int) (j & 4294967295L);
        editorInfo.setInitialSurroundingSubText(str, 0);
        editorInfo.imeOptions |= 33554432;
        if (i4 == 7 || i4 == 8) {
            editorInfo.setStylusHandwritingEnabled(false);
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
        } else {
            editorInfo.setStylusHandwritingEnabled(true);
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
            editorInfo.setSupportedHandwritingGestures(Arrays.asList(SelectGesture.class, DeleteGesture.class, SelectRangeGesture.class, DeleteRangeGesture.class, JoinOrSplitGesture.class, InsertGesture.class, RemoveSpaceGesture.class));
            editorInfo.setSupportedHandwritingGesturePreviews(ArraysKt.toSet(new Class[]{SelectGesture.class, DeleteGesture.class, SelectRangeGesture.class, DeleteRangeGesture.class}));
        }
        Function1 function1 = LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory;
        if (EmojiCompat.isConfigured()) {
            EmojiCompat.get().updateEditorInfo(editorInfo);
        }
        TextFieldValue textFieldValue2 = this.state;
        boolean z2 = this.imeOptions.autoCorrect;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        LegacyTextFieldState legacyTextFieldState = this.legacyTextFieldState;
        TextFieldSelectionManager textFieldSelectionManager = this.textFieldSelectionManager;
        ViewConfiguration viewConfiguration = this.viewConfiguration;
        RecordingInputConnection recordingInputConnection = new RecordingInputConnection();
        recordingInputConnection.eventCallback = anonymousClass1;
        recordingInputConnection.autoCorrect = z2;
        recordingInputConnection.legacyTextFieldState = legacyTextFieldState;
        recordingInputConnection.textFieldSelectionManager = textFieldSelectionManager;
        recordingInputConnection.viewConfiguration = viewConfiguration;
        recordingInputConnection.textFieldValue = textFieldValue2;
        recordingInputConnection.editCommands = new ArrayList();
        recordingInputConnection.isActive = true;
        VarHandle.storeStoreFence();
        this.ics.add(new WeakReference(recordingInputConnection));
        return recordingInputConnection;
    }
}
