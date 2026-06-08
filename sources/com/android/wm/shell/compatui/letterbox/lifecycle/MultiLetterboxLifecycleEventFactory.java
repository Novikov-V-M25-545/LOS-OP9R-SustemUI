package com.android.wm.shell.compatui.letterbox.lifecycle;

import android.window.TransitionInfo;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiLetterboxLifecycleEventFactory implements LetterboxLifecycleEventFactory {
    public List candidates;

    @Override // com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory
    public final boolean canHandle(TransitionInfo.Change change) {
        List list = this.candidates;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((LetterboxLifecycleEventFactory) it.next()).canHandle(change)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory
    public final LetterboxLifecycleEvent createLifecycleEvent(TransitionInfo.Change change) {
        Object next;
        Iterator it = this.candidates.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((LetterboxLifecycleEventFactory) next).canHandle(change)) {
                break;
            }
        }
        LetterboxLifecycleEventFactory letterboxLifecycleEventFactory = (LetterboxLifecycleEventFactory) next;
        if (letterboxLifecycleEventFactory != null) {
            return letterboxLifecycleEventFactory.createLifecycleEvent(change);
        }
        return null;
    }
}
