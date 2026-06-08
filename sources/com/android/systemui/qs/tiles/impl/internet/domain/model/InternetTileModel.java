package com.android.systemui.qs.tiles.impl.internet.domain.model;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileIconModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface InternetTileModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Active implements InternetTileModel {
        public final ContentDescription contentDescription;
        public final InternetTileIconModel icon;
        public final Text secondaryLabel;
        public final CharSequence secondaryTitle;
        public final ContentDescription.Loaded stateDescription;

        public Active(CharSequence charSequence, Text text, InternetTileIconModel internetTileIconModel, ContentDescription.Loaded loaded, ContentDescription contentDescription, int i) {
            charSequence = (i & 1) != 0 ? null : charSequence;
            text = (i & 2) != 0 ? null : text;
            this.secondaryTitle = charSequence;
            this.secondaryLabel = text;
            this.icon = internetTileIconModel;
            this.stateDescription = loaded;
            this.contentDescription = contentDescription;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Active)) {
                return false;
            }
            Active active = (Active) obj;
            return Intrinsics.areEqual(this.secondaryTitle, active.secondaryTitle) && Intrinsics.areEqual(this.secondaryLabel, active.secondaryLabel) && this.icon.equals(active.icon) && Intrinsics.areEqual(this.stateDescription, active.stateDescription) && Intrinsics.areEqual(this.contentDescription, active.contentDescription);
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public final ContentDescription getContentDescription() {
            return this.contentDescription;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public final InternetTileIconModel getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public final Text getSecondaryLabel() {
            return this.secondaryLabel;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public final CharSequence getSecondaryTitle() {
            return this.secondaryTitle;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public final ContentDescription getStateDescription() {
            return this.stateDescription;
        }

        public final int hashCode() {
            CharSequence charSequence = this.secondaryTitle;
            int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            Text text = this.secondaryLabel;
            int iHashCode2 = (this.icon.hashCode() + ((iHashCode + (text == null ? 0 : text.hashCode())) * 31)) * 31;
            ContentDescription.Loaded loaded = this.stateDescription;
            int iHashCode3 = (iHashCode2 + (loaded == null ? 0 : loaded.hashCode())) * 31;
            ContentDescription contentDescription = this.contentDescription;
            return iHashCode3 + (contentDescription != null ? contentDescription.hashCode() : 0);
        }

        public final String toString() {
            return "Active(secondaryTitle=" + ((Object) this.secondaryTitle) + ", secondaryLabel=" + this.secondaryLabel + ", icon=" + this.icon + ", stateDescription=" + this.stateDescription + ", contentDescription=" + this.contentDescription + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Inactive implements InternetTileModel {
        public final ContentDescription contentDescription;
        public final InternetTileIconModel.ResourceId icon;
        public final Text secondaryLabel;
        public final CharSequence secondaryTitle;

        public Inactive(CharSequence charSequence, Text.Resource resource, InternetTileIconModel.ResourceId resourceId, ContentDescription contentDescription, int i) {
            charSequence = (i & 1) != 0 ? null : charSequence;
            resource = (i & 2) != 0 ? null : resource;
            this.secondaryTitle = charSequence;
            this.secondaryLabel = resource;
            this.icon = resourceId;
            this.contentDescription = contentDescription;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Inactive)) {
                return false;
            }
            Inactive inactive = (Inactive) obj;
            return Intrinsics.areEqual(this.secondaryTitle, inactive.secondaryTitle) && Intrinsics.areEqual(this.secondaryLabel, inactive.secondaryLabel) && this.icon.equals(inactive.icon) && this.contentDescription.equals(inactive.contentDescription);
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public final ContentDescription getContentDescription() {
            return this.contentDescription;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public final InternetTileIconModel getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public final Text getSecondaryLabel() {
            return this.secondaryLabel;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public final CharSequence getSecondaryTitle() {
            return this.secondaryTitle;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public final ContentDescription getStateDescription() {
            return null;
        }

        public final int hashCode() {
            CharSequence charSequence = this.secondaryTitle;
            int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            Text text = this.secondaryLabel;
            return this.contentDescription.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.icon.resId, (iHashCode + (text != null ? text.hashCode() : 0)) * 31, 961);
        }

        public final String toString() {
            return "Inactive(secondaryTitle=" + ((Object) this.secondaryTitle) + ", secondaryLabel=" + this.secondaryLabel + ", icon=" + this.icon + ", stateDescription=null, contentDescription=" + this.contentDescription + ")";
        }
    }

    ContentDescription getContentDescription();

    InternetTileIconModel getIcon();

    Text getSecondaryLabel();

    CharSequence getSecondaryTitle();

    ContentDescription getStateDescription();
}
