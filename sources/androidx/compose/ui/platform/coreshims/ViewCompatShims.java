package androidx.compose.ui.platform.coreshims;

import android.view.View;
import android.view.autofill.AutofillId;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ViewCompatShims {
    public static AutofillIdCompat getAutofillId(View view) {
        AutofillId autofillId = view.getAutofillId();
        AutofillIdCompat autofillIdCompat = new AutofillIdCompat();
        autofillIdCompat.mWrappedObj = autofillId;
        VarHandle.storeStoreFence();
        return autofillIdCompat;
    }
}
