package com.android.systemui.media.dialog;

import android.content.Context;
import com.android.settingslib.media.MediaDevice;
import com.android.wm.shell.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OutputMediaItemListProxy {
    public Context mContext;
    public List mOutputMediaItemList;
    public List mSelectedMediaItems;
    public List mSpeakersAndDisplaysMediaItems;
    public List mSuggestedMediaItems;

    public static List getRemainingMediaItems(List list, Set set) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaItem mediaItem = (MediaItem) it.next();
            Optional optional = mediaItem.mMediaDeviceOptional;
            if (optional.isPresent() && !set.contains(((MediaDevice) optional.get()).getId())) {
                arrayList.add(mediaItem);
            }
        }
        return arrayList;
    }

    public static void updateMediaItems(List list, List list2, Map map, Set set) {
        ArrayList arrayList = new ArrayList();
        for (MediaItem mediaItem : (CopyOnWriteArrayList) list) {
            if (mediaItem != null && mediaItem.mMediaDeviceOptional.isPresent()) {
                arrayList.add(((MediaDevice) mediaItem.mMediaDeviceOptional.get()).getId());
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            MediaItem mediaItem2 = (MediaItem) map.get(str);
            if (mediaItem2 != null) {
                ((CopyOnWriteArrayList) list2).add(mediaItem2);
                set.add(str);
            }
        }
    }

    public final void clear() {
        ((CopyOnWriteArrayList) this.mSelectedMediaItems).clear();
        ((CopyOnWriteArrayList) this.mSuggestedMediaItems).clear();
        ((CopyOnWriteArrayList) this.mSpeakersAndDisplaysMediaItems).clear();
        ((CopyOnWriteArrayList) this.mOutputMediaItemList).clear();
    }

    public final List getOutputMediaItemList() {
        if (isEmpty() && !((CopyOnWriteArrayList) this.mOutputMediaItemList).isEmpty()) {
            ((CopyOnWriteArrayList) this.mOutputMediaItemList).clear();
        } else if (!isEmpty() && ((CopyOnWriteArrayList) this.mOutputMediaItemList).isEmpty()) {
            List list = this.mOutputMediaItemList;
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            copyOnWriteArrayList.addAll(this.mSelectedMediaItems);
            if (!((CopyOnWriteArrayList) this.mSuggestedMediaItems).isEmpty()) {
                copyOnWriteArrayList.add(new MediaItem(null, this.mContext.getString(R.string.media_output_group_title_suggested), 1, false));
                copyOnWriteArrayList.addAll(this.mSuggestedMediaItems);
            }
            if (!((CopyOnWriteArrayList) this.mSpeakersAndDisplaysMediaItems).isEmpty()) {
                copyOnWriteArrayList.add(new MediaItem(null, this.mContext.getString(R.string.media_output_group_title_speakers_and_displays), 1, false));
                copyOnWriteArrayList.addAll(this.mSpeakersAndDisplaysMediaItems);
            }
            ((CopyOnWriteArrayList) list).addAll(copyOnWriteArrayList);
        }
        return this.mOutputMediaItemList;
    }

    public final boolean isEmpty() {
        return ((CopyOnWriteArrayList) this.mSelectedMediaItems).isEmpty() && ((CopyOnWriteArrayList) this.mSuggestedMediaItems).isEmpty() && ((CopyOnWriteArrayList) this.mSpeakersAndDisplaysMediaItems).isEmpty();
    }

    public final void removeMutingExpectedDevices() {
        ((CopyOnWriteArrayList) this.mSelectedMediaItems).removeIf(new MediaSwitchingController$$ExternalSyntheticLambda1(1));
        ((CopyOnWriteArrayList) this.mSuggestedMediaItems).removeIf(new MediaSwitchingController$$ExternalSyntheticLambda1(1));
        ((CopyOnWriteArrayList) this.mSpeakersAndDisplaysMediaItems).removeIf(new MediaSwitchingController$$ExternalSyntheticLambda1(1));
        ((CopyOnWriteArrayList) this.mOutputMediaItemList).removeIf(new MediaSwitchingController$$ExternalSyntheticLambda1(1));
    }

    public final void updateMediaDevices(List list, MediaDevice mediaDevice, boolean z) {
        Set set = (Set) list.stream().filter(new MediaSwitchingController$$ExternalSyntheticLambda1(0)).map(new OutputMediaItemListProxy$$ExternalSyntheticLambda0()).collect(Collectors.toSet());
        if (mediaDevice != null) {
            set.add(mediaDevice.getId());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaDevice mediaDevice2 = (MediaDevice) it.next();
            String id = mediaDevice2.getId();
            MediaItem mediaItem = new MediaItem(mediaDevice2, mediaDevice2.getName(), 0, false);
            if (z && mediaDevice2.isMutingExpectedDevice()) {
                arrayList.add(0, mediaItem);
            } else if (!z && set.contains(mediaDevice2.getId())) {
                arrayList.add(mediaItem);
            } else if (!mediaDevice2.isSuggestedDevice() || arrayList2.size() >= 2) {
                arrayList3.add(mediaItem);
            } else {
                arrayList2.add(mediaItem);
            }
            map.put(id, mediaItem);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList3 = new CopyOnWriteArrayList();
        if (isEmpty()) {
            copyOnWriteArrayList.addAll(arrayList);
            copyOnWriteArrayList2.addAll(arrayList2);
            copyOnWriteArrayList3.addAll(arrayList3);
        } else {
            HashSet hashSet = new HashSet();
            updateMediaItems(this.mSelectedMediaItems, copyOnWriteArrayList, map, hashSet);
            updateMediaItems(this.mSuggestedMediaItems, copyOnWriteArrayList2, map, hashSet);
            updateMediaItems(this.mSpeakersAndDisplaysMediaItems, copyOnWriteArrayList3, map, hashSet);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.addAll(getRemainingMediaItems(arrayList, hashSet));
            arrayList4.addAll(getRemainingMediaItems(arrayList2, hashSet));
            arrayList4.addAll(getRemainingMediaItems(arrayList3, hashSet));
            copyOnWriteArrayList3.addAll(arrayList4);
        }
        if (!copyOnWriteArrayList.isEmpty()) {
            Optional optional = ((MediaItem) copyOnWriteArrayList.get(0)).mMediaDeviceOptional;
            if (optional.isPresent()) {
                MediaDevice mediaDevice3 = (MediaDevice) optional.get();
                MediaItem mediaItem2 = new MediaItem(mediaDevice3, mediaDevice3.getName(), 0, true);
                copyOnWriteArrayList.remove(0);
                copyOnWriteArrayList.add(0, mediaItem2);
            }
        }
        ((CopyOnWriteArrayList) this.mSelectedMediaItems).clear();
        ((CopyOnWriteArrayList) this.mSelectedMediaItems).addAll(copyOnWriteArrayList);
        ((CopyOnWriteArrayList) this.mSuggestedMediaItems).clear();
        ((CopyOnWriteArrayList) this.mSuggestedMediaItems).addAll(copyOnWriteArrayList2);
        ((CopyOnWriteArrayList) this.mSpeakersAndDisplaysMediaItems).clear();
        ((CopyOnWriteArrayList) this.mSpeakersAndDisplaysMediaItems).addAll(copyOnWriteArrayList3);
        ((CopyOnWriteArrayList) this.mOutputMediaItemList).clear();
    }
}
