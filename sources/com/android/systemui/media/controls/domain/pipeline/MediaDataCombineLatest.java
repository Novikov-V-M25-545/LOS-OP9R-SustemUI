package com.android.systemui.media.controls.domain.pipeline;

import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.shared.model.SuggestionData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaDataCombineLatest implements MediaDataManager.Listener {
    public final Set listeners = new LinkedHashSet();
    public final Map entries = new LinkedHashMap();

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataLoaded(String str, String str2, MediaData mediaData) {
        if (str2 == null || str2.equals(str) || !this.entries.containsKey(str2)) {
            Triple triple = (Triple) this.entries.get(str);
            Pair pair = new Pair(triple != null ? (MediaDeviceData) triple.getSecond() : null, triple != null ? (SuggestionData) triple.getThird() : null);
            this.entries.put(str, new Triple(mediaData, (MediaDeviceData) pair.component1(), (SuggestionData) pair.component2()));
            update(str, str);
            return;
        }
        Triple triple2 = (Triple) this.entries.remove(str2);
        Pair pair2 = new Pair(triple2 != null ? (MediaDeviceData) triple2.getSecond() : null, triple2 != null ? (SuggestionData) triple2.getThird() : null);
        this.entries.put(str, new Triple(mediaData, (MediaDeviceData) pair2.component1(), (SuggestionData) pair2.component2()));
        update(str, str2);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataRemoved(String str, boolean z) {
        remove(str, z);
    }

    public final void remove(String str, boolean z) {
        if (((Triple) this.entries.remove(str)) != null) {
            Iterator it = CollectionsKt.toSet(this.listeners).iterator();
            while (it.hasNext()) {
                ((MediaDataManager.Listener) it.next()).onMediaDataRemoved(str, z);
            }
        }
    }

    public final void update(String str, String str2) {
        Triple triple = (Triple) this.entries.get(str);
        MediaData mediaData = triple != null ? (MediaData) triple.getFirst() : null;
        Triple triple2 = (Triple) this.entries.get(str);
        MediaDeviceData mediaDeviceData = triple2 != null ? (MediaDeviceData) triple2.getSecond() : null;
        Triple triple3 = (Triple) this.entries.get(str);
        SuggestionData suggestionData = triple3 != null ? (SuggestionData) triple3.getThird() : null;
        if (mediaData == null || mediaDeviceData == null) {
            return;
        }
        MediaData mediaDataCopy$default = MediaData.copy$default(mediaData, null, null, null, null, null, mediaDeviceData, suggestionData, null, null, 0L, 0L, null, 0, 536846335);
        Iterator it = CollectionsKt.toSet(this.listeners).iterator();
        while (it.hasNext()) {
            ((MediaDataManager.Listener) it.next()).onMediaDataLoaded(str, str2, mediaDataCopy$default);
        }
    }
}
