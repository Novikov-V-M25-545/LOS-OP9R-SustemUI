package com.android.systemui.shade;

import android.os.Bundle;
import com.android.systemui.demomode.DemoMode;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeHeaderController$demoModeReceiver$1 implements DemoMode {
    public /* synthetic */ ShadeHeaderController this$0;

    @Override // com.android.systemui.demomode.DemoMode
    public final List demoCommands() {
        return Collections.singletonList("clock");
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(Bundle bundle, String str) {
        this.this$0.clock.dispatchDemoCommand(bundle, str);
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        this.this$0.clock.onDemoModeFinished();
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        this.this$0.clock.mDemoMode = true;
    }
}
