package com.android.systemui.statusbar.commandline;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SingleArgParam extends UnaryParamBase {
    public String description;
    public String longName;
    public String shortName;

    @Override // com.android.systemui.statusbar.commandline.Describable
    public final String getDescription() {
        return this.description;
    }

    @Override // com.android.systemui.statusbar.commandline.Describable
    public final String getLongName() {
        return this.longName;
    }

    @Override // com.android.systemui.statusbar.commandline.Describable
    public final String getShortName() {
        return this.shortName;
    }

    public final Object getValue(Object obj, KProperty kProperty) {
        if (this.handled) {
            return ((ArrayList) this.wrapped.inner).get(0);
        }
        throw new IllegalStateException("Attempt to read property before parse() has executed");
    }

    @Override // com.android.systemui.statusbar.commandline.Param
    public final void parseArgsFromIter(Iterator it) throws Throwable {
        this.wrapped.parseArgsFromIter(it);
        this.handled = true;
    }
}
