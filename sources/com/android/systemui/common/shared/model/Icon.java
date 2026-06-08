package com.android.systemui.common.shared.model;

import android.graphics.drawable.Drawable;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Icon {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Loaded extends Icon {
        public final ContentDescription contentDescription;
        public final Drawable drawable;
        public final String packageName;
        public final Integer resId;

        public Loaded(Drawable drawable) {
            this(drawable, (ContentDescription) null, (Integer) (0 == true ? 1 : 0), 12);
        }

        public final boolean equals(Object obj) {
            Loaded loaded;
            Integer num;
            if (!(obj instanceof Loaded)) {
                return false;
            }
            ContentDescription contentDescription = this.contentDescription;
            String str = this.packageName;
            Integer num2 = this.resId;
            if (num2 != null && (num = (loaded = (Loaded) obj).resId) != null) {
                return Intrinsics.areEqual(num2, num) && Intrinsics.areEqual(str, loaded.packageName) && Intrinsics.areEqual(contentDescription, loaded.contentDescription);
            }
            Loaded loaded2 = (Loaded) obj;
            return Intrinsics.areEqual(num2, loaded2.resId) && Intrinsics.areEqual(str, loaded2.packageName) && Intrinsics.areEqual(this.drawable, loaded2.drawable) && Intrinsics.areEqual(contentDescription, loaded2.contentDescription);
        }

        @Override // com.android.systemui.common.shared.model.Icon
        public final ContentDescription getContentDescription() {
            return this.contentDescription;
        }

        public final int hashCode() {
            ContentDescription contentDescription = this.contentDescription;
            Integer num = this.resId;
            return num != null ? Objects.hash(num, this.packageName, contentDescription) : Objects.hash(this.drawable, contentDescription);
        }

        public final String toString() {
            return "Loaded(drawable=" + this.drawable + ", contentDescription=" + this.contentDescription + ", resId=" + this.resId + ", packageName=" + this.packageName + ")";
        }

        public Loaded(Drawable drawable, ContentDescription contentDescription, Integer num, String str) {
            this.drawable = drawable;
            this.contentDescription = contentDescription;
            this.resId = num;
            this.packageName = str;
            if (str != null && num == null) {
                throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("resId is required if packageName is not null (got ", str, ")").toString());
            }
        }

        public /* synthetic */ Loaded(Drawable drawable, ContentDescription contentDescription, Integer num, int i) {
            this(drawable, contentDescription, (i & 4) != 0 ? null : num, (String) null);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Resource extends Icon {
        public final ContentDescription contentDescription;
        public final int resId;

        public Resource(int i, ContentDescription contentDescription) {
            this.resId = i;
            this.contentDescription = contentDescription;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Resource)) {
                return false;
            }
            Resource resource = (Resource) obj;
            return this.resId == resource.resId && Intrinsics.areEqual(this.contentDescription, resource.contentDescription);
        }

        @Override // com.android.systemui.common.shared.model.Icon
        public final ContentDescription getContentDescription() {
            return this.contentDescription;
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.resId) * 31;
            ContentDescription contentDescription = this.contentDescription;
            return iHashCode + (contentDescription == null ? 0 : contentDescription.hashCode());
        }

        public final String toString() {
            return "Resource(resId=" + this.resId + ", contentDescription=" + this.contentDescription + ")";
        }
    }

    public abstract ContentDescription getContentDescription();
}
