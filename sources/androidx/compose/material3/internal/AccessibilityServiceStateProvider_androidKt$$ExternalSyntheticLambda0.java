package androidx.compose.material3.internal;

import android.view.accessibility.AccessibilityManager;
import androidx.lifecycle.Lifecycle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Listener f$0;
    public /* synthetic */ AccessibilityManager f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Listener listener = this.f$0;
        AccessibilityManager accessibilityManager = this.f$1;
        if (((Lifecycle.Event) obj) == Lifecycle.Event.ON_RESUME) {
            listener.getClass();
            listener.accessibilityEnabled$delegate.setValue(Boolean.valueOf(accessibilityManager.isEnabled()));
            accessibilityManager.addAccessibilityStateChangeListener(listener);
            Listener$touchExplorationListener$1 listener$touchExplorationListener$1 = listener.touchExplorationListener;
            if (listener$touchExplorationListener$1 != null) {
                listener$touchExplorationListener$1.enabled$delegate.setValue(Boolean.valueOf(accessibilityManager.isTouchExplorationEnabled()));
                accessibilityManager.addTouchExplorationStateChangeListener(listener$touchExplorationListener$1);
            }
            Listener$otherA11yServicesListener$1 listener$otherA11yServicesListener$1 = listener.otherA11yServicesListener;
            if (listener$otherA11yServicesListener$1 != null) {
                listener$otherA11yServicesListener$1.switchAccessEnabled$delegate.setValue(Boolean.valueOf(Listener.getSwitchAccessEnabled(accessibilityManager)));
                listener$otherA11yServicesListener$1.voiceAccessEnabled$delegate.setValue(Boolean.valueOf(Listener.getVoiceAccessEnabled(accessibilityManager)));
                accessibilityManager.addAccessibilityServicesStateChangeListener(listener$otherA11yServicesListener$1);
            }
        }
        return Unit.INSTANCE;
    }
}
