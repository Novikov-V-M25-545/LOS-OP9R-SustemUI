package com.android.systemui.screenshot.policy;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.systemui.screenshot.data.model.DisplayContentModel;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface CapturePolicy {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface PolicyResult {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Matched implements PolicyResult {
            public final LegacyCaptureParameters parameters;
            public final String policy;
            public final String reason;

            public Matched(String str, String str2, LegacyCaptureParameters legacyCaptureParameters) {
                this.policy = str;
                this.reason = str2;
                this.parameters = legacyCaptureParameters;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Matched)) {
                    return false;
                }
                Matched matched = (Matched) obj;
                return Intrinsics.areEqual(this.policy, matched.policy) && Intrinsics.areEqual(this.reason, matched.reason) && Intrinsics.areEqual(this.parameters, matched.parameters);
            }

            public final int hashCode() {
                return this.parameters.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.policy.hashCode() * 31, this.reason, 31);
            }

            public final String toString() {
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("Matched(policy=", this.policy, ", reason=", this.reason, ", parameters=");
                sbM.append(this.parameters);
                sbM.append(")");
                return sbM.toString();
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class NotMatched implements PolicyResult {
            public final String policy;
            public final String reason;

            public NotMatched(String str, String str2) {
                this.policy = str;
                this.reason = str2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof NotMatched)) {
                    return false;
                }
                NotMatched notMatched = (NotMatched) obj;
                return Intrinsics.areEqual(this.policy, notMatched.policy) && Intrinsics.areEqual(this.reason, notMatched.reason);
            }

            public final int hashCode() {
                return this.reason.hashCode() + (this.policy.hashCode() * 31);
            }

            public final String toString() {
                return MotionLayout$$ExternalSyntheticOutline0.m("NotMatched(policy=", this.policy, ", reason=", this.reason, ")");
            }
        }
    }

    Object check(DisplayContentModel displayContentModel, ContinuationImpl continuationImpl);
}
