package com.android.app.displaylib;

import android.hardware.display.DisplayManager;
import android.os.Trace;
import android.util.Log;
import android.view.Display;
import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.TraceStateLogger;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayRepositoryImpl implements DisplayRepository {
    public static final boolean DEBUG = Log.isLoggable("DisplayRepository", 3);
    public StateFlowImpl _ignoredDisplayIds;
    public Flow allDisplayEvents;
    public ReadonlyStateFlow connectedDisplayIds;
    public Lazy defaultDisplay$delegate;
    public ReadonlyStateFlow defaultDisplayOff;
    public ChannelFlowTransformLatest displayAdditionEvent;
    public DisplayRepositoryImpl$special$$inlined$map$1 displayChangeEvent;
    public ReadonlyStateFlow displayIds;
    public DisplayManager displayManager;
    public DisplayRepositoryImpl$special$$inlined$map$1 displayRemovalEvent;
    public ReadonlyStateFlow displays;
    public ReadonlyStateFlow enabledDisplayIds;
    public ReadonlyStateFlow enabledDisplays;
    public Set initialDisplays;
    public Flow pendingDisplay;

    public static Flow debugLog(Flow flow, String str) {
        if (!DEBUG) {
            return flow;
        }
        return FlowKt.onEach(FlowTracing.traceEmissionCount(flow, str, false), new DisplayRepositoryImpl$debugLog$$inlined$traceEach$default$1(new TraceStateLogger(6, str, true), null));
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final boolean containsDisplay(int i) {
        return ((Set) this.displayIds.$$delegate_0.getValue()).contains(Integer.valueOf(i));
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final StateFlow getDefaultDisplayOff() {
        return this.defaultDisplayOff;
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final Display getDisplay(int i) {
        Object next;
        Iterator it = ((Iterable) this.displays.$$delegate_0.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Display) next).getDisplayId() == i) {
                break;
            }
        }
        Display display = (Display) next;
        if (display != null) {
            return display;
        }
        if (!((Set) this.displayIds.$$delegate_0.getValue()).contains(Integer.valueOf(i))) {
            return null;
        }
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "DisplayRepository#getDisplayFallbackToDisplayManager");
        }
        try {
            return getDisplayFromDisplayManager(i);
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final Flow getDisplayAdditionEvent() {
        return this.displayAdditionEvent;
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final Flow getDisplayChangeEvent() {
        return this.displayChangeEvent;
    }

    public final Display getDisplayFromDisplayManager(int i) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "DisplayRepository#getDisplay");
        }
        try {
            return this.displayManager.getDisplay(i);
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final StateFlow getDisplayIds() {
        return this.displayIds;
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final Flow getDisplayRemovalEvent() {
        return this.displayRemovalEvent;
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final StateFlow getDisplays() {
        return this.displays;
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final Flow getPendingDisplay() {
        return this.pendingDisplay;
    }
}
