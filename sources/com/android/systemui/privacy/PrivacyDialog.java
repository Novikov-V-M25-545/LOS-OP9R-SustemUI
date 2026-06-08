package com.android.systemui.privacy;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.privacy.logging.PrivacyLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDialog extends SystemUIDialog {
    public PrivacyDialog$clickListener$1 clickListener;
    public List dismissListeners;
    public AtomicBoolean dismissed;
    public String enterpriseText;
    public int iconColorSolid;
    public List list;
    public String phonecall;
    public ViewGroup rootView;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PrivacyElement {
        public boolean active;
        public CharSequence applicationName;
        public CharSequence attributionLabel;
        public CharSequence attributionTag;
        public StringBuilder builder;
        public boolean enterprise;
        public long lastActiveTimestamp;
        public Intent navigationIntent;
        public String packageName;
        public CharSequence permGroupName;
        public boolean phoneCall;
        public CharSequence proxyLabel;
        public PrivacyType type;
        public int userId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PrivacyElement)) {
                return false;
            }
            PrivacyElement privacyElement = (PrivacyElement) obj;
            return this.type == privacyElement.type && Intrinsics.areEqual(this.packageName, privacyElement.packageName) && this.userId == privacyElement.userId && Intrinsics.areEqual(this.applicationName, privacyElement.applicationName) && Intrinsics.areEqual(this.attributionTag, privacyElement.attributionTag) && Intrinsics.areEqual(this.attributionLabel, privacyElement.attributionLabel) && Intrinsics.areEqual(this.proxyLabel, privacyElement.proxyLabel) && this.lastActiveTimestamp == privacyElement.lastActiveTimestamp && this.active == privacyElement.active && this.enterprise == privacyElement.enterprise && this.phoneCall == privacyElement.phoneCall && Intrinsics.areEqual(this.permGroupName, privacyElement.permGroupName) && Intrinsics.areEqual(this.navigationIntent, privacyElement.navigationIntent);
        }

        public final int hashCode() {
            int iHashCode = (this.applicationName.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, this.packageName, 31), 31)) * 31;
            CharSequence charSequence = this.attributionTag;
            int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.attributionLabel;
            int iHashCode3 = (iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.proxyLabel;
            int iHashCode4 = (this.permGroupName.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((iHashCode3 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31, 31, this.lastActiveTimestamp), 31, this.active), 31, this.enterprise), 31, this.phoneCall)) * 31;
            Intent intent = this.navigationIntent;
            return iHashCode4 + (intent != null ? intent.hashCode() : 0);
        }

        public final String toString() {
            return this.builder.toString();
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog, android.app.AlertDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.getAttributes().setFitInsetsTypes(window.getAttributes().getFitInsetsTypes() | WindowInsets.Type.statusBars());
            window.getAttributes().receiveInsetsIgnoringZOrder = true;
            window.setGravity(49);
        }
        setTitle(R.string.ongoing_privacy_dialog_a11y_title);
        setContentView(R.layout.privacy_dialog);
        this.rootView = (ViewGroup) requireViewById(R.id.root);
        for (PrivacyElement privacyElement : this.list) {
            ViewGroup viewGroup = this.rootView;
            String string = null;
            if (viewGroup == null) {
                viewGroup = null;
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            ViewGroup viewGroup2 = this.rootView;
            if (viewGroup2 == null) {
                viewGroup2 = null;
            }
            ViewGroup viewGroup3 = (ViewGroup) layoutInflaterFrom.inflate(R.layout.privacy_dialog_item, viewGroup2, false);
            PrivacyType privacyType = privacyElement.type;
            boolean z = privacyElement.phoneCall;
            Context context = getContext();
            int iOrdinal = privacyType.ordinal();
            if (iOrdinal == 0) {
                i = R.drawable.privacy_item_circle_camera;
            } else if (iOrdinal == 1) {
                i = R.drawable.privacy_item_circle_microphone;
            } else if (iOrdinal == 2) {
                i = R.drawable.privacy_item_circle_location;
            } else {
                if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i = R.drawable.privacy_item_circle_media_projection;
            }
            LayerDrawable layerDrawable = (LayerDrawable) context.getDrawable(i);
            layerDrawable.findDrawableByLayerId(R.id.icon).setTint(this.iconColorSolid);
            ImageView imageView = (ImageView) viewGroup3.requireViewById(R.id.icon);
            imageView.setImageDrawable(layerDrawable);
            imageView.setContentDescription(privacyElement.type.getName(imageView.getContext()));
            int i2 = privacyElement.active ? R.string.ongoing_privacy_dialog_using_op : R.string.ongoing_privacy_dialog_recent_op;
            CharSequence charSequenceConcat = z ? this.phonecall : privacyElement.applicationName;
            if (privacyElement.enterprise) {
                charSequenceConcat = TextUtils.concat(charSequenceConcat, this.enterpriseText);
            }
            CharSequence string2 = getContext().getString(i2, charSequenceConcat);
            CharSequence charSequence = privacyElement.attributionLabel;
            CharSequence charSequence2 = privacyElement.proxyLabel;
            if (charSequence != null && charSequence2 != null) {
                string = getContext().getString(R.string.ongoing_privacy_dialog_attribution_proxy_label, charSequence, charSequence2);
            } else if (charSequence != null) {
                string = getContext().getString(R.string.ongoing_privacy_dialog_attribution_label, charSequence);
            } else if (charSequence2 != null) {
                string = getContext().getString(R.string.ongoing_privacy_dialog_attribution_text, charSequence2);
            }
            if (string != null) {
                string2 = TextUtils.concat(string2, " ", string);
            }
            ((TextView) viewGroup3.requireViewById(R.id.text)).setText(string2);
            if (z) {
                viewGroup3.requireViewById(R.id.chevron).setVisibility(8);
            }
            viewGroup3.setTag(privacyElement);
            if (!z) {
                viewGroup3.setOnClickListener(this.clickListener);
            }
            viewGroup.addView(viewGroup3);
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog
    public final void stop() {
        this.dismissed.set(true);
        Iterator it = this.dismissListeners.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            it.remove();
            PrivacyDialogController$onDialogDismissed$1 privacyDialogController$onDialogDismissed$1 = (PrivacyDialogController$onDialogDismissed$1) weakReference.get();
            if (privacyDialogController$onDialogDismissed$1 != null) {
                PrivacyDialogController privacyDialogController = privacyDialogController$onDialogDismissed$1.this$0;
                PrivacyLogger privacyLogger = privacyDialogController.privacyLogger;
                privacyLogger.getClass();
                LogLevel logLevel = LogLevel.INFO;
                PrivacyLogger$$ExternalSyntheticLambda0 privacyLogger$$ExternalSyntheticLambda0 = new PrivacyLogger$$ExternalSyntheticLambda0(10);
                LogBuffer logBuffer = privacyLogger.buffer;
                logBuffer.commit(logBuffer.obtain("PrivacyLog", logLevel, privacyLogger$$ExternalSyntheticLambda0, null));
                privacyDialogController.uiEventLogger.log(PrivacyDialogEvent.PRIVACY_DIALOG_DISMISSED);
                privacyDialogController.dialog = null;
            }
        }
    }
}
