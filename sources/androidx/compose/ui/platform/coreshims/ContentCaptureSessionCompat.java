package androidx.compose.ui.platform.coreshims;

import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContentCaptureSessionCompat {
    public View mView;
    public Object mWrappedObj;

    public final AutofillId newAutofillId(long j) {
        return ((ContentCaptureSession) this.mWrappedObj).newAutofillId((AutofillId) ViewCompatShims.getAutofillId(this.mView).mWrappedObj, j);
    }
}
