package com.android.systemui.temporarydisplay.chipbar;

import com.android.systemui.common.shared.model.Text;
import com.android.systemui.media.taptotransfer.sender.MediaTttSenderCoordinator$getUndoButton$onClickListener$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ChipbarEndItem {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Button extends ChipbarEndItem {
        public MediaTttSenderCoordinator$getUndoButton$onClickListener$1 onClickListener;
        public Text.Resource text;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Button)) {
                return false;
            }
            Button button = (Button) obj;
            return this.text.equals(button.text) && this.onClickListener.equals(button.onClickListener);
        }

        public final int hashCode() {
            return this.onClickListener.hashCode() + (Integer.hashCode(this.text.res) * 31);
        }

        public final String toString() {
            return "Button(text=" + this.text + ", onClickListener=" + this.onClickListener + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Error extends ChipbarEndItem {
        public static final Error INSTANCE = new Error();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Loading extends ChipbarEndItem {
        public static final Loading INSTANCE = new Loading();
    }
}
