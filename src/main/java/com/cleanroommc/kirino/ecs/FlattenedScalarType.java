package com.cleanroommc.kirino.ecs;

import com.cleanroommc.kirino.ecs.api.storage.PrimitiveArrayType;
import com.cleanroommc.kirino.schemata.collections.ObjectArrayView;

enum FlattenedScalarType {
    BYTE(Byte.class, Byte.BYTES),
    SHORT(Short.class, Short.BYTES),
    INT(Integer.class, Integer.BYTES),
    LONG(Long.class, Long.BYTES),
    FLOAT(Float.class, Float.BYTES),
    DOUBLE(Double.class, Double.BYTES),
    BOOL(Boolean.class, Byte.BYTES);

    final Class<?> boxedClass;
    final PrimitiveArrayType arrayType;
    final int bytes;

    FlattenedScalarType(Class<?> boxedClass, int bytes) {
        this.boxedClass = boxedClass;
        arrayType = PrimitiveArrayType.valueOf(name());
        this.bytes = bytes;
    }

    static ObjectArrayView<FlattenedScalarType> flatten(ScalarType type) {
        return type.flattenedTypes;
    }

    static int flattenedUnitCount(ScalarType type) {
        return type.unitCount;
    }
}
