package com.android.settingslib.media;

import android.media.MediaRoute2Info;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SuggestedDeviceConnectionManager {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long CONNECTION_TIMEOUT;
    public static final long SCAN_TIMEOUT;
    public StandaloneCoroutine activeJob;
    public CoroutineScope coroutineScope;
    public AtomicBoolean isConnectInProgress;
    public LocalMediaManager localMediaManager;

    static {
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        SCAN_TIMEOUT = DurationKt.toDuration(10, durationUnit);
        CONNECTION_TIMEOUT = DurationKt.toDuration(20, durationUnit);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$awaitConnectToDevice(com.android.settingslib.media.SuggestedDeviceConnectionManager r14, com.android.settingslib.media.MediaDevice r15, android.media.RoutingChangeInfo r16, kotlin.coroutines.jvm.internal.ContinuationImpl r17) throws java.lang.Throwable {
        /*
            r0 = r17
            com.android.settingslib.media.LocalMediaManager r7 = r14.localMediaManager
            java.lang.String r8 = "Connection timed out. id = "
            boolean r1 = r0 instanceof com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnectToDevice$1
            if (r1 == 0) goto L1a
            r1 = r0
            com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnectToDevice$1 r1 = (com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnectToDevice$1) r1
            int r3 = r1.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1a
            int r3 = r3 - r4
            r1.label = r3
        L18:
            r9 = r1
            goto L20
        L1a:
            com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnectToDevice$1 r1 = new com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnectToDevice$1
            r1.<init>(r14, r0)
            goto L18
        L20:
            java.lang.Object r0 = r9.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            r11 = 1
            if (r1 == 0) goto L49
            if (r1 != r11) goto L41
            java.lang.Object r1 = r9.L$3
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r9.L$2
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
            java.lang.Object r3 = r9.L$1
            android.media.RoutingChangeInfo r3 = (android.media.RoutingChangeInfo) r3
            java.lang.Object r3 = r9.L$0
            com.android.settingslib.media.MediaDevice r3 = (com.android.settingslib.media.MediaDevice) r3
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Throwable -> L3f
            goto L71
        L3f:
            r0 = move-exception
            goto L9a
        L41:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L49:
            kotlin.jvm.internal.Ref$ObjectRef r1 = androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticOutline0.m(r0)
            java.lang.String r5 = r15.getId()
            long r12 = com.android.settingslib.media.SuggestedDeviceConnectionManager.CONNECTION_TIMEOUT     // Catch: java.lang.Throwable -> L98
            com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnectToDevice$2 r0 = new com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnectToDevice$2     // Catch: java.lang.Throwable -> L98
            r6 = 0
            r2 = r14
            r3 = r15
            r4 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L98
            r2 = 0
            r9.L$0 = r2     // Catch: java.lang.Throwable -> L98
            r9.L$1 = r2     // Catch: java.lang.Throwable -> L98
            r9.L$2 = r1     // Catch: java.lang.Throwable -> L98
            r9.L$3 = r5     // Catch: java.lang.Throwable -> L98
            r9.label = r11     // Catch: java.lang.Throwable -> L98
            java.lang.Object r0 = kotlinx.coroutines.TimeoutKt.m2671withTimeoutOrNullKLykuaI(r12, r0, r9)     // Catch: java.lang.Throwable -> L98
            if (r0 != r10) goto L6f
            return r10
        L6f:
            r2 = r1
            r1 = r5
        L71:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L7a
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L3f
            goto L8c
        L7a:
            java.lang.String r0 = "SuggestedDeviceConnectionManager"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3f
            r3.<init>(r8)     // Catch: java.lang.Throwable -> L3f
            r3.append(r1)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Throwable -> L3f
            android.util.Log.w(r0, r1)     // Catch: java.lang.Throwable -> L3f
            r0 = 0
        L8c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r1 = r2.element
            com.android.settingslib.media.LocalMediaManager$DeviceCallback r1 = (com.android.settingslib.media.LocalMediaManager.DeviceCallback) r1
            r7.unregisterCallback(r1)
            return r0
        L98:
            r0 = move-exception
            r2 = r1
        L9a:
            java.lang.Object r1 = r2.element
            com.android.settingslib.media.LocalMediaManager$DeviceCallback r1 = (com.android.settingslib.media.LocalMediaManager.DeviceCallback) r1
            r7.unregisterCallback(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.SuggestedDeviceConnectionManager.access$awaitConnectToDevice(com.android.settingslib.media.SuggestedDeviceConnectionManager, com.android.settingslib.media.MediaDevice, android.media.RoutingChangeInfo, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$awaitForDevice(com.android.settingslib.media.SuggestedDeviceConnectionManager r11, java.lang.String r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "SuggestedDeviceConnectionManager"
            com.android.settingslib.media.LocalMediaManager r1 = r11.localMediaManager
            java.lang.String r2 = "Scan timed out. routeId = "
            boolean r3 = r13 instanceof com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitForDevice$1
            if (r3 == 0) goto L19
            r3 = r13
            com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitForDevice$1 r3 = (com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitForDevice$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.label = r4
            goto L1e
        L19:
            com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitForDevice$1 r3 = new com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitForDevice$1
            r3.<init>(r11, r13)
        L1e:
            java.lang.Object r13 = r3.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L44
            if (r5 != r6) goto L3c
            java.lang.Object r11 = r3.L$2
            kotlin.jvm.internal.Ref$ObjectRef r11 = (kotlin.jvm.internal.Ref$ObjectRef) r11
            java.lang.Object r12 = r3.L$1
            com.android.settingslib.media.MediaDevice r12 = (com.android.settingslib.media.MediaDevice) r12
            java.lang.Object r12 = r3.L$0
            java.lang.String r12 = (java.lang.String) r12
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L3a
            goto L81
        L3a:
            r12 = move-exception
            goto La0
        L3c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L44:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r1.mMediaDevicesLock
            monitor-enter(r13)
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> La8
            java.util.List r8 = r1.mMediaDevices     // Catch: java.lang.Throwable -> La8
            r5.<init>(r8)     // Catch: java.lang.Throwable -> La8
            monitor-exit(r13)     // Catch: java.lang.Throwable -> La8
            com.android.settingslib.media.MediaDevice r13 = getDeviceByRouteId(r12, r5)
            if (r13 == 0) goto L5e
            java.lang.String r11 = "Device from cache found."
            android.util.Log.i(r0, r11)
            return r13
        L5e:
            java.lang.String r13 = "Scanning for device."
            android.util.Log.i(r0, r13)
            kotlin.jvm.internal.Ref$ObjectRef r13 = new kotlin.jvm.internal.Ref$ObjectRef
            r13.<init>()
            long r8 = com.android.settingslib.media.SuggestedDeviceConnectionManager.SCAN_TIMEOUT     // Catch: java.lang.Throwable -> L9e
            com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitForDevice$3 r5 = new com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitForDevice$3     // Catch: java.lang.Throwable -> L9e
            r5.<init>(r13, r11, r12, r7)     // Catch: java.lang.Throwable -> L9e
            r3.L$0 = r12     // Catch: java.lang.Throwable -> L9e
            r3.L$1 = r7     // Catch: java.lang.Throwable -> L9e
            r3.L$2 = r13     // Catch: java.lang.Throwable -> L9e
            r3.label = r6     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r11 = kotlinx.coroutines.TimeoutKt.m2671withTimeoutOrNullKLykuaI(r8, r5, r3)     // Catch: java.lang.Throwable -> L9e
            if (r11 != r4) goto L7e
            return r4
        L7e:
            r10 = r13
            r13 = r11
            r11 = r10
        L81:
            com.android.settingslib.media.MediaDevice r13 = (com.android.settingslib.media.MediaDevice) r13     // Catch: java.lang.Throwable -> L3a
            if (r13 != 0) goto L95
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3a
            r13.<init>(r2)     // Catch: java.lang.Throwable -> L3a
            r13.append(r12)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r12 = r13.toString()     // Catch: java.lang.Throwable -> L3a
            android.util.Log.w(r0, r12)     // Catch: java.lang.Throwable -> L3a
            goto L96
        L95:
            r7 = r13
        L96:
            java.lang.Object r11 = r11.element
            com.android.settingslib.media.LocalMediaManager$DeviceCallback r11 = (com.android.settingslib.media.LocalMediaManager.DeviceCallback) r11
            r1.unregisterCallback(r11)
            return r7
        L9e:
            r12 = move-exception
            r11 = r13
        La0:
            java.lang.Object r11 = r11.element
            com.android.settingslib.media.LocalMediaManager$DeviceCallback r11 = (com.android.settingslib.media.LocalMediaManager.DeviceCallback) r11
            r1.unregisterCallback(r11)
            throw r12
        La8:
            r11 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> La8
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.SuggestedDeviceConnectionManager.access$awaitForDevice(com.android.settingslib.media.SuggestedDeviceConnectionManager, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static MediaDevice getDeviceByRouteId(String str, List list) {
        Object obj;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            MediaRoute2Info mediaRoute2Info = ((MediaDevice) next).mRouteInfo;
            if (Intrinsics.areEqual(mediaRoute2Info != null ? mediaRoute2Info.getId() : null, str)) {
                obj = next;
                break;
            }
        }
        return (MediaDevice) obj;
    }
}
