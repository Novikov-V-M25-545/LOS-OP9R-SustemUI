package androidx.core.view.insets;

import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.insets.SystemBarStateMonitor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SystemBarStateMonitor$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ SystemBarStateMonitor f$0;

    @Override // java.lang.Runnable
    public final void run() {
        SystemBarStateMonitor.AnonymousClass1 anonymousClass1 = this.f$0.mDetector;
        ViewParent parent = anonymousClass1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(anonymousClass1);
        }
    }
}
