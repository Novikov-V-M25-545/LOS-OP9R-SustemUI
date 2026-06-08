package com.android.systemui.statusbar.notification.collection.render;

import android.os.Trace;
import android.view.View;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeViewDiffer {
    public ShadeViewDifferLogger logger;
    public Map nodes;
    public ShadeNode rootNode;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void detachChildren$lambda$4$detachRecursively(Map map, ShadeViewDiffer shadeViewDiffer, ShadeNode shadeNode, Map map2) {
        ShadeViewDifferLogger shadeViewDifferLogger;
        ShadeNode shadeNode2;
        ShadeNode shadeNode3;
        String nodeLabel;
        NodeSpecImpl nodeSpecImpl;
        ShadeNode shadeNode4 = shadeNode;
        ShadeViewDifferLogger shadeViewDifferLogger2 = shadeViewDiffer.logger;
        NodeSpecImpl nodeSpecImpl2 = (NodeSpecImpl) map2.get(shadeNode4.controller);
        NodeController nodeController = shadeNode4.controller;
        boolean z = true;
        int childCount = nodeController.getChildCount() - 1;
        while (-1 < childCount) {
            ShadeNode shadeNode5 = (ShadeNode) map.get(nodeController.getChildAt(childCount));
            if (shadeNode5 != null) {
                NodeController nodeController2 = shadeNode5.controller;
                NodeSpecImpl nodeSpecImpl3 = (NodeSpecImpl) map2.get(nodeController2);
                if (nodeSpecImpl3 == null || (nodeSpecImpl = nodeSpecImpl3.parent) == null) {
                    shadeNode2 = null;
                } else {
                    NodeController nodeController3 = nodeSpecImpl.controller;
                    shadeNode2 = (ShadeNode) shadeViewDiffer.nodes.get(nodeController3);
                    if (shadeNode2 == null) {
                        shadeNode2 = new ShadeNode(nodeController3);
                        shadeViewDiffer.nodes.put(nodeController3, shadeNode2);
                    }
                }
                if (Intrinsics.areEqual(shadeNode2, shadeNode4)) {
                    shadeViewDifferLogger = shadeViewDifferLogger2;
                } else {
                    boolean z2 = shadeNode2 == null ? z : false;
                    if (z2) {
                        shadeViewDiffer.nodes.remove(nodeController2);
                    }
                    if (z2 && nodeSpecImpl2 == null && nodeController2.offerToKeepInParentForAnimation()) {
                        String nodeLabel2 = nodeController2.getNodeLabel();
                        String nodeLabel3 = nodeController.getNodeLabel();
                        LogBuffer logBuffer = shadeViewDifferLogger2.buffer;
                        shadeViewDifferLogger = shadeViewDifferLogger2;
                        LogMessage logMessageObtain = logBuffer.obtain("NotifViewManager", LogLevel.DEBUG, new ShadeViewDifferLogger$$ExternalSyntheticLambda0(0), null);
                        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                        logMessageImpl.str1 = nodeLabel2;
                        logMessageImpl.str2 = nodeLabel3;
                        logMessageImpl.bool1 = !z2;
                        z = true;
                        logMessageImpl.bool2 = true;
                        logBuffer.commit(logMessageObtain);
                    } else {
                        ShadeViewDifferLogger shadeViewDifferLogger3 = shadeViewDifferLogger2;
                        boolean z3 = z2;
                        String nodeLabel4 = nodeController2.getNodeLabel();
                        boolean z4 = !z3;
                        boolean z5 = nodeSpecImpl2 == null ? z : false;
                        String nodeLabel5 = nodeController.getNodeLabel();
                        if (shadeNode2 != null) {
                            nodeLabel = shadeNode2.controller.getNodeLabel();
                            shadeNode3 = null;
                        } else {
                            shadeNode3 = null;
                            nodeLabel = null;
                        }
                        shadeViewDifferLogger3.logDetachingChild(nodeLabel4, nodeLabel5, nodeLabel, z4, z5);
                        shadeViewDifferLogger = shadeViewDifferLogger3;
                        String strM = Trace.isTagEnabled(4096L) ? ContentInViewNode$Request$$ExternalSyntheticOutline0.m("ShadeNode#", Reflection.getOrCreateKotlinClass(nodeController.getClass()).getSimpleName(), "#removeChild") : shadeNode3;
                        boolean z6 = strM != 0 ? z : false;
                        if (z6) {
                            strM.getClass();
                            Trace.traceBegin(4096L, strM);
                        }
                        try {
                            nodeController.removeChild(nodeController2, z4);
                            shadeNode5.parent = shadeNode3;
                        } finally {
                            if (z6) {
                                Trace.traceEnd(4096L);
                            }
                        }
                    }
                }
                if (nodeController2.getChildCount() > 0) {
                    detachChildren$lambda$4$detachRecursively(map, shadeViewDiffer, shadeNode5, map2);
                }
            } else {
                shadeViewDifferLogger = shadeViewDifferLogger2;
            }
            childCount--;
            shadeNode4 = shadeNode;
            shadeViewDifferLogger2 = shadeViewDifferLogger;
        }
    }

    public static void registerNodes(NodeSpecImpl nodeSpecImpl, Map map) {
        NodeController nodeController = nodeSpecImpl.controller;
        if (map.containsKey(nodeController)) {
            throw new DuplicateNodeException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Node ", nodeController.getNodeLabel(), " appears more than once"));
        }
        map.put(nodeController, nodeSpecImpl);
        if (nodeSpecImpl.children.isEmpty()) {
            return;
        }
        Iterator it = nodeSpecImpl.children.iterator();
        while (it.hasNext()) {
            registerNodes((NodeSpecImpl) it.next(), map);
        }
    }

    public final void applySpec(NodeSpecImpl nodeSpecImpl) {
        ShadeNode shadeNode = this.rootNode;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "ShadeViewDiffer.applySpec");
        }
        try {
            Map mapTreeToMap = treeToMap(nodeSpecImpl);
            NodeController nodeController = nodeSpecImpl.controller;
            if (Intrinsics.areEqual(nodeController, shadeNode.controller)) {
                detachChildren(shadeNode, mapTreeToMap);
                attachChildren(shadeNode, mapTreeToMap);
            } else {
                throw new IllegalArgumentException("Tree root " + nodeController.getNodeLabel() + " does not match own root at " + shadeNode.controller.getNodeLabel());
            }
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final void attachChildren(ShadeNode shadeNode, Map map) throws Throwable {
        long j;
        ShadeViewDifferLogger shadeViewDifferLogger;
        NodeController nodeController;
        long j2;
        NodeSpecImpl nodeSpecImpl;
        ShadeNode shadeNode2;
        ShadeViewDifferLogger shadeViewDifferLogger2 = this.logger;
        LogBuffer logBuffer = shadeViewDifferLogger2.buffer;
        long j3 = 4096;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "attachChildren");
        }
        try {
            NodeController nodeController2 = shadeNode.controller;
            Object obj = map.get(nodeController2);
            try {
                if (obj == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                int i = 0;
                for (NodeSpecImpl nodeSpecImpl2 : ((NodeSpecImpl) obj).children) {
                    int i2 = i + 1;
                    View childAt = nodeController2.getChildAt(i);
                    ShadeNode shadeNode3 = (ShadeNode) this.nodes.get(nodeSpecImpl2.controller);
                    if (shadeNode3 == null) {
                        NodeController nodeController3 = nodeSpecImpl2.controller;
                        shadeNode3 = new ShadeNode(nodeController3);
                        this.nodes.put(nodeController3, shadeNode3);
                    }
                    NodeController nodeController4 = shadeNode3.controller;
                    if (Intrinsics.areEqual(nodeController4.getView(), childAt)) {
                        shadeViewDifferLogger = shadeViewDifferLogger2;
                        nodeController = nodeController4;
                        j2 = j3;
                        nodeSpecImpl = nodeSpecImpl2;
                        shadeNode2 = shadeNode3;
                    } else {
                        if (nodeController4.removeFromParentIfKeptForAnimation()) {
                            nodeController = nodeController4;
                            j2 = j3;
                            shadeNode2 = shadeNode3;
                            nodeSpecImpl = nodeSpecImpl2;
                            shadeViewDifferLogger2.logDetachingChild(nodeController4.getNodeLabel(), null, null, false, true);
                        } else {
                            nodeController = nodeController4;
                            j2 = j3;
                            nodeSpecImpl = nodeSpecImpl2;
                            shadeNode2 = shadeNode3;
                        }
                        ShadeNode shadeNode4 = shadeNode2.parent;
                        if (shadeNode4 == null) {
                            String nodeLabel = nodeController.getNodeLabel();
                            String nodeLabel2 = nodeController2.getNodeLabel();
                            shadeViewDifferLogger = shadeViewDifferLogger2;
                            LogMessage logMessageObtain = logBuffer.obtain("NotifViewManager", LogLevel.DEBUG, new ShadeViewDifferLogger$$ExternalSyntheticLambda0(4), null);
                            ((LogMessageImpl) logMessageObtain).str1 = nodeLabel;
                            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                            logMessageImpl.str2 = nodeLabel2;
                            logMessageImpl.int1 = i;
                            logBuffer.commit(logMessageObtain);
                            shadeNode.addChildAt(shadeNode2, i);
                            shadeNode2.parent = shadeNode;
                        } else {
                            shadeViewDifferLogger = shadeViewDifferLogger2;
                            if (!shadeNode4.equals(shadeNode)) {
                                String nodeLabel3 = nodeController.getNodeLabel();
                                String nodeLabel4 = nodeController2.getNodeLabel();
                                ShadeNode shadeNode5 = shadeNode2.parent;
                                throw new IllegalStateException("Child " + nodeLabel3 + " should have parent " + nodeLabel4 + " but is actually " + (shadeNode5 != null ? shadeNode5.controller.getNodeLabel() : null));
                            }
                            String nodeLabel5 = nodeController.getNodeLabel();
                            String nodeLabel6 = nodeController2.getNodeLabel();
                            LogMessage logMessageObtain2 = logBuffer.obtain("NotifViewManager", LogLevel.DEBUG, new ShadeViewDifferLogger$$ExternalSyntheticLambda0(3), null);
                            ((LogMessageImpl) logMessageObtain2).str1 = nodeLabel5;
                            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                            logMessageImpl2.str2 = nodeLabel6;
                            logMessageImpl2.int1 = i;
                            logBuffer.commit(logMessageObtain2);
                            shadeNode.moveChildTo(shadeNode2, i);
                        }
                    }
                    nodeController.resetKeepInParentForAnimation();
                    if (!nodeSpecImpl.children.isEmpty()) {
                        attachChildren(shadeNode2, map);
                    }
                    i = i2;
                    shadeViewDifferLogger2 = shadeViewDifferLogger;
                    j3 = j2;
                }
                long j4 = j3;
                if (zIsTagEnabled) {
                    Trace.traceEnd(j4);
                    return;
                }
                return;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            j = j3;
        }
        if (zIsTagEnabled) {
            Trace.traceEnd(j);
        }
        throw th;
    }

    public final void detachChildren(ShadeNode shadeNode, Map map) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "detachChildren");
        }
        try {
            Collection collectionValues = this.nodes.values();
            int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
            for (Object obj : collectionValues) {
                linkedHashMap.put(((ShadeNode) obj).controller.getView(), obj);
            }
            detachChildren$lambda$4$detachRecursively(linkedHashMap, this, shadeNode, map);
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final Map treeToMap(NodeSpecImpl nodeSpecImpl) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            registerNodes(nodeSpecImpl, linkedHashMap);
            return linkedHashMap;
        } catch (DuplicateNodeException e) {
            LogBuffer logBuffer = this.logger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("NotifViewManager", LogLevel.ERROR, new ShadeViewDifferLogger$$ExternalSyntheticLambda0(2), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = e.toString();
            StringBuilder sb = new StringBuilder();
            NodeControllerKt.treeSpecToStrHelper(nodeSpecImpl, sb, "");
            logMessageImpl.str2 = sb.toString();
            logBuffer.commit(logMessageObtain);
            throw e;
        }
    }
}
