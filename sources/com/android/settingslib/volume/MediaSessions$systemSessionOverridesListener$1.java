package com.android.settingslib.volume;

import android.media.AppId;
import android.media.MediaRouter2;
import android.util.Log;
import com.android.settingslib.volume.MediaSessions;
import com.android.settingslib.volume.MediaSessions.ProxyMediaRouter2Record;
import com.android.systemui.volume.VolumeDialogControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class MediaSessions$systemSessionOverridesListener$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        Set<AppId> setMinus;
        Set set = (Set) obj;
        MediaSessions mediaSessions = (MediaSessions) this.receiver;
        mediaSessions.getClass();
        ArrayList arrayList = new ArrayList();
        synchronized (mediaSessions.proxyRouters) {
            try {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : set) {
                    if (!mediaSessions.proxyRouters.containsKey((AppId) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                int size = arrayList2.size();
                i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList2.get(i2);
                    i2++;
                    AppId appId = (AppId) obj3;
                    MediaSessions.ProxyMediaRouter2Record proxyMediaRouter2Record = mediaSessions.new ProxyMediaRouter2Record(MediaRouter2.getInstance(mediaSessions.mContext, appId.mPackageName, appId.mUserHandle), appId);
                    mediaSessions.proxyRouters.put(appId, proxyMediaRouter2Record);
                    proxyMediaRouter2Record.mProxyMr2.registerControllerCallback(mediaSessions.mHandlerExecutor, proxyMediaRouter2Record);
                    arrayList.add(proxyMediaRouter2Record);
                }
                setMinus = SetsKt.minus(mediaSessions.proxyRouters.keySet(), (Iterable) set);
                Iterator it = setMinus.iterator();
                while (it.hasNext()) {
                    MediaSessions.ProxyMediaRouter2Record proxyMediaRouter2Record2 = (MediaSessions.ProxyMediaRouter2Record) mediaSessions.proxyRouters.remove((AppId) it.next());
                    if (proxyMediaRouter2Record2 != null) {
                        proxyMediaRouter2Record2.mProxyMr2.unregisterControllerCallback(proxyMediaRouter2Record2);
                        if (D.BUG) {
                            Log.d(MediaSessions.TAG, "Removing proxy record for " + proxyMediaRouter2Record2.mAppWithSystemSessionOverride);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj4 = arrayList.get(i);
            i++;
            MediaSessions.ProxyMediaRouter2Record proxyMediaRouter2Record3 = (MediaSessions.ProxyMediaRouter2Record) obj4;
            mediaSessions.updateRemoteH(proxyMediaRouter2Record3.mAppWithSystemSessionOverride, proxyMediaRouter2Record3.mProxyMr2.getSystemController().getRoutingSessionInfo());
        }
        for (AppId appId2 : setMinus) {
            VolumeDialogControllerImpl.MediaSessionsCallbacks mediaSessionsCallbacks = mediaSessions.mCallbacks;
            MediaSessions.SessionId.Routing routing = new MediaSessions.SessionId.Routing();
            routing.appWithSystemSessionOverride = appId2;
            VarHandle.storeStoreFence();
            mediaSessionsCallbacks.onRemoteRemoved(routing);
        }
        return Unit.INSTANCE;
    }
}
