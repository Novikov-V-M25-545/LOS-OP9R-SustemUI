package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannelGroup;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChannelEditorDialogController$getDisplayableChannels$lambda$4$$inlined$compareBy$1 implements Comparator {
    public /* synthetic */ NotificationChannelGroup $group$inlined;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String id;
        String id2;
        CharSequence name = this.$group$inlined.getName();
        if (name == null || (id = name.toString()) == null) {
            id = this.$group$inlined.getId();
        }
        CharSequence name2 = this.$group$inlined.getName();
        if (name2 == null || (id2 = name2.toString()) == null) {
            id2 = this.$group$inlined.getId();
        }
        return ComparisonsKt___ComparisonsJvmKt.compareValues(id, id2);
    }
}
