package com.android.systemui.statusbar.notification.collection.render;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NodeSpecBuilderLogger {
    public LogBuffer buffer;
    public Lazy devLoggingEnabled$delegate;

    public final void logBuildNodeSpec(Set set, Map map, Map map2, List list) {
        String str;
        NotifSectioner notifSectioner;
        String nodeLabel;
        NotifSectioner notifSectioner2;
        String str2;
        LogBuffer logBuffer = this.buffer;
        if (((Boolean) this.devLoggingEnabled$delegate.getValue()).booleanValue()) {
            final int i = 0;
            LogMessage logMessageObtain = logBuffer.obtain("NodeSpecBuilder", LogLevel.DEBUG, new Function1() { // from class: com.android.systemui.statusbar.notification.collection.render.NodeSpecBuilderLogger$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    LogMessage logMessage = (LogMessage) obj;
                    switch (i) {
                        case 0:
                            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "buildNodeSpec finished with ", " sections");
                        case 1:
                            String str1 = logMessage.getStr1();
                            String str22 = logMessage.getStr2();
                            return FixedIntInsets$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("  section ", str1, " has header ", str22, ", "), logMessage.getInt1(), " entries");
                        default:
                            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("  section ", logMessage.getStr1(), " was removed since last run");
                    }
                }
            }, null);
            ((LogMessageImpl) logMessageObtain).int1 = ((ArrayList) list).size();
            logBuffer.commit(logMessageObtain);
            Iterator it = list.iterator();
            while (true) {
                String str3 = "(null)";
                if (!it.hasNext()) {
                    break;
                }
                NotifSection notifSection = (NotifSection) it.next();
                final int i2 = 1;
                LogMessage logMessageObtain2 = logBuffer.obtain("NodeSpecBuilder", LogLevel.DEBUG, new Function1() { // from class: com.android.systemui.statusbar.notification.collection.render.NodeSpecBuilderLogger$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        LogMessage logMessage = (LogMessage) obj;
                        switch (i2) {
                            case 0:
                                return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "buildNodeSpec finished with ", " sections");
                            case 1:
                                String str1 = logMessage.getStr1();
                                String str22 = logMessage.getStr2();
                                return FixedIntInsets$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("  section ", str1, " has header ", str22, ", "), logMessage.getInt1(), " entries");
                            default:
                                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("  section ", logMessage.getStr1(), " was removed since last run");
                        }
                    }
                }, null);
                if (notifSection != null && (notifSectioner2 = notifSection.sectioner) != null && (str2 = notifSectioner2.mName) != null) {
                    str3 = str2;
                }
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain2;
                logMessageImpl.str1 = str3;
                NodeController nodeController = (NodeController) map.get(notifSection);
                if (nodeController == null || (nodeLabel = nodeController.getNodeLabel()) == null) {
                    nodeLabel = "(none)";
                }
                logMessageImpl.str2 = nodeLabel;
                Integer num = (Integer) map2.get(notifSection);
                logMessageImpl.int1 = num != null ? num.intValue() : -1;
                logBuffer.commit(logMessageObtain2);
            }
            for (NotifSection notifSection2 : SetsKt.minus(set, (Iterable) CollectionsKt.toSet(list))) {
                final int i3 = 2;
                LogMessage logMessageObtain3 = logBuffer.obtain("NodeSpecBuilder", LogLevel.DEBUG, new Function1() { // from class: com.android.systemui.statusbar.notification.collection.render.NodeSpecBuilderLogger$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        LogMessage logMessage = (LogMessage) obj;
                        switch (i3) {
                            case 0:
                                return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "buildNodeSpec finished with ", " sections");
                            case 1:
                                String str1 = logMessage.getStr1();
                                String str22 = logMessage.getStr2();
                                return FixedIntInsets$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("  section ", str1, " has header ", str22, ", "), logMessage.getInt1(), " entries");
                            default:
                                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("  section ", logMessage.getStr1(), " was removed since last run");
                        }
                    }
                }, null);
                if (notifSection2 == null || (notifSectioner = notifSection2.sectioner) == null || (str = notifSectioner.mName) == null) {
                    str = "(null)";
                }
                ((LogMessageImpl) logMessageObtain3).str1 = str;
                logBuffer.commit(logMessageObtain3);
            }
        }
    }
}
