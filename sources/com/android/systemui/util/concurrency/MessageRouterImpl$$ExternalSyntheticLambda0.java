package com.android.systemui.util.concurrency;

import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl$$ExternalSyntheticLambda7;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MessageRouterImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ MessageRouterImpl f$0;
    public /* synthetic */ CentralSurfaces.KeyboardShortcutsMessage f$1;

    @Override // java.lang.Runnable
    public final void run() {
        MessageRouterImpl messageRouterImpl = this.f$0;
        synchronized (messageRouterImpl.mDataMessageListenerMap) {
            try {
                if (messageRouterImpl.mDataMessageListenerMap.containsKey(CentralSurfaces.KeyboardShortcutsMessage.class)) {
                    Iterator it = ((List) messageRouterImpl.mDataMessageListenerMap.get(CentralSurfaces.KeyboardShortcutsMessage.class)).iterator();
                    if (it.hasNext()) {
                        CentralSurfacesImpl centralSurfacesImpl = ((CentralSurfacesImpl$$ExternalSyntheticLambda7) it.next()).f$0;
                        throw new ClassCastException();
                    }
                }
            } finally {
            }
        }
        synchronized (messageRouterImpl.mDataMessageCancelers) {
            try {
                if (messageRouterImpl.mDataMessageCancelers.containsKey(CentralSurfaces.KeyboardShortcutsMessage.class) && !((List) messageRouterImpl.mDataMessageCancelers.get(CentralSurfaces.KeyboardShortcutsMessage.class)).isEmpty()) {
                    ((List) messageRouterImpl.mDataMessageCancelers.get(CentralSurfaces.KeyboardShortcutsMessage.class)).remove(0);
                    if (((List) messageRouterImpl.mDataMessageCancelers.get(CentralSurfaces.KeyboardShortcutsMessage.class)).isEmpty()) {
                        messageRouterImpl.mDataMessageCancelers.remove(CentralSurfaces.KeyboardShortcutsMessage.class);
                    }
                }
            } finally {
            }
        }
    }
}
