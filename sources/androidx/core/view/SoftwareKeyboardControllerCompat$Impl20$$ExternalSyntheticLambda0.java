package androidx.core.view;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SoftwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ View f$0;

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f$0;
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
    }
}
