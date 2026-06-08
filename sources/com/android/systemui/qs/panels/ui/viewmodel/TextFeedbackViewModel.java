package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.footer.ui.viewmodel.FooterTextButtonViewModel;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface TextFeedbackViewModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LoadedTextFeedback implements TextFeedbackViewModel, FooterTextButtonViewModel {
        public final Icon.Loaded icon;
        public final String text;

        public LoadedTextFeedback(String str, Icon.Loaded loaded) {
            this.text = str;
            this.icon = loaded;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LoadedTextFeedback)) {
                return false;
            }
            LoadedTextFeedback loadedTextFeedback = (LoadedTextFeedback) obj;
            return Intrinsics.areEqual(this.text, loadedTextFeedback.text) && this.icon.equals(loadedTextFeedback.icon);
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterTextButtonViewModel
        public final Function2 getOnClick() {
            return null;
        }

        public final int hashCode() {
            return Boolean.hashCode(false) + ((this.icon.hashCode() + (this.text.hashCode() * 31)) * 961);
        }

        public final String toString() {
            return "LoadedTextFeedback(text=" + this.text + ", icon=" + this.icon + ", onClick=null, hasNewChanges=false)";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NoFeedback implements TextFeedbackViewModel {
        public static final NoFeedback INSTANCE = new NoFeedback();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NoFeedback);
        }

        public final int hashCode() {
            return 2001002996;
        }

        public final String toString() {
            return "NoFeedback";
        }
    }
}
