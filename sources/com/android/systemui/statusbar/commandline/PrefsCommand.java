package com.android.systemui.statusbar.commandline;

import com.android.systemui.Prefs;
import com.android.systemui.biometrics.AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.jvm.internal.ArrayIterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrefsCommand implements Command {
    @Override // com.android.systemui.statusbar.commandline.Command
    public final void execute(PrintWriter printWriter, List list) {
        if (list.isEmpty()) {
            AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "usage: prefs <command> [args]", "Available commands:", "  list-prefs", "  set-pref <pref name> <value>");
            return;
        }
        if (!Intrinsics.areEqual((String) list.get(0), "list-prefs")) {
            AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "usage: prefs <command> [args]", "Available commands:", "  list-prefs", "  set-pref <pref name> <value>");
            return;
        }
        printWriter.println("Available keys:");
        ArrayIterator it = ArrayIteratorKt.iterator(Prefs.Key.class.getDeclaredFields());
        while (it.hasNext()) {
            Field field = (Field) it.next();
            printWriter.print("  ");
            printWriter.println(field.get(Prefs.Key.class));
        }
    }
}
