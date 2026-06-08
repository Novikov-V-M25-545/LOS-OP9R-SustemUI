package androidx.fragment.app.strictmode;

import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FragmentStrictMode$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ String f$0;
    public /* synthetic */ Violation f$1;

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f$0;
        Violation violation = this.f$1;
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, violation);
        throw violation;
    }
}
