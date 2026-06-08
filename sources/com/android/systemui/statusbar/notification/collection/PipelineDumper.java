package com.android.systemui.statusbar.notification.collection;

import android.util.IndentingPrintWriter;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Pluggable;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipelineDumper {
    public IndentingPrintWriter ipw;

    public final void dump(Object obj, String str) {
        this.ipw.print(str.concat(": "));
        dump(obj);
    }

    public final void println(Object obj) {
        this.ipw.println(obj);
    }

    public final void dump(Object obj) {
        String name;
        String bareClassName;
        if (obj != null && !(obj instanceof String) && !(obj instanceof Integer)) {
            if (obj instanceof Collection) {
                Collection collection = (Collection) obj;
                this.ipw.println(collection.size());
                this.ipw.increaseIndent();
                try {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        dump(it.next());
                    }
                    return;
                } finally {
                }
            }
            IndentingPrintWriter indentingPrintWriter = this.ipw;
            if (obj instanceof NotifLifetimeExtender) {
                name = ((NotifLifetimeExtender) obj).getName();
            } else if (obj instanceof BubbleCoordinator.AnonymousClass2) {
                name = "BubbleCoordinator";
            } else {
                name = obj instanceof Pluggable ? ((Pluggable) obj).mName : null;
            }
            if (name != null) {
                bareClassName = MotionLayout$$ExternalSyntheticOutline0.m("\"", name, "\" (", PipelineDumperKt.getBareClassName(obj), ")");
            } else {
                bareClassName = PipelineDumperKt.getBareClassName(obj);
            }
            indentingPrintWriter.println(bareClassName);
            PipelineDumpable pipelineDumpable = obj instanceof PipelineDumpable ? (PipelineDumpable) obj : null;
            if (pipelineDumpable != null) {
                this.ipw.increaseIndent();
                try {
                    pipelineDumpable.dumpPipeline(this);
                    return;
                } finally {
                }
            }
            return;
        }
        this.ipw.println(obj);
    }
}
