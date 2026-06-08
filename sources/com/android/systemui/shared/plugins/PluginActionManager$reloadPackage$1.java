package com.android.systemui.shared.plugins;

import com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PluginActionManager$reloadPackage$1 implements Runnable {
    public /* synthetic */ String $pkg;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PluginActionManager this$0;

    public /* synthetic */ PluginActionManager$reloadPackage$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                PluginActionManager.access$removePkg(this.this$0, this.$pkg);
                PluginActionManager pluginActionManager = this.this$0;
                String str = this.$pkg;
                Logger logger = pluginActionManager.logger;
                PluginActionManager$$ExternalSyntheticLambda0 pluginActionManager$$ExternalSyntheticLambda0 = new PluginActionManager$$ExternalSyntheticLambda0(2);
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, pluginActionManager$$ExternalSyntheticLambda0, null);
                ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0.m(logMessageObtain, str, logger, logMessageObtain);
                if (pluginActionManager.allowMultiple || ((ArrayList) pluginActionManager.pluginInstances).size() == 0) {
                    pluginActionManager.handleQueryPlugins(str);
                } else {
                    Logger.d$default(logger, "Too many matching packages found", null, 2, null);
                }
                break;
            default:
                PluginActionManager.access$removePkg(this.this$0, this.$pkg);
                break;
        }
    }
}
