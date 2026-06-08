package com.android.systemui.display.domain.interactor;

import android.view.Display;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class RearDisplayStateInteractor$State {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Disabled extends RearDisplayStateInteractor$State {
        public static final Disabled INSTANCE = new Disabled();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Disabled);
        }

        public final int hashCode() {
            return 1381614725;
        }

        public final String toString() {
            return "Disabled";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Enabled extends RearDisplayStateInteractor$State {
        public Display innerDisplay;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Enabled) && Intrinsics.areEqual(this.innerDisplay, ((Enabled) obj).innerDisplay);
        }

        public final int hashCode() {
            return this.innerDisplay.hashCode();
        }

        public final String toString() {
            return "Enabled(innerDisplay=" + this.innerDisplay + ")";
        }
    }
}
