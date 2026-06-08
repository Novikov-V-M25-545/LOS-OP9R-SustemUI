package com.android.systemui.qs.pipeline.shared;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface TilesUpgradePath {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultSet implements TilesUpgradePath {
        public static final DefaultSet INSTANCE = new DefaultSet();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DefaultSet);
        }

        public final int hashCode() {
            return 316940361;
        }

        public final String toString() {
            return "DefaultSet";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ReadFromSettings implements TilesUpgradePath {
        public Set value;

        public final boolean equals(Object obj) {
            return (obj instanceof ReadFromSettings) && Intrinsics.areEqual(this.value, ((ReadFromSettings) obj).value);
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final String toString() {
            return "ReadFromSettings(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RestoreFromBackup implements TilesUpgradePath {
        public Set value;

        public final boolean equals(Object obj) {
            return (obj instanceof RestoreFromBackup) && Intrinsics.areEqual(this.value, ((RestoreFromBackup) obj).value);
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final String toString() {
            return "RestoreFromBackup(value=" + this.value + ")";
        }
    }
}
