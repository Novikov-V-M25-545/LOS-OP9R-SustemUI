package com.android.systemui.flashlight.shared.model;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface FlashlightModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Available extends FlashlightModel {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Binary implements Available {
            public final boolean enabled;

            public Binary(boolean z) {
                this.enabled = z;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Binary) && this.enabled == ((Binary) obj).enabled;
            }

            @Override // com.android.systemui.flashlight.shared.model.FlashlightModel.Available
            public final boolean getEnabled() {
                return this.enabled;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.enabled);
            }

            public final String toString() {
                return ClockEventController$$ExternalSyntheticOutline0.m("Binary(enabled=", ")", this.enabled);
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Level implements Available {
            public final boolean enabled;
            public final int level;
            public final int max;

            public Level(int i, int i2, boolean z) {
                this.enabled = z;
                this.level = i;
                this.max = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Level)) {
                    return false;
                }
                Level level = (Level) obj;
                return this.enabled == level.enabled && this.level == level.level && this.max == level.max;
            }

            @Override // com.android.systemui.flashlight.shared.model.FlashlightModel.Available
            public final boolean getEnabled() {
                return this.enabled;
            }

            public final int hashCode() {
                return Integer.hashCode(this.max) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.level, Boolean.hashCode(this.enabled) * 31, 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Level(enabled=");
                sb.append(this.enabled);
                sb.append(", level=");
                sb.append(this.level);
                sb.append(", max=");
                return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, this.max, ")");
            }
        }

        boolean getEnabled();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Unavailable extends FlashlightModel {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public interface Temporarily extends Unavailable {

            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class CameraInUse implements Temporarily {
                public static final CameraInUse INSTANCE = new CameraInUse();

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof CameraInUse);
                }

                public final int hashCode() {
                    return -579493649;
                }

                public final String toString() {
                    return "CameraInUse";
                }
            }

            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class Loading implements Temporarily {
                public static final Loading INSTANCE = new Loading();

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof Loading);
                }

                public final int hashCode() {
                    return -1746510546;
                }

                public final String toString() {
                    return "Loading";
                }
            }

            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class NotFound implements Temporarily {
                public static final NotFound INSTANCE = new NotFound();

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof NotFound);
                }

                public final int hashCode() {
                    return 1399835325;
                }

                public final String toString() {
                    return "NotFound";
                }
            }
        }
    }
}
