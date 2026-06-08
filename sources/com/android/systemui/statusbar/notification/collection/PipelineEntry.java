package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.ListAttachState;
import com.android.systemui.util.ListenerSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PipelineEntry {
    public boolean isSeenInShade;
    public final String key;
    public final ListAttachState attachState = ListAttachState.Companion.create();
    public final ListAttachState previousAttachState = ListAttachState.Companion.create();
    public final ListenerSet mOnSensitivityChangedListeners = new ListenerSet();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnSensitivityChangedListener {
        void onSensitivityChanged(NotificationEntry notificationEntry);
    }

    public PipelineEntry(String str) {
        this.key = str;
    }

    public abstract ListEntry asListEntry();

    public final void beginNewAttachState() {
        ListAttachState listAttachState = this.previousAttachState;
        listAttachState.getClass();
        ListAttachState listAttachState2 = this.attachState;
        listAttachState.parent = listAttachState2.parent;
        listAttachState.section = listAttachState2.section;
        listAttachState.excludingFilter = listAttachState2.excludingFilter;
        listAttachState.promoter = listAttachState2.promoter;
        listAttachState.groupPruneReason = listAttachState2.groupPruneReason;
        SuppressedAttachState suppressedAttachState = listAttachState.suppressedChanges;
        SuppressedAttachState suppressedAttachState2 = listAttachState2.suppressedChanges;
        suppressedAttachState.getClass();
        suppressedAttachState.parent = suppressedAttachState2.parent;
        suppressedAttachState.section = suppressedAttachState2.section;
        suppressedAttachState.wasPruneSuppressed = suppressedAttachState2.wasPruneSuppressed;
        listAttachState.stableIndex = listAttachState2.stableIndex;
        listAttachState2.parent = null;
        listAttachState2.section = null;
        listAttachState2.excludingFilter = null;
        listAttachState2.promoter = null;
        listAttachState2.groupPruneReason = null;
        SuppressedAttachState suppressedAttachState3 = listAttachState2.suppressedChanges;
        suppressedAttachState3.parent = null;
        suppressedAttachState3.section = null;
        suppressedAttachState3.wasPruneSuppressed = false;
        listAttachState2.stableIndex = -1;
    }
}
