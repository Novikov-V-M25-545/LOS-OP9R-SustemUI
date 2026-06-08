package com.android.systemui.statusbar.notification.logging;

import android.R;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentManagerViewModel$$ExternalSyntheticOutline0;
import com.android.systemui.util.ConvenienceExtensionsKt;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.sequences.SequenceBuilderIterator;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationMemoryViewWalker {
    public static final NotificationMemoryViewWalker INSTANCE = null;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UsageBuilder {
        public int customViews;
        public int largeIcon;
        public int smallIcon;
        public int softwareBitmaps;
        public int style;
        public int systemIcons;
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [kotlin.coroutines.jvm.internal.RestrictedSuspendLambda, kotlin.jvm.functions.Function2] */
    public static void computeViewHierarchyUse(ViewGroup viewGroup, UsageBuilder usageBuilder, HashSet hashSet) {
        ImageView imageView;
        Drawable drawable;
        Bitmap bitmap;
        SequenceBuilderIterator it = SequencesKt__SequenceBuilderKt.iterator(ConvenienceExtensionsKt.getChildren(viewGroup).$block$inlined);
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view instanceof ViewGroup) {
                computeViewHierarchyUse((ViewGroup) view, usageBuilder, hashSet);
            } else {
                view.getClass();
                if ((view instanceof ImageView) && (drawable = (imageView = (ImageView) view).getDrawable()) != null) {
                    int iIdentityHashCode = System.identityHashCode(drawable);
                    if (!hashSet.contains(Integer.valueOf(iIdentityHashCode))) {
                        boolean z = drawable instanceof BitmapDrawable;
                        int allocationByteCount = 0;
                        if (z && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null) {
                            int iIdentityHashCode2 = System.identityHashCode(bitmap);
                            if (!hashSet.contains(Integer.valueOf(iIdentityHashCode2))) {
                                hashSet.add(Integer.valueOf(iIdentityHashCode2));
                                allocationByteCount = bitmap.getAllocationByteCount();
                            }
                        }
                        switch (imageView.getId()) {
                            case R.id.icon:
                            case R.id.conversation_face_pile_top:
                            case R.id.layoutDirection:
                                usageBuilder.smallIcon += allocationByteCount;
                                break;
                            case R.id.aerr_wait:
                            case R.id.expand_button_and_content_container:
                            case R.id.fade_in_out:
                            case R.id.pin_new_text:
                            case R.id.replace_message:
                                usageBuilder.systemIcons += allocationByteCount;
                                break;
                            case R.id.behind:
                                usageBuilder.style += allocationByteCount;
                                break;
                            case R.id.rtl:
                                usageBuilder.largeIcon += allocationByteCount;
                                break;
                            default:
                                if (Log.isLoggable("NotificationMemory", 3)) {
                                    FragmentManagerViewModel$$ExternalSyntheticOutline0.m("Custom view: ", view.getId() == -1 ? "no-id" : view.getResources().getResourceName(view.getId()), "NotificationMemory");
                                }
                                usageBuilder.customViews += allocationByteCount;
                                break;
                        }
                        if (z) {
                            Bitmap bitmap2 = ((BitmapDrawable) drawable).getBitmap();
                            if ((bitmap2 != null ? bitmap2.getConfig() : null) != Bitmap.Config.HARDWARE) {
                                usageBuilder.softwareBitmaps += allocationByteCount;
                            }
                        }
                        hashSet.add(Integer.valueOf(iIdentityHashCode));
                    }
                }
            }
        }
    }

    public static NotificationViewUsage getViewUsage(ViewType viewType, View[] viewArr, HashSet hashSet) {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new NotificationMemoryViewWalker$$ExternalSyntheticLambda0());
        int length = viewArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            View view = viewArr[i];
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                computeViewHierarchyUse(viewGroup, (UsageBuilder) lazy.getValue(), hashSet);
            }
            i++;
        }
        if (!lazy.isInitialized()) {
            return null;
        }
        UsageBuilder usageBuilder = (UsageBuilder) lazy.getValue();
        int i2 = usageBuilder.smallIcon;
        int i3 = usageBuilder.largeIcon;
        int i4 = usageBuilder.systemIcons;
        int i5 = usageBuilder.style;
        int i6 = usageBuilder.customViews;
        int i7 = usageBuilder.softwareBitmaps;
        NotificationViewUsage notificationViewUsage = new NotificationViewUsage();
        notificationViewUsage.viewType = viewType;
        notificationViewUsage.smallIcon = i2;
        notificationViewUsage.largeIcon = i3;
        notificationViewUsage.systemIcons = i4;
        notificationViewUsage.style = i5;
        notificationViewUsage.customViews = i6;
        notificationViewUsage.softwareBitmapsPenalty = i7;
        VarHandle.storeStoreFence();
        return notificationViewUsage;
    }
}
