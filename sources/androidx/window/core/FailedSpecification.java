package androidx.window.core;

import android.util.Log;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FailedSpecification extends SpecificationComputer {
    public WindowStrictModeException exception;
    public String message;
    public String tag;
    public Object value;
    public VerificationMode verificationMode;

    @Override // androidx.window.core.SpecificationComputer
    public final Object compute() throws WindowStrictModeException {
        int iOrdinal = this.verificationMode.ordinal();
        if (iOrdinal == 0) {
            throw this.exception;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        String str = this.tag;
        Object obj = this.value;
        Log.d(str, this.message + " value: " + obj);
        return null;
    }
}
