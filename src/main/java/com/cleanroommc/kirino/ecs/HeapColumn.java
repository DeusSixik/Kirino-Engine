package com.cleanroommc.kirino.ecs;

import com.cleanroommc.kirino.ecs.api.storage.PrimitiveArray;
import com.cleanroommc.kirino.ecs.api.storage.PrimitiveArrayType;
import com.google.common.base.Preconditions;
import org.jspecify.annotations.NonNull;

abstract class HeapColumn implements PrimitiveArray {

    private final PrimitiveArrayType type;

    HeapColumn(PrimitiveArrayType type) {
        this.type = type;
    }

    @Override
    @NonNull
    public final PrimitiveArrayType type() {
        return type;
    }

    final void checkType(PrimitiveArrayType expected) {
        Preconditions.checkState(type == expected, "Wrong primitive column type.");
    }
}
