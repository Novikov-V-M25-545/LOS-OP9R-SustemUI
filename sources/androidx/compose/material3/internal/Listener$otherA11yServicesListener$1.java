package androidx.compose.material3.internal;

import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.ParcelableSnapshotMutableState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Listener$otherA11yServicesListener$1 implements AccessibilityManager.AccessibilityServicesStateChangeListener {
    public ParcelableSnapshotMutableState switchAccessEnabled$delegate;
    public /* synthetic */ Listener this$0;
    public ParcelableSnapshotMutableState voiceAccessEnabled$delegate;

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener
    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        this.switchAccessEnabled$delegate.setValue(Boolean.valueOf(Listener.getSwitchAccessEnabled(accessibilityManager)));
        this.voiceAccessEnabled$delegate.setValue(Boolean.valueOf(Listener.getVoiceAccessEnabled(accessibilityManager)));
    }
}
