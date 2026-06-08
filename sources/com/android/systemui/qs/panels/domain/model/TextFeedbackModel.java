package com.android.systemui.qs.panels.domain.model;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface TextFeedbackModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LoadedTextFeedback implements TextFeedbackModel {
        public Icon.Loaded icon;
        public String label;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LoadedTextFeedback)) {
                return false;
            }
            LoadedTextFeedback loadedTextFeedback = (LoadedTextFeedback) obj;
            return Intrinsics.areEqual(this.label, loadedTextFeedback.label) && Intrinsics.areEqual(this.icon, loadedTextFeedback.icon);
        }

        public final int hashCode() {
            return this.icon.hashCode() + (this.label.hashCode() * 31);
        }

        public final String toString() {
            return "LoadedTextFeedback(label=" + this.label + ", icon=" + this.icon + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NoFeedback implements TextFeedbackModel {
        public static final NoFeedback INSTANCE = new NoFeedback();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NoFeedback);
        }

        public final int hashCode() {
            return -244619622;
        }

        public final String toString() {
            return "NoFeedback";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TextFeedback implements TextFeedbackModel {
        public int iconResId;
        public int nameResId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TextFeedback)) {
                return false;
            }
            TextFeedback textFeedback = (TextFeedback) obj;
            return this.nameResId == textFeedback.nameResId && this.iconResId == textFeedback.iconResId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.iconResId) + (Integer.hashCode(this.nameResId) * 31);
        }

        public final String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m(this.nameResId, this.iconResId, "TextFeedback(nameResId=", ", iconResId=", ")");
        }
    }
}
