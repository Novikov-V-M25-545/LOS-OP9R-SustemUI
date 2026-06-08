package com.android.systemui.qs.tiles.base.shared.logging;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSTileLogger {
    public final LogBufferFactory factory;
    public final Map logBufferCache;
    public final StatusBarStateController mStatusBarStateController;

    public QSTileLogger(Map map, LogBufferFactory logBufferFactory, StatusBarStateController statusBarStateController) {
        this.factory = logBufferFactory;
        this.mStatusBarStateController = statusBarStateController;
        this.logBufferCache = new LinkedHashMap(map);
    }

    public static String getLogTag(TileSpec tileSpec) {
        return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("QSLog_tile__", tileSpec.getSpec());
    }

    public static String toLogString(QSTileState qSTileState) {
        CharSequence charSequence = qSTileState.label;
        QSTileState.ActivationState activationState = qSTileState.activationState;
        CharSequence charSequence2 = qSTileState.secondaryLabel;
        CharSequence charSequence3 = qSTileState.contentDescription;
        CharSequence charSequence4 = qSTileState.stateDescription;
        return "[label=" + ((Object) charSequence) + ", state=" + activationState + ", s_label=" + ((Object) charSequence2) + ", cd=" + ((Object) charSequence3) + ", sd=" + ((Object) charSequence4) + ", svi=" + qSTileState.sideViewIcon + ", enabled=" + QSTileState.EnabledState.ENABLED + ", a11y=" + qSTileState.expandedAccessibilityClassName + "]";
    }

    public final LogBuffer getLogBuffer(TileSpec tileSpec) {
        LogBuffer logBuffer;
        synchronized (this.logBufferCache) {
            try {
                Map map = this.logBufferCache;
                Object objCreate$default = map.get(tileSpec);
                if (objCreate$default == null) {
                    objCreate$default = LogBufferFactory.create$default(this.factory, getLogTag(tileSpec), 25, false, null, 24);
                    map.put(tileSpec, objCreate$default);
                }
                logBuffer = (LogBuffer) objCreate$default;
            } catch (Throwable th) {
                throw th;
            }
        }
        return logBuffer;
    }

    public static String toLogString(QSTileUserAction qSTileUserAction) {
        if (qSTileUserAction instanceof QSTileUserAction.Click) {
            return "click";
        }
        if (qSTileUserAction instanceof QSTileUserAction.ToggleClick) {
            return "toggle click";
        }
        if (qSTileUserAction instanceof QSTileUserAction.LongClick) {
            return "long click";
        }
        throw new NoWhenBranchMatchedException();
    }
}
