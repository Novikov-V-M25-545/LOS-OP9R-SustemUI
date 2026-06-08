package com.android.systemui.media.controls.shared;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.session.PlaybackState;
import android.os.BadParcelableException;
import android.util.Log;
import com.android.systemui.biometrics.Utils;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.MergingSequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MediaProcessingHelperKt {
    public static final boolean areCustomActionListsEqual(List list, List list2) {
        if (list != list2) {
            if (list != null && list2 != null && list.size() == list2.size()) {
                Iterator it = SequencesKt.zip(CollectionsKt.asSequence(list), CollectionsKt.asSequence(list2)).iterator();
                loop0: while (true) {
                    MergingSequence.AnonymousClass1 anonymousClass1 = (MergingSequence.AnonymousClass1) it;
                    if (!anonymousClass1.hasNext()) {
                        break;
                    }
                    Pair pair = (Pair) anonymousClass1.next();
                    PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) pair.component1();
                    PlaybackState.CustomAction customAction2 = (PlaybackState.CustomAction) pair.component2();
                    if (!Intrinsics.areEqual(customAction.getAction(), customAction2.getAction()) || !Intrinsics.areEqual(customAction.getName(), customAction2.getName()) || customAction.getIcon() != customAction2.getIcon()) {
                        break;
                    }
                    if ((customAction.getExtras() == null) != (customAction2.getExtras() == null)) {
                        break;
                    }
                    if (customAction.getExtras() != null) {
                        for (String str : customAction.getExtras().keySet()) {
                            try {
                                if (!Intrinsics.areEqual(customAction.getExtras().get(str), customAction2.getExtras().get(str))) {
                                    break loop0;
                                }
                            } catch (BadParcelableException e) {
                                Log.e("MediaProcessingHelper", "Cannot unparcel extras", e);
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean areIconsEqual(Context context, Icon icon, Icon icon2) {
        Bitmap bitmap;
        if (!Intrinsics.areEqual(icon, icon2)) {
            if (icon != null && icon2 != null && icon.getType() == icon2.getType()) {
                if (icon.getType() == 1 || icon.getType() == 5) {
                    if (icon.getBitmap().isRecycled() || icon2.getBitmap().isRecycled()) {
                        Log.e("MediaProcessingHelper", "Cannot compare recycled bitmap");
                    } else if (icon.sameAs(icon2) || icon.getBitmap().sameAs(icon2.getBitmap())) {
                    }
                } else {
                    if (icon.getType() == 3 || icon.getType() == 2) {
                        return icon.sameAs(icon2);
                    }
                    Drawable drawableLoadDrawable = icon.loadDrawable(context);
                    Drawable drawableLoadDrawable2 = icon2.loadDrawable(context);
                    if (drawableLoadDrawable != null && (bitmap = Utils.toBitmap(drawableLoadDrawable)) != null) {
                        return bitmap.sameAs(drawableLoadDrawable2 != null ? Utils.toBitmap(drawableLoadDrawable2) : null);
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final long getActiveTimestamp(SystemClock systemClock) {
        ((SystemClockImpl) systemClock).getClass();
        return android.os.SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean isSameMediaData(android.content.Context r8, android.media.session.MediaController r9, com.android.systemui.media.controls.shared.model.MediaData r10, com.android.systemui.media.controls.shared.model.MediaData r11) {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.shared.MediaProcessingHelperKt.isSameMediaData(android.content.Context, android.media.session.MediaController, com.android.systemui.media.controls.shared.model.MediaData, com.android.systemui.media.controls.shared.model.MediaData):boolean");
    }
}
