package com.android.systemui.media.controls.domain.resume;

import android.content.ComponentName;
import android.media.MediaDescription;
import android.util.Log;
import com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl;
import com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaResumeListener$tryUpdateResumptionList$1 extends ResumeMediaBrowser.Callback {
    public /* synthetic */ ComponentName $componentName;
    public /* synthetic */ String $key;
    public /* synthetic */ MediaResumeListener this$0;

    @Override // com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser.Callback
    public final void addTrack(MediaDescription mediaDescription, ComponentName componentName, ResumeMediaBrowser resumeMediaBrowser) {
        Object next;
        MediaResumeListener mediaResumeListener = this.this$0;
        ComponentName componentName2 = this.$componentName;
        if (Log.isLoggable("MediaResumeListener", 3)) {
            Log.d("MediaResumeListener", "Can get resumable media for " + resumeMediaBrowser.mUserId + " from " + componentName2);
        }
        LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = mediaResumeListener.mediaDataManager;
        if (legacyMediaDataManagerImpl == null) {
            legacyMediaDataManagerImpl = null;
        }
        String str = this.$key;
        ComponentName componentName3 = this.$componentName;
        MediaResumeListener$getResumeAction$1 mediaResumeListener$getResumeAction$1 = new MediaResumeListener$getResumeAction$1();
        mediaResumeListener$getResumeAction$1.this$0 = mediaResumeListener;
        mediaResumeListener$getResumeAction$1.$componentName = componentName3;
        VarHandle.storeStoreFence();
        legacyMediaDataManagerImpl.setResumeAction(mediaResumeListener$getResumeAction$1, str);
        ComponentName componentName4 = this.$componentName;
        ConcurrentLinkedQueue concurrentLinkedQueue = mediaResumeListener.resumeComponents;
        Iterator it = concurrentLinkedQueue.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((ComponentName) ((Pair) next).getFirst()).equals(componentName4)) {
                    break;
                }
            }
        }
        concurrentLinkedQueue.remove(next);
        ((SystemClockImpl) mediaResumeListener.systemClock).getClass();
        mediaResumeListener.resumeComponents.add(new Pair(componentName4, Long.valueOf(System.currentTimeMillis())));
        if (mediaResumeListener.resumeComponents.size() > 5) {
            mediaResumeListener.resumeComponents.remove();
        }
        mediaResumeListener.writeSharedPrefs();
        mediaResumeListener.setMediaBrowser(null);
    }

    @Override // com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser.Callback
    public final void onConnected() {
        ComponentName componentName = this.$componentName;
        if (Log.isLoggable("MediaResumeListener", 3)) {
            Log.d("MediaResumeListener", "Connected to " + componentName);
        }
    }

    @Override // com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser.Callback
    public final void onError() {
        Log.e("MediaResumeListener", "Cannot resume with " + this.$componentName);
        this.this$0.setMediaBrowser(null);
    }
}
