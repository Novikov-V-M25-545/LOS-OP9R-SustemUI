package androidx.core.view.insets;

import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SystemBarStateMonitor$$ExternalSyntheticLambda0 implements OnApplyWindowInsetsListener {
    public /* synthetic */ SystemBarStateMonitor f$0;

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        SystemBarStateMonitor systemBarStateMonitor = this.f$0;
        WindowInsetsCompat.Impl impl = windowInsetsCompat.mImpl;
        Insets insetsMin = Insets.min(impl.getInsets(519), impl.getInsets(64));
        Insets insetsMin2 = Insets.min(impl.getInsetsIgnoringVisibility(519), impl.getInsetsIgnoringVisibility(64));
        if (!insetsMin.equals(systemBarStateMonitor.mInsets) || !insetsMin2.equals(systemBarStateMonitor.mInsetsIgnoringVisibility)) {
            systemBarStateMonitor.mInsets = insetsMin;
            systemBarStateMonitor.mInsetsIgnoringVisibility = insetsMin2;
            for (int size = systemBarStateMonitor.mCallbacks.size() - 1; size >= 0; size--) {
                ProtectionGroup protectionGroup = (ProtectionGroup) systemBarStateMonitor.mCallbacks.get(size);
                protectionGroup.mInsets = insetsMin;
                protectionGroup.mInsetsIgnoringVisibility = insetsMin2;
                protectionGroup.updateInsets();
            }
        }
        return windowInsetsCompat;
    }
}
