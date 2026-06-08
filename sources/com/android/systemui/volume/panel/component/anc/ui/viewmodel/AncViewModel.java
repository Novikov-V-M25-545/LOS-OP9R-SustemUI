package com.android.systemui.volume.panel.component.anc.ui.viewmodel;

import android.app.PendingIntent;
import android.content.Intent;
import androidx.slice.Slice;
import androidx.slice.SliceItem;
import com.android.systemui.volume.panel.component.anc.domain.AncAvailabilityCriteria;
import com.android.systemui.volume.panel.component.anc.domain.interactor.AncSliceInteractor;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArrayDeque;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AncViewModel {
    public AncAvailabilityCriteria availabilityCriteria;
    public ReadonlyStateFlow buttonSlice;
    public AncSliceInteractor interactor;
    public ReadonlyStateFlow popupSlice;

    public static boolean isClickable(Slice slice) {
        Slice slice2;
        List listAsList;
        if (slice == null) {
            return false;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.addAll(Arrays.asList(slice.mItems));
        while (!arrayDeque.isEmpty()) {
            SliceItem sliceItem = (SliceItem) arrayDeque.removeFirst();
            String str = sliceItem.mFormat;
            int iHashCode = str.hashCode();
            if (iHashCode != -1422950858) {
                if (iHashCode == 109526418 && str.equals("slice") && (slice2 = sliceItem.getSlice()) != null && (listAsList = Arrays.asList(slice2.mItems)) != null) {
                    arrayDeque.addAll(listAsList);
                }
            } else if (str.equals("action")) {
                PendingIntent action = sliceItem.getAction();
                Intent intent = action != null ? action.getIntent() : null;
                if (intent != null && intent.hasExtra("EXTRA_ANC_ENABLED")) {
                    return intent.getBooleanExtra("EXTRA_ANC_ENABLED", true);
                }
            } else {
                continue;
            }
        }
        return true;
    }
}
