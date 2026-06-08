package com.android.systemui.controls.management;

import android.service.controls.Control;
import com.android.systemui.controls.ControlStatus;
import com.android.systemui.controls.controller.ControlInfo;
import com.android.systemui.controls.management.ControlsModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AllModel implements ControlsModel {
    public List controls;
    public ControlsModel.ControlsModelCallback controlsModelCallback;
    public List elements;
    public CharSequence emptyZoneString;
    public List favoriteIds;
    public boolean modified;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OrderedMap implements Map, KMutableMap {
        public Map map;
        public List orderedKeys;

        @Override // java.util.Map
        public final void clear() {
            this.orderedKeys.clear();
            this.map.clear();
        }

        @Override // java.util.Map
        public final boolean containsKey(Object obj) {
            return this.map.containsKey(obj);
        }

        @Override // java.util.Map
        public final boolean containsValue(Object obj) {
            return this.map.containsValue(obj);
        }

        @Override // java.util.Map
        public final Set entrySet() {
            return this.map.entrySet();
        }

        @Override // java.util.Map
        public final Object get(Object obj) {
            return this.map.get(obj);
        }

        @Override // java.util.Map
        public final boolean isEmpty() {
            return this.map.isEmpty();
        }

        @Override // java.util.Map
        public final Set keySet() {
            return this.map.keySet();
        }

        @Override // java.util.Map
        public final Object put(Object obj, Object obj2) {
            if (!this.map.containsKey(obj)) {
                this.orderedKeys.add(obj);
            }
            return this.map.put(obj, obj2);
        }

        @Override // java.util.Map
        public final void putAll(Map map) {
            this.map.putAll(map);
        }

        @Override // java.util.Map
        public final Object remove(Object obj) {
            Object objRemove = this.map.remove(obj);
            if (objRemove != null) {
                this.orderedKeys.remove(obj);
            }
            return objRemove;
        }

        @Override // java.util.Map
        public final int size() {
            return this.map.size();
        }

        @Override // java.util.Map
        public final Collection values() {
            return this.map.values();
        }
    }

    @Override // com.android.systemui.controls.management.ControlsModel
    public final void changeFavoriteStatus(String str, boolean z) {
        Object next;
        ControlStatus controlStatus;
        ControlsModel.ControlsModelCallback controlsModelCallback = this.controlsModelCallback;
        Iterator it = this.elements.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ElementWrapper elementWrapper = (ElementWrapper) next;
            if ((elementWrapper instanceof ControlStatusWrapper) && Intrinsics.areEqual(((ControlStatusWrapper) elementWrapper).controlStatus.control.getControlId(), str)) {
                break;
            }
        }
        ControlStatusWrapper controlStatusWrapper = (ControlStatusWrapper) next;
        if (controlStatusWrapper == null || (controlStatus = controlStatusWrapper.controlStatus) == null || z != controlStatus.favorite) {
            if (z ? this.favoriteIds.add(str) : this.favoriteIds.remove(str)) {
                if (!this.modified) {
                    this.modified = true;
                    controlsModelCallback.onFirstChange();
                }
                controlsModelCallback.onChange();
            }
            if (controlStatusWrapper != null) {
                controlStatusWrapper.controlStatus.favorite = z;
            }
        }
    }

    @Override // com.android.systemui.controls.management.ControlsModel
    public final List getElements() {
        return this.elements;
    }

    public final List getFavorites() {
        Object next;
        List<String> list = this.favoriteIds;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            Iterator it = this.controls.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((ControlStatus) next).control.getControlId(), str)) {
                    break;
                }
            }
            ControlStatus controlStatus = (ControlStatus) next;
            Control control = controlStatus != null ? controlStatus.control : null;
            ControlInfo controlInfo = control != null ? new ControlInfo(control.getControlId(), control.getTitle(), control.getSubtitle(), control.getDeviceType()) : null;
            if (controlInfo != null) {
                arrayList.add(controlInfo);
            }
        }
        return arrayList;
    }

    @Override // com.android.systemui.controls.management.ControlsModel
    public final /* bridge */ /* synthetic */ FavoritesModel$moveHelper$1 getMoveHelper() {
        return null;
    }
}
