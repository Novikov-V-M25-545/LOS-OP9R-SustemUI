package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1 implements BiFunction {
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ boolean $isBinding;
    public /* synthetic */ boolean $isHeadsUpEntry;
    public /* synthetic */ boolean $shouldHeadsUpAgain;
    public /* synthetic */ boolean $shouldHeadsUpEver;

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        HeadsUpCoordinator.PostedEntry postedEntry = (HeadsUpCoordinator.PostedEntry) obj2;
        if (postedEntry == null) {
            return new HeadsUpCoordinator.PostedEntry(this.$entry, false, true, this.$shouldHeadsUpEver, this.$shouldHeadsUpAgain, false, this.$isHeadsUpEntry, this.$isBinding);
        }
        boolean z = this.$shouldHeadsUpEver;
        boolean z2 = this.$shouldHeadsUpAgain;
        boolean z3 = this.$isHeadsUpEntry;
        boolean z4 = this.$isBinding;
        boolean z5 = true;
        postedEntry.wasUpdated = true;
        postedEntry.shouldHeadsUpEver = z;
        if (!postedEntry.shouldHeadsUpAgain && !z2) {
            z5 = false;
        }
        postedEntry.shouldHeadsUpAgain = z5;
        postedEntry.isHeadsUpEntry = z3;
        postedEntry.isBinding = z4;
        return postedEntry;
    }
}
