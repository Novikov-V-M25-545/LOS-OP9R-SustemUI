package com.android.systemui.desktop;

import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopTasksController$DesktopModeImpl$registerDesktopFirstListener$1;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DesktopFirstRepository {
    public final Map _isDisplayDesktopFirst = new LinkedHashMap();

    /* JADX INFO: renamed from: com.android.systemui.desktop.DesktopFirstRepository$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ Optional $desktopMode;
        public /* synthetic */ DesktopFirstRepository this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            DesktopTasksController.DesktopModeImpl desktopModeImpl = (DesktopTasksController.DesktopModeImpl) this.$desktopMode.get();
            DesktopFirstRepository desktopFirstRepository = this.this$0;
            DesktopTasksController desktopTasksController = desktopModeImpl.this$0;
            DesktopTasksController.logV$4("registerDesktopFirstListener", new Object[0]);
            if (desktopTasksController.desktopFirstListenerManager.isEmpty()) {
                throw new UnsupportedOperationException("DesktopFirstListenerManager is not available on this device");
            }
            ShellExecutor shellExecutor = desktopTasksController.mainExecutor;
            DesktopTasksController$DesktopModeImpl$registerDesktopFirstListener$1 desktopTasksController$DesktopModeImpl$registerDesktopFirstListener$1 = new DesktopTasksController$DesktopModeImpl$registerDesktopFirstListener$1();
            desktopTasksController$DesktopModeImpl$registerDesktopFirstListener$1.this$0 = desktopTasksController;
            desktopTasksController$DesktopModeImpl$registerDesktopFirstListener$1.$listener = desktopFirstRepository;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(desktopTasksController$DesktopModeImpl$registerDesktopFirstListener$1);
        }
    }

    public DesktopFirstRepository(Optional optional) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$desktopMode = optional;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(anonymousClass1);
    }
}
