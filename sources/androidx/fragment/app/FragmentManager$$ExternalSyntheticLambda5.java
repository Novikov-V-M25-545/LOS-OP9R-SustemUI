package androidx.fragment.app;

import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FragmentManager$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ FragmentManagerImpl f$0;

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f$0.mBackStackChangeListeners.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
    }
}
