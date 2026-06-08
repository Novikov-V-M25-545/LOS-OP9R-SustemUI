package com.android.wm.shell.transition;

import android.util.Pair;
import android.window.RemoteTransition;
import android.window.TransitionInfo;
import com.android.wm.shell.transition.Transitions;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Transitions$$ExternalSyntheticLambda6 implements BiConsumer {
    public /* synthetic */ Transitions f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Transitions transitions = this.f$0;
        PrintWriter printWriter = (PrintWriter) obj;
        String str = (String) obj2;
        printWriter.println(str + "ShellTransitions");
        String str2 = str + "  ";
        printWriter.println(str + "Handlers (ordered by priority):");
        for (int size = transitions.mHandlers.size() + (-1); size >= 0; size += -1) {
            Transitions.TransitionHandler transitionHandler = (Transitions.TransitionHandler) transitions.mHandlers.get(size);
            printWriter.print(str2);
            printWriter.print(transitionHandler.getClass().getSimpleName());
            printWriter.println(" (" + Integer.toHexString(System.identityHashCode(transitionHandler)) + ")");
        }
        RemoteTransitionHandler remoteTransitionHandler = transitions.mRemoteTransitionHandler;
        remoteTransitionHandler.getClass();
        String str3 = str + "  ";
        printWriter.println(str + "Registered Remotes:");
        if (remoteTransitionHandler.mFilters.isEmpty()) {
            printWriter.println(str3.concat("none"));
        } else {
            ArrayList arrayList = remoteTransitionHandler.mFilters;
            int size2 = arrayList.size();
            int i = 0;
            while (i < size2) {
                Object obj3 = arrayList.get(i);
                i++;
                RemoteTransitionHandler.dumpRemote(printWriter, str3, (RemoteTransition) ((Pair) obj3).second);
            }
        }
        printWriter.println(str + "Registered Takeover Remotes:");
        if (remoteTransitionHandler.mTakeoverFilters.isEmpty()) {
            printWriter.println(str3.concat("none"));
        } else {
            ArrayList arrayList2 = remoteTransitionHandler.mTakeoverFilters;
            int size3 = arrayList2.size();
            int i2 = 0;
            while (i2 < size3) {
                Object obj4 = arrayList2.get(i2);
                i2++;
                RemoteTransitionHandler.dumpRemote(printWriter, str3, (RemoteTransition) ((Pair) obj4).second);
            }
        }
        printWriter.println(str + "Observers:");
        ArrayList arrayList3 = transitions.mObservers;
        int size4 = arrayList3.size();
        int i3 = 0;
        while (i3 < size4) {
            Object obj5 = arrayList3.get(i3);
            i3++;
            printWriter.print(str2);
            printWriter.println(((Transitions.TransitionObserver) obj5).getClass().getSimpleName());
        }
        printWriter.println(str + "Pending Transitions:");
        ArrayList arrayList4 = transitions.mPendingTransitions;
        int size5 = arrayList4.size();
        int i4 = 0;
        while (true) {
            String simpleName = null;
            if (i4 >= size5) {
                break;
            }
            Object obj6 = arrayList4.get(i4);
            i4++;
            Transitions.ActiveTransition activeTransition = (Transitions.ActiveTransition) obj6;
            printWriter.print(str2.concat("token="));
            printWriter.println(activeTransition.mToken);
            printWriter.print(str2.concat("id="));
            TransitionInfo transitionInfo = activeTransition.mInfo;
            printWriter.println(transitionInfo != null ? transitionInfo.getDebugId() : -1);
            printWriter.print(str2.concat("handler="));
            Transitions.TransitionHandler transitionHandler2 = activeTransition.mHandler;
            if (transitionHandler2 != null) {
                simpleName = transitionHandler2.getClass().getSimpleName();
            }
            printWriter.println(simpleName);
        }
        if (transitions.mPendingTransitions.isEmpty()) {
            printWriter.println(str2.concat("none"));
        }
        printWriter.println(str + "Ready-during-sync Transitions:");
        ArrayList arrayList5 = transitions.mReadyDuringSync;
        int size6 = arrayList5.size();
        int i5 = 0;
        while (i5 < size6) {
            Object obj7 = arrayList5.get(i5);
            i5++;
            Transitions.ActiveTransition activeTransition2 = (Transitions.ActiveTransition) obj7;
            printWriter.print(str2.concat("token="));
            printWriter.println(activeTransition2.mToken);
            printWriter.print(str2.concat("id="));
            TransitionInfo transitionInfo2 = activeTransition2.mInfo;
            printWriter.println(transitionInfo2 != null ? transitionInfo2.getDebugId() : -1);
            printWriter.print(str2.concat("handler="));
            Transitions.TransitionHandler transitionHandler3 = activeTransition2.mHandler;
            printWriter.println(transitionHandler3 != null ? transitionHandler3.getClass().getSimpleName() : null);
        }
        if (transitions.mReadyDuringSync.isEmpty()) {
            printWriter.println(str2.concat("none"));
        }
        printWriter.println(str + "Tracks:");
        for (int i6 = 0; i6 < transitions.mTracks.size(); i6++) {
            Transitions.ActiveTransition activeTransition3 = ((Transitions.Track) transitions.mTracks.get(i6)).mActiveTransition;
            printWriter.println(str2 + "Track #" + i6);
            printWriter.print(str2.concat("active="));
            printWriter.println(activeTransition3);
            if (activeTransition3 != null) {
                printWriter.print(str2.concat("hander="));
                printWriter.println(activeTransition3.mHandler);
            }
        }
    }
}
