package androidx.compose.material3.internal;

import android.view.accessibility.AccessibilityManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Listener f$0;
    public /* synthetic */ AccessibilityManager f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Listener listener = this.f$0;
        AccessibilityManager accessibilityManager = this.f$1;
        listener.getClass();
        accessibilityManager.removeAccessibilityStateChangeListener(listener);
        Listener$touchExplorationListener$1 listener$touchExplorationListener$1 = listener.touchExplorationListener;
        if (listener$touchExplorationListener$1 != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(listener$touchExplorationListener$1);
        }
        Listener$otherA11yServicesListener$1 listener$otherA11yServicesListener$1 = listener.otherA11yServicesListener;
        if (listener$otherA11yServicesListener$1 != null) {
            accessibilityManager.removeAccessibilityServicesStateChangeListener(listener$otherA11yServicesListener$1);
        }
        return Unit.INSTANCE;
    }
}
