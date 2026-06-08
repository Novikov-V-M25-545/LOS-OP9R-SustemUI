package com.android.systemui.screenrecord;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaMuxer;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Pair;
import androidx.activity.result.ActivityResultRegistry$register$3$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordingMuxer {
    public final ArrayMap mExtractorIndexToMuxerIndex = new ArrayMap();
    public final ArrayList mExtractors = new ArrayList();
    public final String[] mFiles;
    public final String mOutFile;

    public ScreenRecordingMuxer(String str, String... strArr) {
        this.mFiles = strArr;
        this.mOutFile = str;
        StringBuilder sbM = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("out: ", str, " , in: ");
        sbM.append(strArr[0]);
        Log.d("ScreenRecordingMuxer", sbM.toString());
    }

    public final void mux() {
        int i = 0;
        MediaMuxer mediaMuxer = new MediaMuxer(this.mOutFile, 0);
        for (String str : this.mFiles) {
            MediaExtractor mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(str);
                StringBuilder sbM = PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0.m(str, " track count: ");
                sbM.append(mediaExtractor.getTrackCount());
                Log.d("ScreenRecordingMuxer", sbM.toString());
                this.mExtractors.add(mediaExtractor);
                for (int i2 = 0; i2 < mediaExtractor.getTrackCount(); i2++) {
                    int iAddTrack = mediaMuxer.addTrack(mediaExtractor.getTrackFormat(i2));
                    Log.d("ScreenRecordingMuxer", "created extractor format" + mediaExtractor.getTrackFormat(i2).toString());
                    this.mExtractorIndexToMuxerIndex.put(Pair.create(mediaExtractor, Integer.valueOf(i2)), Integer.valueOf(iAddTrack));
                }
            } catch (IOException e) {
                Log.e("ScreenRecordingMuxer", "error creating extractor: " + str);
                e.printStackTrace();
            }
        }
        mediaMuxer.start();
        for (Pair pair : this.mExtractorIndexToMuxerIndex.keySet()) {
            MediaExtractor mediaExtractor2 = (MediaExtractor) pair.first;
            mediaExtractor2.selectTrack(((Integer) pair.second).intValue());
            int iIntValue = ((Integer) this.mExtractorIndexToMuxerIndex.get(pair)).intValue();
            Log.d("ScreenRecordingMuxer", "track format: " + mediaExtractor2.getTrackFormat(((Integer) pair.second).intValue()));
            mediaExtractor2.seekTo(0L, 2);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4194304);
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            while (true) {
                int sampleData = mediaExtractor2.readSampleData(byteBufferAllocate, byteBufferAllocate.arrayOffset());
                bufferInfo.size = sampleData;
                if (sampleData < 0) {
                    break;
                }
                bufferInfo.presentationTimeUs = mediaExtractor2.getSampleTime();
                bufferInfo.flags = mediaExtractor2.getSampleFlags();
                mediaMuxer.writeSampleData(iIntValue, byteBufferAllocate, bufferInfo);
                mediaExtractor2.advance();
            }
        }
        ArrayList arrayList = this.mExtractors;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((MediaExtractor) obj).release();
        }
        mediaMuxer.stop();
        mediaMuxer.release();
    }
}
