package com.android.systemui.communal.widgets;

import android.os.IBinder;
import android.os.IInterface;
import com.android.server.servicewatcher.ServiceWatcher;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlanceableHubWidgetManager implements ServiceWatcher.ServiceListener {
    public final Executor bgExecutor;
    public final CoroutineScope bgScope;
    public final Logger logger;
    public final Lazy serviceWatcher$delegate;
    public final Flow widgets;

    public GlanceableHubWidgetManager(Executor executor, CoroutineScope coroutineScope, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper, LogBuffer logBuffer, GlanceableHubWidgetManagerServiceWatcherFactoryImpl glanceableHubWidgetManagerServiceWatcherFactoryImpl) {
        this.bgExecutor = executor;
        this.bgScope = coroutineScope;
        glanceableHubMultiUserHelper.getClass();
        this.logger = new Logger(logBuffer, "GlanceableHubWidgetManager");
        GlanceableHubWidgetManager$$ExternalSyntheticLambda2 glanceableHubWidgetManager$$ExternalSyntheticLambda2 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda2(0);
        glanceableHubWidgetManager$$ExternalSyntheticLambda2.f$0 = glanceableHubWidgetManagerServiceWatcherFactoryImpl;
        glanceableHubWidgetManager$$ExternalSyntheticLambda2.f$1 = this;
        VarHandle.storeStoreFence();
        this.serviceWatcher$delegate = LazyKt__LazyJVMKt.lazy(glanceableHubWidgetManager$$ExternalSyntheticLambda2);
        this.widgets = FlowConflatedKt.conflatedCallbackFlow(new GlanceableHubWidgetManager$widgets$1(this, null));
    }

    public final void onBind(IBinder iBinder, ServiceWatcher.BoundServiceInfo boundServiceInfo) {
        Logger.i$default(this.logger, "Service bound", null, 2, null);
    }

    public final void onUnbind() {
        Logger.i$default(this.logger, "Service unbound", null, 2, null);
    }

    public final void runOnService(Function1 function1) {
        Executor executor = this.bgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$block = function1;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.widgets.GlanceableHubWidgetManager$runOnService$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Function1 $block;
        public /* synthetic */ GlanceableHubWidgetManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ServiceWatcher serviceWatcher = (ServiceWatcher) this.this$0.serviceWatcher$delegate.getValue();
            Function1 function1 = this.$block;
            C01081 c01081 = new C01081();
            c01081.$block = function1;
            VarHandle.storeStoreFence();
            serviceWatcher.runOnBinder(c01081);
        }

        /* JADX INFO: renamed from: com.android.systemui.communal.widgets.GlanceableHubWidgetManager$runOnService$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01081 implements ServiceWatcher.BinderOperation {
            public /* synthetic */ Function1 $block;

            public final void run(IBinder iBinder) {
                IGlanceableHubWidgetManagerService iGlanceableHubWidgetManagerService;
                Function1 function1 = this.$block;
                int i = GlanceableHubWidgetManagerService.WidgetManagerServiceBinder.$r8$clinit;
                if (iBinder == null) {
                    iGlanceableHubWidgetManagerService = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGlanceableHubWidgetManagerService)) {
                        IGlanceableHubWidgetManagerService$Stub$Proxy iGlanceableHubWidgetManagerService$Stub$Proxy = new IGlanceableHubWidgetManagerService$Stub$Proxy();
                        iGlanceableHubWidgetManagerService$Stub$Proxy.mRemote = iBinder;
                        iGlanceableHubWidgetManagerService = iGlanceableHubWidgetManagerService$Stub$Proxy;
                    } else {
                        iGlanceableHubWidgetManagerService = (IGlanceableHubWidgetManagerService) iInterfaceQueryLocalInterface;
                    }
                }
                function1.invoke(iGlanceableHubWidgetManagerService);
            }

            public final void onError(Throwable th) {
            }
        }
    }
}
