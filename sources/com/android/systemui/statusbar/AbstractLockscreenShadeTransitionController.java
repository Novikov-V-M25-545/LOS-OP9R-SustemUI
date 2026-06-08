package com.android.systemui.statusbar;

import android.content.Context;
import android.content.res.Configuration;
import android.util.IndentingPrintWriter;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SplitShadeStateControllerImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractLockscreenShadeTransitionController implements Dumpable {
    public final Context context;
    public float dragDownAmount;
    public final SplitShadeStateControllerImpl splitShadeStateController;
    public boolean useSplitShade;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.AbstractLockscreenShadeTransitionController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ AbstractLockscreenShadeTransitionController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            AbstractLockscreenShadeTransitionController abstractLockscreenShadeTransitionController = this.this$0;
            abstractLockscreenShadeTransitionController.useSplitShade = abstractLockscreenShadeTransitionController.splitShadeStateController.shouldUseSplitNotificationShade(abstractLockscreenShadeTransitionController.context.getResources());
            abstractLockscreenShadeTransitionController.updateResources();
        }
    }

    public AbstractLockscreenShadeTransitionController(Context context, ConfigurationController configurationController, DumpManager dumpManager, SplitShadeStateControllerImpl splitShadeStateControllerImpl) {
        this.context = context;
        this.splitShadeStateController = splitShadeStateControllerImpl;
        this.useSplitShade = splitShadeStateControllerImpl.shouldUseSplitNotificationShade(context.getResources());
        updateResources();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass1);
        dumpManager.registerDumpable(this);
    }

    public abstract void dump(IndentingPrintWriter indentingPrintWriter);

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        dump(new IndentingPrintWriter(printWriter, "  "));
    }

    public abstract void updateResources();
}
