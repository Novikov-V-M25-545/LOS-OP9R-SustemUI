package com.android.systemui.communal.widgets;

import com.android.server.servicewatcher.ServiceWatcher;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlanceableHubWidgetManager$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ GlanceableHubWidgetManager f$1;

    public /* synthetic */ GlanceableHubWidgetManager$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                GlanceableHubWidgetManagerServiceWatcherFactoryImpl glanceableHubWidgetManagerServiceWatcherFactoryImpl = (GlanceableHubWidgetManagerServiceWatcherFactoryImpl) this.f$0;
                return ServiceWatcher.create(glanceableHubWidgetManagerServiceWatcherFactoryImpl.context, glanceableHubWidgetManagerServiceWatcherFactoryImpl.handler, "GlanceableHubWidgetManagerService", glanceableHubWidgetManagerServiceWatcherFactoryImpl.supplier, this.f$1);
            default:
                GlanceableHubWidgetManager glanceableHubWidgetManager = this.f$1;
                GlanceableHubWidgetManager$widgets$1$callback$1 glanceableHubWidgetManager$widgets$1$callback$1 = (GlanceableHubWidgetManager$widgets$1$callback$1) this.f$0;
                GlanceableHubWidgetManager$$ExternalSyntheticLambda1 glanceableHubWidgetManager$$ExternalSyntheticLambda1 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda1(2);
                glanceableHubWidgetManager$$ExternalSyntheticLambda1.f$0 = glanceableHubWidgetManager$widgets$1$callback$1;
                VarHandle.storeStoreFence();
                glanceableHubWidgetManager.runOnService(glanceableHubWidgetManager$$ExternalSyntheticLambda1);
                return Unit.INSTANCE;
        }
    }
}
