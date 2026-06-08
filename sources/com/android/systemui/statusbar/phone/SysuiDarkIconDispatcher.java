package com.android.systemui.statusbar.phone;

import com.android.systemui.Dumpable;
import com.android.systemui.plugins.DarkIconDispatcher;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface SysuiDarkIconDispatcher extends DarkIconDispatcher, Dumpable {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DarkChange {
        public static final DarkChange EMPTY = new DarkChange(new ArrayList(), 0.0f, -1);
        public final Collection areas;
        public final float darkIntensity;
        public final int tint;

        public DarkChange(Collection collection, float f, int i) {
            this.areas = collection;
            this.darkIntensity = f;
            this.tint = i;
        }
    }
}
