package com.android.systemui.privacy;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Interpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.systemui.animation.ViewHierarchyAnimator;
import com.android.systemui.animation.ViewHierarchyAnimator$Companion$createListener$1;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.privacy.logging.PrivacyLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDialogV2 extends SystemUIDialog {
    public Function2 closeApp;
    public View.OnLayoutChangeListener decorViewLayoutListener;
    public List dismissListeners;
    public AtomicBoolean dismissed;
    public List list;
    public Function3 manageApp;
    public Function0 openPrivacyDashboard;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PrivacyElement {
        public CharSequence applicationName;
        public CharSequence attributionLabel;
        public CharSequence attributionTag;
        public StringBuilder builder;
        public boolean isActive;
        public boolean isPhoneCall;
        public boolean isService;
        public long lastActiveTimestamp;
        public Intent navigationIntent;
        public String packageName;
        public String permGroupName;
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
            return this.type == privacyElement.type && Intrinsics.areEqual(this.packageName, privacyElement.packageName) && this.userId == privacyElement.userId && Intrinsics.areEqual(this.applicationName, privacyElement.applicationName) && Intrinsics.areEqual(this.attributionTag, privacyElement.attributionTag) && Intrinsics.areEqual(this.attributionLabel, privacyElement.attributionLabel) && Intrinsics.areEqual(this.proxyLabel, privacyElement.proxyLabel) && this.lastActiveTimestamp == privacyElement.lastActiveTimestamp && this.isActive == privacyElement.isActive && this.isPhoneCall == privacyElement.isPhoneCall && this.isService == privacyElement.isService && Intrinsics.areEqual(this.permGroupName, privacyElement.permGroupName) && Intrinsics.areEqual(this.navigationIntent, privacyElement.navigationIntent);
        }

        public final int hashCode() {
            int iHashCode = (this.applicationName.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, this.packageName, 31), 31)) * 31;
            CharSequence charSequence = this.attributionTag;
            int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.attributionLabel;
            int iHashCode3 = (iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.proxyLabel;
            return this.navigationIntent.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((iHashCode3 + (charSequence3 != null ? charSequence3.hashCode() : 0)) * 31, 31, this.lastActiveTimestamp), 31, this.isActive), 31, this.isPhoneCall), 31, this.isService), this.permGroupName, 31);
        }

        public final String toString() {
            return this.builder.toString();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.privacy.PrivacyDialogV2$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ PrivacyDialogV2 this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.dismiss();
                    break;
                case 1:
                    Object tag = view.getTag();
                    if (tag != null) {
                        PrivacyDialogV2 privacyDialogV2 = this.this$0;
                        PrivacyElement privacyElement = (PrivacyElement) tag;
                        int i = privacyElement.userId;
                        String str = privacyElement.packageName;
                        ((PrivacyDialogControllerV2$showDialog$1$1$d$2) privacyDialogV2.closeApp).invoke(str, Integer.valueOf(i));
                        ViewGroup viewGroup = (ViewGroup) privacyDialogV2.requireViewById(R.id.privacy_dialog_items_container);
                        int childCount = viewGroup.getChildCount();
                        boolean z = false;
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = viewGroup.getChildAt(i2);
                            Button button = (Button) childAt.findViewById(R.id.privacy_dialog_close_app_button);
                            if (button != null && button.getTag() != null) {
                                PrivacyElement privacyElement2 = (PrivacyElement) button.getTag();
                                if (Intrinsics.areEqual(privacyElement2.packageName, str) && privacyElement2.userId == i) {
                                    childAt.setEnabled(false);
                                    View viewFindViewById = childAt.findViewById(R.id.privacy_dialog_item_header_expand_toggle);
                                    viewFindViewById.getClass();
                                    ((ImageView) viewFindViewById).setVisibility(8);
                                    CharSequence charSequence = privacyElement2.applicationName;
                                    View viewFindViewById2 = childAt.findViewById(R.id.privacy_dialog_item_header_icon);
                                    viewFindViewById2.getClass();
                                    privacyDialogV2.updateIconView((ImageView) viewFindViewById2, privacyDialogV2.getMutableDrawable(R.drawable.privacy_dialog_check_icon), false);
                                    String string = privacyDialogV2.getContext().getString(R.string.privacy_dialog_close_app_message, charSequence);
                                    View viewFindViewById3 = childAt.findViewById(R.id.privacy_dialog_item_header_summary);
                                    viewFindViewById3.getClass();
                                    TextView textView = (TextView) viewFindViewById3;
                                    textView.setText(string);
                                    textView.setContentDescription(string);
                                    View viewFindViewById4 = childAt.findViewById(R.id.privacy_dialog_item_header_expanded_layout);
                                    viewFindViewById4.getClass();
                                    if (viewFindViewById4.getVisibility() == 0) {
                                        viewFindViewById4.setVisibility(8);
                                        z = true;
                                    }
                                }
                            }
                        }
                        if (z) {
                            ViewHierarchyAnimator.Companion companion = ViewHierarchyAnimator.Companion;
                            Window window = privacyDialogV2.getWindow();
                            window.getClass();
                            View decorView = window.getDecorView();
                            Interpolator interpolator = ViewHierarchyAnimator.DEFAULT_INTERPOLATOR;
                            EmptySet emptySet = EmptySet.INSTANCE;
                            if (ViewHierarchyAnimator.Companion.occupiesSpace(decorView.getVisibility(), decorView.getLeft(), decorView.getTop(), decorView.getRight(), decorView.getBottom())) {
                                ViewHierarchyAnimator$Companion$createListener$1 viewHierarchyAnimator$Companion$createListener$1 = new ViewHierarchyAnimator$Companion$createListener$1();
                                viewHierarchyAnimator$Companion$createListener$1.$origin = null;
                                viewHierarchyAnimator$Companion$createListener$1.$ignorePreviousValues = false;
                                viewHierarchyAnimator$Companion$createListener$1.$interpolator = interpolator;
                                viewHierarchyAnimator$Companion$createListener$1.$duration = 500L;
                                viewHierarchyAnimator$Companion$createListener$1.$onAnimationEnd = null;
                                VarHandle.storeStoreFence();
                                ViewHierarchyAnimator.Companion.addListener(decorView, viewHierarchyAnimator$Companion$createListener$1, true, emptySet);
                                break;
                            }
                        }
                    }
                    break;
                case 2:
                    Object tag2 = view.getTag();
                    if (tag2 != null) {
                        PrivacyElement privacyElement3 = (PrivacyElement) tag2;
                        this.this$0.manageApp.invoke(privacyElement3.packageName, Integer.valueOf(privacyElement3.userId), privacyElement3.navigationIntent);
                    }
                    break;
                default:
                    this.this$0.openPrivacyDashboard.invoke();
                    break;
            }
        }
    }

    public final int getForegroundColor(boolean z) {
        return z ? getContext().getColor(android.R.color.materialColorOnSecondaryFixed) : getContext().getColor(android.R.color.materialColorOnTertiaryFixed);
    }

    public final Drawable getMutableDrawable(int i) {
        Drawable drawable = getContext().getDrawable(i);
        drawable.getClass();
        return drawable.mutate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01bd  */
    /* JADX WARN: Type inference failed for: r0v15, types: [android.view.LayoutInflater] */
    /* JADX WARN: Type inference failed for: r0v19, types: [android.content.pm.PackageManager] */
    /* JADX WARN: Type inference failed for: r0v30, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r0v51, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v2, types: [android.content.pm.PackageItemInfo] */
    /* JADX WARN: Type inference failed for: r14v4, types: [android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r17v0, types: [android.app.AlertDialog, com.android.systemui.privacy.PrivacyDialogV2, com.android.systemui.statusbar.phone.SystemUIDialog] */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.content.pm.PackageManager] */
    /* JADX WARN: Type inference failed for: r7v11, types: [android.view.LayoutInflater] */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.view.LayoutInflater] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.CharSequence] */
    @Override // com.android.systemui.statusbar.phone.SystemUIDialog, android.app.AlertDialog, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r18) {
        /*
            Method dump skipped, instruction units count: 806
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.privacy.PrivacyDialogV2.onCreate(android.os.Bundle):void");
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog
    public final void stop() {
        this.dismissed.set(true);
        Iterator it = this.dismissListeners.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            it.remove();
            PrivacyDialogControllerV2$onDialogDismissed$1 privacyDialogControllerV2$onDialogDismissed$1 = (PrivacyDialogControllerV2$onDialogDismissed$1) weakReference.get();
            if (privacyDialogControllerV2$onDialogDismissed$1 != null) {
                PrivacyDialogControllerV2 privacyDialogControllerV2 = privacyDialogControllerV2$onDialogDismissed$1.this$0;
                PrivacyLogger privacyLogger = privacyDialogControllerV2.privacyLogger;
                LogLevel logLevel = LogLevel.INFO;
                PrivacyLogger$$ExternalSyntheticLambda0 privacyLogger$$ExternalSyntheticLambda0 = new PrivacyLogger$$ExternalSyntheticLambda0(10);
                LogBuffer logBuffer = privacyLogger.buffer;
                logBuffer.commit(logBuffer.obtain("PrivacyLog", logLevel, privacyLogger$$ExternalSyntheticLambda0, null));
                privacyDialogControllerV2.uiEventLogger.log(PrivacyDialogEvent.PRIVACY_DIALOG_DISMISSED);
                privacyDialogControllerV2.dialog = null;
            }
        }
        if (this.decorViewLayoutListener != null) {
            Window window = getWindow();
            window.getClass();
            window.getDecorView().removeOnLayoutChangeListener(this.decorViewLayoutListener);
        }
    }

    public final void updateExpansion(AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, View view, View view2, ImageView imageView) {
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat2 = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE;
        view2.setVisibility(Intrinsics.areEqual(accessibilityActionCompat, accessibilityActionCompat2) ? 8 : 0);
        imageView.setImageResource(Intrinsics.areEqual(accessibilityActionCompat, accessibilityActionCompat2) ? R.drawable.privacy_dialog_expand_toggle_down : R.drawable.privacy_dialog_expand_toggle_up);
        String string = getContext().getString(Intrinsics.areEqual(accessibilityActionCompat, accessibilityActionCompat2) ? R.string.privacy_dialog_expand_action : R.string.privacy_dialog_collapse_action);
        ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, string, null);
        if (Intrinsics.areEqual(accessibilityActionCompat, accessibilityActionCompat2)) {
            accessibilityActionCompat2 = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND;
        }
        ViewCompat.replaceAccessibilityAction(view, accessibilityActionCompat2, string, PrivacyDialogV2$updateExpansion$expandCollapseAccessibilityListener$1.INSTANCE);
        ViewCompat.removeActionWithId(view, accessibilityActionCompat.getId());
        ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(view, 0);
    }

    public final void updateIconView(ImageView imageView, Drawable drawable, boolean z) {
        drawable.setTint(getForegroundColor(z));
        Drawable mutableDrawable = getMutableDrawable(R.drawable.privacy_dialog_background_circle);
        mutableDrawable.setTint(z ? getContext().getColor(android.R.color.materialColorSecondaryFixedDim) : getContext().getColor(android.R.color.materialColorTertiaryContainer));
        int dimension = (int) getContext().getResources().getDimension(R.dimen.ongoing_appops_dialog_circle_size);
        int dimension2 = (int) getContext().getResources().getDimension(R.dimen.ongoing_appops_dialog_icon_size);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{mutableDrawable, drawable});
        layerDrawable.setLayerSize(0, dimension, dimension);
        layerDrawable.setLayerGravity(0, 17);
        layerDrawable.setLayerSize(1, dimension2, dimension2);
        layerDrawable.setLayerGravity(1, 17);
        imageView.setImageDrawable(layerDrawable);
    }
}
