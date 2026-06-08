package com.android.systemui.statusbar.notification.collection.render;

import android.os.Trace;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineDumpable;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderEntryListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderGroupListener;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RenderStageManager implements PipelineDumpable {
    public ShadeViewManager$viewRenderer$1 viewRenderer;
    public final List onAfterRenderListListeners = new ArrayList();
    public final List onAfterRenderGroupListeners = new ArrayList();
    public final List onAfterRenderEntryListeners = new ArrayList();
    public final List onAfterRenderBundleEntryListeners = new ArrayList();

    public final void dispatchOnAfterBundleRenderEntries(ShadeViewManager$viewRenderer$1 shadeViewManager$viewRenderer$1, List list) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "RenderStageManager.dispatchOnAfterRenderBundleEntries");
        }
        try {
            if (this.onAfterRenderBundleEntryListeners.isEmpty()) {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof BundleEntry) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                BundleEntry bundleEntry = (BundleEntry) obj2;
                ExpandableNotificationRowController expandableNotificationRowControllerRequireNodeController = shadeViewManager$viewRenderer$1.this$0.bundleBarn.requireNodeController(bundleEntry);
                Iterator it = this.onAfterRenderBundleEntryListeners.iterator();
                while (it.hasNext()) {
                    RowAppearanceCoordinator rowAppearanceCoordinator = ((RowAppearanceCoordinator.AnonymousClass4) it.next()).$tmp0;
                    boolean z = true;
                    if ((rowAppearanceCoordinator.numActiveBundles != 1 || bundleEntry.children.size() != 1) && !((Boolean) rowAppearanceCoordinator.notificationSettingsInteractor.shouldExpandBundles.$$delegate_0.getValue()).booleanValue()) {
                        z = false;
                    }
                    expandableNotificationRowControllerRequireNodeController.setSystemExpanded(z);
                }
            }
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

    public final void dispatchOnAfterRenderEntries(ShadeViewManager$viewRenderer$1 shadeViewManager$viewRenderer$1, List list) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "RenderStageManager.dispatchOnAfterRenderEntries");
        }
        try {
            if (this.onAfterRenderEntryListeners.isEmpty()) {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                    return;
                }
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PipelineEntry pipelineEntry = (PipelineEntry) it.next();
                if (pipelineEntry instanceof NotificationEntry) {
                    NotificationEntry notificationEntry = (NotificationEntry) pipelineEntry;
                    ExpandableNotificationRowController rowController = shadeViewManager$viewRenderer$1.getRowController(notificationEntry);
                    Iterator it2 = this.onAfterRenderEntryListeners.iterator();
                    while (it2.hasNext()) {
                        ((OnAfterRenderEntryListener) it2.next()).onAfterRenderEntry(notificationEntry, rowController);
                    }
                } else if (pipelineEntry instanceof GroupEntry) {
                    GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                    NotificationEntry notificationEntry2 = groupEntry.mSummary;
                    if (notificationEntry2 == null) {
                        throw new IllegalStateException(("No Summary: " + groupEntry).toString());
                    }
                    ExpandableNotificationRowController rowController2 = shadeViewManager$viewRenderer$1.getRowController(notificationEntry2);
                    Iterator it3 = this.onAfterRenderEntryListeners.iterator();
                    while (it3.hasNext()) {
                        ((OnAfterRenderEntryListener) it3.next()).onAfterRenderEntry(notificationEntry2, rowController2);
                    }
                    for (NotificationEntry notificationEntry3 : ((GroupEntry) pipelineEntry).mUnmodifiableChildren) {
                        ExpandableNotificationRowController rowController3 = shadeViewManager$viewRenderer$1.getRowController(notificationEntry3);
                        Iterator it4 = this.onAfterRenderEntryListeners.iterator();
                        while (it4.hasNext()) {
                            ((OnAfterRenderEntryListener) it4.next()).onAfterRenderEntry(notificationEntry3, rowController3);
                        }
                    }
                } else {
                    if (!(pipelineEntry instanceof BundleEntry)) {
                        throw new IllegalStateException(("Unhandled entry: " + pipelineEntry).toString());
                    }
                    for (ListEntry listEntry : ((BundleEntry) pipelineEntry).children) {
                        if (listEntry instanceof GroupEntry) {
                            GroupEntry groupEntry2 = (GroupEntry) listEntry;
                            NotificationEntry notificationEntry4 = groupEntry2.mSummary;
                            if (notificationEntry4 == null) {
                                throw new IllegalStateException(("No Summary: " + groupEntry2).toString());
                            }
                            ExpandableNotificationRowController rowController4 = shadeViewManager$viewRenderer$1.getRowController(notificationEntry4);
                            Iterator it5 = this.onAfterRenderEntryListeners.iterator();
                            while (it5.hasNext()) {
                                ((OnAfterRenderEntryListener) it5.next()).onAfterRenderEntry(notificationEntry4, rowController4);
                            }
                            for (NotificationEntry notificationEntry5 : ((GroupEntry) listEntry).mUnmodifiableChildren) {
                                ExpandableNotificationRowController rowController5 = shadeViewManager$viewRenderer$1.getRowController(notificationEntry5);
                                Iterator it6 = this.onAfterRenderEntryListeners.iterator();
                                while (it6.hasNext()) {
                                    ((OnAfterRenderEntryListener) it6.next()).onAfterRenderEntry(notificationEntry5, rowController5);
                                }
                            }
                        } else if (listEntry instanceof NotificationEntry) {
                            NotificationEntry notificationEntry6 = (NotificationEntry) listEntry;
                            ExpandableNotificationRowController rowController6 = shadeViewManager$viewRenderer$1.getRowController(notificationEntry6);
                            Iterator it7 = this.onAfterRenderEntryListeners.iterator();
                            while (it7.hasNext()) {
                                ((OnAfterRenderEntryListener) it7.next()).onAfterRenderEntry(notificationEntry6, rowController6);
                            }
                        }
                    }
                }
            }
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

    public final void dispatchOnAfterRenderGroups(ShadeViewManager$viewRenderer$1 shadeViewManager$viewRenderer$1, List list) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "RenderStageManager.dispatchOnAfterRenderGroups");
        }
        try {
            if (this.onAfterRenderGroupListeners.isEmpty()) {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                    return;
                }
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PipelineEntry pipelineEntry = (PipelineEntry) it.next();
                if (pipelineEntry instanceof GroupEntry) {
                    GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                    ExpandableNotificationRowController groupController = shadeViewManager$viewRenderer$1.getGroupController(groupEntry);
                    Iterator it2 = this.onAfterRenderGroupListeners.iterator();
                    while (it2.hasNext()) {
                        ((OnAfterRenderGroupListener) it2.next()).onAfterRenderGroup(groupEntry, groupController);
                    }
                } else if (pipelineEntry instanceof BundleEntry) {
                    for (ListEntry listEntry : ((BundleEntry) pipelineEntry).children) {
                        if (listEntry instanceof GroupEntry) {
                            GroupEntry groupEntry2 = (GroupEntry) listEntry;
                            ExpandableNotificationRowController groupController2 = shadeViewManager$viewRenderer$1.getGroupController(groupEntry2);
                            Iterator it3 = this.onAfterRenderGroupListeners.iterator();
                            while (it3.hasNext()) {
                                ((OnAfterRenderGroupListener) it3.next()).onAfterRenderGroup(groupEntry2, groupController2);
                            }
                        }
                    }
                }
            }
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

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public final void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump(this.viewRenderer, "viewRenderer");
        pipelineDumper.dump(this.onAfterRenderListListeners, "onAfterRenderListListeners");
        pipelineDumper.dump(this.onAfterRenderGroupListeners, "onAfterRenderGroupListeners");
        pipelineDumper.dump(this.onAfterRenderEntryListeners, "onAfterRenderEntryListeners");
        pipelineDumper.dump(this.onAfterRenderBundleEntryListeners, "onAfterRenderBundleEntryListeners");
    }
}
