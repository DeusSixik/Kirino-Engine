package com.cleanroommc.kirino.ecs;

import com.cleanroommc.kirino.schemata.collections.ObjectArrayView;

enum FlattenedScalarType {
    BYTE(Byte.class),
    SHORT(Short.class),
    INT(Integer.class),
    LONG(Long.class),
    FLOAT(Float.class),
    DOUBLE(Double.class),
    BOOL(Boolean.class);

    final Class<?> boxedClass;

    FlattenedScalarType(Class<?> boxedClass) {
        this.boxedClass = boxedClass;
    }

    static ObjectArrayView<FlattenedScalarType> flatten(ScalarType type) {
        return type.flattenedTypes;
    }

    static int flattenedUnitCount(ScalarType type) {
        return type.unitCount;
    }
}
