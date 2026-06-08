package com.android.systemui.statusbar.policy;

import android.media.MediaRouter;
import com.android.systemui.log.LogBuffer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CastControllerLogger {
    public final LogBuffer logger;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static String toLogString(MediaRouter.RouteInfo routeInfo) {
            if (routeInfo == null) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(routeInfo.getName());
            sb.append('/');
            sb.append(routeInfo.getDescription());
            sb.append('@');
            sb.append(routeInfo.getDeviceAddress());
            sb.append(",status=");
            sb.append(routeInfo.getStatus());
            if (routeInfo.isDefault()) {
                sb.append(",default");
            }
            if (routeInfo.isEnabled()) {
                sb.append(",enabled");
            }
            if (routeInfo.isConnecting()) {
                sb.append(",connecting");
            }
            if (routeInfo.isSelected()) {
                sb.append(",selected");
            }
            sb.append(",id=");
            sb.append(routeInfo.getTag());
            return sb.toString();
        }
    }

    public CastControllerLogger(LogBuffer logBuffer) {
        this.logger = logBuffer;
    }
}
