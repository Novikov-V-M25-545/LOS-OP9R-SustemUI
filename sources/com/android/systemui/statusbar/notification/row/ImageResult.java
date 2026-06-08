package com.android.systemui.statusbar.notification.row;

import android.graphics.drawable.Drawable;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ImageResult {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Empty implements ImageResult {
        public final String reason;
        public final Date time;

        public Empty(String str) {
            Date date = new Date();
            this.reason = str;
            this.time = date;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Empty)) {
                return false;
            }
            Empty empty = (Empty) obj;
            return Intrinsics.areEqual(this.reason, empty.reason) && Intrinsics.areEqual(this.time, empty.time);
        }

        public final int hashCode() {
            return this.time.hashCode() + (this.reason.hashCode() * 31);
        }

        public final String toString() {
            return "Empty(reason=" + this.reason + ", time=" + this.time + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Image implements ImageResult {
        public Drawable drawable;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Image) && Intrinsics.areEqual(this.drawable, ((Image) obj).drawable);
        }

        public final int hashCode() {
            return this.drawable.hashCode();
        }

        public final String toString() {
            return "Image(drawable=" + this.drawable + ")";
        }
    }
}
