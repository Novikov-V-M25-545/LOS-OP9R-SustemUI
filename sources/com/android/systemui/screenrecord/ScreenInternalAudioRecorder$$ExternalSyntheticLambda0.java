package com.android.systemui.screenrecord;

import android.util.Log;
import android.util.MathUtils;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenInternalAudioRecorder$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ScreenInternalAudioRecorder f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        short[] sArr;
        short[] sArr2;
        int i;
        int i2;
        boolean z;
        short[] sArr3;
        int i3;
        ScreenInternalAudioRecorder screenInternalAudioRecorder = this.f$0;
        int i4 = this.f$1;
        byte[] bArr = new byte[i4];
        boolean z2 = screenInternalAudioRecorder.mMic;
        if (z2) {
            int i5 = i4 / 2;
            sArr = new short[i5];
            sArr2 = new short[i5];
        } else {
            sArr = null;
            sArr2 = null;
        }
        short s = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            if (!screenInternalAudioRecorder.mStarted) {
                break;
            }
            if (z2) {
                int i10 = screenInternalAudioRecorder.mAudioRecord.read(sArr, i6, sArr.length - i6);
                int i11 = screenInternalAudioRecorder.mAudioRecordMic.read(sArr2, i7, sArr2.length - i7);
                if (i10 < 0 && i11 < 0) {
                    break;
                }
                if (i10 < 0) {
                    Arrays.fill(sArr, s);
                    i6 = i7;
                    i10 = i11;
                }
                if (i11 < 0) {
                    Arrays.fill(sArr2, s);
                    i7 = i6;
                    i11 = i10;
                }
                i8 = i10 + i6;
                i9 = i11 + i7;
                int iMin = Math.min(i8, i9);
                i2 = iMin * 2;
                int i12 = s;
                while (true) {
                    i3 = 32767;
                    if (i12 >= iMin) {
                        break;
                    }
                    sArr2[i12] = (short) MathUtils.constrain((int) (sArr2[i12] * 1.4f), -32768, 32767);
                    i12++;
                }
                int i13 = 0;
                while (i13 < iMin) {
                    short sConstrain = (short) MathUtils.constrain(sArr[i13] + sArr2[i13], -32768, i3);
                    int i14 = i13 * 2;
                    bArr[i14] = (byte) (sConstrain & 255);
                    bArr[i14 + 1] = (byte) ((sConstrain >> 8) & 255);
                    i13++;
                    i3 = 32767;
                }
                for (int i15 = 0; i15 < i6 - iMin; i15++) {
                    sArr[i15] = sArr[iMin + i15];
                }
                for (int i16 = 0; i16 < i7 - iMin; i16++) {
                    sArr2[i16] = sArr2[iMin + i16];
                }
                i6 = i8 - iMin;
                i7 = i9 - iMin;
                i = 0;
            } else {
                i = 0;
                i2 = screenInternalAudioRecorder.mAudioRecord.read(bArr, 0, i4);
            }
            if (i2 < 0) {
                StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i2, i8, "read error ", ", shorts internal: ", ", shorts mic: ");
                sbM.append(i9);
                Log.e("ScreenAudioRecorder", sbM.toString());
                break;
            }
            int i17 = i;
            while (true) {
                if (i2 <= 0) {
                    z = z2;
                    sArr3 = sArr2;
                    break;
                }
                z = z2;
                sArr3 = sArr2;
                int iDequeueInputBuffer = screenInternalAudioRecorder.mCodec.dequeueInputBuffer(500L);
                if (iDequeueInputBuffer < 0) {
                    screenInternalAudioRecorder.writeOutput();
                    break;
                }
                ByteBuffer inputBuffer = screenInternalAudioRecorder.mCodec.getInputBuffer(iDequeueInputBuffer);
                inputBuffer.clear();
                int iCapacity = inputBuffer.capacity();
                if (i2 <= iCapacity) {
                    iCapacity = i2;
                }
                i2 -= iCapacity;
                inputBuffer.put(bArr, i17, iCapacity);
                i17 += iCapacity;
                screenInternalAudioRecorder.mCodec.queueInputBuffer(iDequeueInputBuffer, 0, iCapacity, screenInternalAudioRecorder.mPresentationTime, 0);
                long j = screenInternalAudioRecorder.mTotalBytes + ((long) iCapacity);
                screenInternalAudioRecorder.mTotalBytes = j;
                screenInternalAudioRecorder.mConfig.getClass();
                screenInternalAudioRecorder.mPresentationTime = ((j / 2) * 1000000) / ((long) 44100);
                screenInternalAudioRecorder.writeOutput();
                z2 = z;
                sArr2 = sArr3;
            }
            z2 = z;
            sArr2 = sArr3;
            s = 0;
        }
        screenInternalAudioRecorder.mCodec.queueInputBuffer(screenInternalAudioRecorder.mCodec.dequeueInputBuffer(500L), 0, 0, screenInternalAudioRecorder.mPresentationTime, 4);
        screenInternalAudioRecorder.writeOutput();
    }
}
