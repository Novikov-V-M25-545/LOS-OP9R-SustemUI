package com.android.wm.shell.bubbles.logging;

import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleLogger;
import com.android.wm.shell.bubbles.BubbleOverflow;
import com.android.wm.shell.bubbles.BubbleViewProvider;
import com.android.wm.shell.bubbles.logging.BubbleSessionTracker$SessionEvent;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleSessionTrackerImpl {
    public Session currentSession;
    public final InstanceIdSequence instanceIdSequence;
    public final BubbleLogger logger;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Session {
        public final String appPackage;
        public final InstanceId id;

        public Session(InstanceId instanceId, String str) {
            this.id = instanceId;
            this.appPackage = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Session)) {
                return false;
            }
            Session session = (Session) obj;
            return Intrinsics.areEqual(this.id, session.id) && Intrinsics.areEqual(this.appPackage, session.appPackage);
        }

        public final int hashCode() {
            return this.appPackage.hashCode() + (this.id.hashCode() * 31);
        }

        public final String toString() {
            return "Session(id=" + this.id + ", appPackage=" + this.appPackage + ")";
        }
    }

    public BubbleSessionTrackerImpl(InstanceIdSequence instanceIdSequence, BubbleLogger bubbleLogger) {
        this.instanceIdSequence = instanceIdSequence;
        this.logger = bubbleLogger;
    }

    public static String getBubblePackageForLogging(BubbleViewProvider bubbleViewProvider) {
        String str;
        if (bubbleViewProvider instanceof Bubble) {
            str = ((Bubble) bubbleViewProvider).mPackageName;
        } else {
            if (!(bubbleViewProvider instanceof BubbleOverflow)) {
                throw new IllegalArgumentException("Unsupported type of BubbleViewProvider");
            }
            str = "Overflow";
        }
        str.getClass();
        return str;
    }

    public final void log(BubbleSessionTracker$SessionEvent bubbleSessionTracker$SessionEvent) {
        boolean z = bubbleSessionTracker$SessionEvent instanceof BubbleSessionTracker$SessionEvent.Started;
        BubbleLogger bubbleLogger = this.logger;
        if (z) {
            BubbleSessionTracker$SessionEvent.Started started = (BubbleSessionTracker$SessionEvent.Started) bubbleSessionTracker$SessionEvent;
            if (this.currentSession != null) {
                ProtoLog.e(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, "BubbleSessionTracker: starting to track a new session. previous session still active", new Object[0]);
            }
            BubbleLogger.Event event = started.forBubbleBar ? BubbleLogger.Event.BUBBLE_BAR_SESSION_STARTED : BubbleLogger.Event.BUBBLE_SESSION_STARTED;
            InstanceId instanceIdNewInstanceId = this.instanceIdSequence.newInstanceId();
            String str = started.selectedBubblePackage;
            Session session = new Session(instanceIdNewInstanceId, str);
            bubbleLogger.mUiEventLogger.logWithInstanceId(event, 0, str, instanceIdNewInstanceId);
            this.currentSession = session;
            return;
        }
        if (bubbleSessionTracker$SessionEvent instanceof BubbleSessionTracker$SessionEvent.Ended) {
            BubbleSessionTracker$SessionEvent.Ended ended = (BubbleSessionTracker$SessionEvent.Ended) bubbleSessionTracker$SessionEvent;
            Session session2 = this.currentSession;
            if (session2 == null) {
                ProtoLog.e(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, "BubbleSessionTracker: session tracking stopped but current session is null", new Object[0]);
                return;
            }
            bubbleLogger.mUiEventLogger.logWithInstanceId(ended.forBubbleBar ? BubbleLogger.Event.BUBBLE_BAR_SESSION_ENDED : BubbleLogger.Event.BUBBLE_SESSION_ENDED, 0, session2.appPackage, session2.id);
            this.currentSession = null;
            return;
        }
        if (!(bubbleSessionTracker$SessionEvent instanceof BubbleSessionTracker$SessionEvent.SwitchedBubble)) {
            throw new NoWhenBranchMatchedException();
        }
        BubbleSessionTracker$SessionEvent.SwitchedBubble switchedBubble = (BubbleSessionTracker$SessionEvent.SwitchedBubble) bubbleSessionTracker$SessionEvent;
        boolean z2 = switchedBubble.forBubbleBar;
        Session session3 = this.currentSession;
        if (session3 == null) {
            ProtoLog.e(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, "BubbleSessionTracker: tracking bubble switch but current session is null", new Object[0]);
            return;
        }
        String str2 = switchedBubble.toBubblePackage;
        bubbleLogger.mUiEventLogger.logWithInstanceId(z2 ? BubbleLogger.Event.BUBBLE_BAR_SESSION_SWITCHED_FROM : BubbleLogger.Event.BUBBLE_SESSION_SWITCHED_FROM, 0, session3.appPackage, session3.id);
        bubbleLogger.mUiEventLogger.logWithInstanceId(z2 ? BubbleLogger.Event.BUBBLE_BAR_SESSION_SWITCHED_TO : BubbleLogger.Event.BUBBLE_SESSION_SWITCHED_TO, 0, str2, session3.id);
        this.currentSession = new Session(session3.id, str2);
    }
}
