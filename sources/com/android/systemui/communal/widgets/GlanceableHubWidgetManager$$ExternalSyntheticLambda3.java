package com.android.systemui.communal.widgets;

import android.content.ComponentName;
import android.os.UserHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlanceableHubWidgetManager$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ ComponentName f$0;
    public /* synthetic */ UserHandle f$1;
    public /* synthetic */ Integer f$2;
    public /* synthetic */ GlanceableHubWidgetManager f$3;
    public /* synthetic */ WidgetConfigurator f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ComponentName componentName = this.f$0;
        UserHandle userHandle = this.f$1;
        Integer num = this.f$2;
        GlanceableHubWidgetManager glanceableHubWidgetManager = this.f$3;
        WidgetConfigurator widgetConfigurator = this.f$4;
        IGlanceableHubWidgetManagerService iGlanceableHubWidgetManagerService = (IGlanceableHubWidgetManagerService) obj;
        int iIntValue = num != null ? num.intValue() : -1;
        glanceableHubWidgetManager.getClass();
        iGlanceableHubWidgetManagerService.addWidget(componentName, userHandle, iIntValue, widgetConfigurator != null ? new GlanceableHubWidgetManager$createIConfigureWidgetCallback$1$1(glanceableHubWidgetManager, widgetConfigurator) : null);
        return Unit.INSTANCE;
    }
}
