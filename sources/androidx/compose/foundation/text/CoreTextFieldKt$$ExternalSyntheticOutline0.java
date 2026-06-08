package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.focus.FocusRequester;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class CoreTextFieldKt$$ExternalSyntheticOutline0 {
    public static FocusRequester m(Composer composer) {
        FocusRequester focusRequester = new FocusRequester();
        composer.updateRememberedValue(focusRequester);
        return focusRequester;
    }
}
