package com.android.systemui.recordissue;

import android.os.Handler;
import android.os.Message;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TagsHandler extends Handler {
    public IssueRecordingState state;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (3 != i) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "received unknown msg.what: "));
        }
        ArrayList<String> stringArrayList = message.getData().getStringArrayList("com.android.traceur.tags");
        ArrayList<String> stringArrayList2 = message.getData().getStringArrayList("com.android.traceur.tag_descriptions");
        if (stringArrayList == null || stringArrayList2 == null) {
            throw new IllegalArgumentException("Neither keys: " + stringArrayList + ", nor values: " + stringArrayList2 + " can be null");
        }
        IssueRecordingState issueRecordingState = this.state;
        List<Pair> listZip = CollectionsKt.zip(stringArrayList, stringArrayList2);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listZip, 10));
        for (Pair pair : listZip) {
            arrayList.add(pair.getFirst() + ": " + pair.getSecond());
        }
        issueRecordingState.getPrefs().edit().putStringSet("key_tagTitles", CollectionsKt.toSet(arrayList)).apply();
    }
}
