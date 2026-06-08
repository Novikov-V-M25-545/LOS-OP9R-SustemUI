package com.android.systemui.media.controls.domain.pipeline;

import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.shared.model.SuggestionData;
import kotlin.Pair;
import kotlin.Triple;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaDeviceManager$Entry$updateCurrent$1 implements Runnable {
    public /* synthetic */ Object $newCurrent;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaDeviceManager this$0;
    public /* synthetic */ MediaDeviceManager.Entry this$1;

    public /* synthetic */ MediaDeviceManager$Entry$updateCurrent$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                MediaDeviceManager mediaDeviceManager = this.this$0;
                MediaDeviceManager.Entry entry = this.this$1;
                MediaDeviceManager.access$processDevice(mediaDeviceManager, entry.key, entry.oldKey, (MediaDeviceData) this.$newCurrent);
                break;
            default:
                MediaDeviceManager mediaDeviceManager2 = this.this$0;
                MediaDeviceManager.Entry entry2 = this.this$1;
                String str = entry2.key;
                String str2 = entry2.oldKey;
                SuggestionData suggestionData = (SuggestionData) this.$newCurrent;
                for (MediaDataCombineLatest mediaDataCombineLatest : mediaDeviceManager2.listeners) {
                    if (str2 != null) {
                        mediaDataCombineLatest.getClass();
                        if (!str2.equals(str) && mediaDataCombineLatest.entries.containsKey(str2)) {
                            Triple triple = (Triple) mediaDataCombineLatest.entries.remove(str2);
                            Pair pair = new Pair(triple != null ? (MediaData) triple.getFirst() : null, triple != null ? (MediaDeviceData) triple.getSecond() : null);
                            mediaDataCombineLatest.entries.put(str, new Triple((MediaData) pair.component1(), (MediaDeviceData) pair.component2(), suggestionData));
                            mediaDataCombineLatest.update(str, str2);
                        }
                    }
                    Triple triple2 = (Triple) mediaDataCombineLatest.entries.get(str);
                    Pair pair2 = new Pair(triple2 != null ? (MediaData) triple2.getFirst() : null, triple2 != null ? (MediaDeviceData) triple2.getSecond() : null);
                    mediaDataCombineLatest.entries.put(str, new Triple((MediaData) pair2.component1(), (MediaDeviceData) pair2.component2(), suggestionData));
                    mediaDataCombineLatest.update(str, str);
                }
                break;
        }
    }
}
