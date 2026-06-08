package com.android.systemui.statusbar.chips.mediaprojection.domain.model;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MediaProjectionStopDialogModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Hidden implements MediaProjectionStopDialogModel {
        public static final Hidden INSTANCE = new Hidden();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Hidden);
        }

        public final int hashCode() {
            return -618354261;
        }

        public final String toString() {
            return "Hidden";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Shown implements MediaProjectionStopDialogModel {
        public final SystemUIDialog.Delegate dialogDelegate;
        public final FunctionReferenceImpl onDismissAction;

        /* JADX WARN: Multi-variable type inference failed */
        public Shown(SystemUIDialog.Delegate delegate, Function0 function0) {
            this.dialogDelegate = delegate;
            this.onDismissAction = (FunctionReferenceImpl) function0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Shown)) {
                return false;
            }
            Shown shown = (Shown) obj;
            return this.dialogDelegate.equals(shown.dialogDelegate) && this.onDismissAction.equals(shown.onDismissAction);
        }

        public final int hashCode() {
            return this.onDismissAction.hashCode() + (this.dialogDelegate.hashCode() * 31);
        }

        public final String toString() {
            return "Shown(dialogDelegate=" + this.dialogDelegate + ", onDismissAction=" + this.onDismissAction + ")";
        }
    }
}
