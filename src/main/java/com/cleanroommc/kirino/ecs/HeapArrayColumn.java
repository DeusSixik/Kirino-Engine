package com.cleanroommc.kirino.ecs;

import com.cleanroommc.kirino.ecs.api.storage.PrimitiveArrayType;

import java.util.Arrays;

/**
 * Each column owns one primitive array and retains its identity across resizes.
 */
final class HeapArrayColumn extends HeapColumn implements RowStorage {

    private int length;
    private byte[] byteArray;
    private short[] shortArray;
    private int[] intArray;
    private long[] longArray;
    private float[] floatArray;
    private double[] doubleArray;
    private boolean[] booleanArray;

    HeapArrayColumn(byte[] array) {
        super(PrimitiveArrayType.BYTE);
        length = array.length;
        byteArray = array;
    }

    HeapArrayColumn(short[] array) {
        super(PrimitiveArrayType.SHORT);
        length = array.length;
        shortArray = array;
    }

    HeapArrayColumn(int[] array) {
        super(PrimitiveArrayType.INT);
        length = array.length;
        intArray = array;
    }

    HeapArrayColumn(long[] array) {
        super(PrimitiveArrayType.LONG);
        length = array.length;
        longArray = array;
    }

    HeapArrayColumn(float[] array) {
        super(PrimitiveArrayType.FLOAT);
        length = array.length;
        floatArray = array;
    }

    HeapArrayColumn(double[] array) {
        super(PrimitiveArrayType.DOUBLE);
        length = array.length;
        doubleArray = array;
    }

    HeapArrayColumn(boolean[] array) {
        super(PrimitiveArrayType.BOOL);
        length = array.length;
        booleanArray = array;
    }

    HeapArrayColumn(SchemaLayout.Column column, int length) {
        super(column.type().arrayType);
        this.length = length;
        switch (type()) {
            case BYTE -> byteArray = new byte[length];
            case SHORT -> shortArray = new short[length];
            case INT -> intArray = new int[length];
            case LONG -> longArray = new long[length];
            case FLOAT -> floatArray = new float[length];
            case DOUBLE -> doubleArray = new double[length];
            case BOOL -> booleanArray = new boolean[length];
        }
    }

    @Override
    public void copyTo(int sourceRow, RowStorage destination, int targetRow) {
        HeapArrayColumn target = (HeapArrayColumn) destination;
        switch (type()) {
            case BYTE -> target.byteArray[targetRow] = byteArray[sourceRow];
            case SHORT -> target.shortArray[targetRow] = shortArray[sourceRow];
            case INT -> target.intArray[targetRow] = intArray[sourceRow];
            case LONG -> target.longArray[targetRow] = longArray[sourceRow];
            case FLOAT -> target.floatArray[targetRow] = floatArray[sourceRow];
            case DOUBLE -> target.doubleArray[targetRow] = doubleArray[sourceRow];
            case BOOL -> target.booleanArray[targetRow] = booleanArray[sourceRow];
        }
    }

    @Override
    public Object detachStorage() {
        Object allocation = switch (type()) {
            case BYTE -> byteArray;
            case SHORT -> shortArray;
            case INT -> intArray;
            case LONG -> longArray;
            case FLOAT -> floatArray;
            case DOUBLE -> doubleArray;
            case BOOL -> booleanArray;
        };
        replaceStorage(resizedStorage(0), 0);
        return allocation;
    }

    @Override
    public Object resizedStorage(int newLength) {
        return switch (type()) {
            case BYTE -> Arrays.copyOf(byteArray, newLength);
            case SHORT -> Arrays.copyOf(shortArray, newLength);
            case INT -> Arrays.copyOf(intArray, newLength);
            case LONG -> Arrays.copyOf(longArray, newLength);
            case FLOAT -> Arrays.copyOf(floatArray, newLength);
            case DOUBLE -> Arrays.copyOf(doubleArray, newLength);
            case BOOL -> Arrays.copyOf(booleanArray, newLength);
        };
    }

    @Override
    public void replaceStorage(Object replacement, int newLength) {
        switch (type()) {
            case BYTE -> byteArray = (byte[]) replacement;
            case SHORT -> shortArray = (short[]) replacement;
            case INT -> intArray = (int[]) replacement;
            case LONG -> longArray = (long[]) replacement;
            case FLOAT -> floatArray = (float[]) replacement;
            case DOUBLE -> doubleArray = (double[]) replacement;
            case BOOL -> booleanArray = (boolean[]) replacement;
        }

        length = newLength;
    }

    @Override
    public byte getByte(int index) {
        checkType(PrimitiveArrayType.BYTE);

        return byteArray[index];
    }

    @Override
    public void setByte(int index, byte value) {
        checkType(PrimitiveArrayType.BYTE);

        byteArray[index] = value;
    }

    @Override
    public short getShort(int index) {
        checkType(PrimitiveArrayType.SHORT);

        return shortArray[index];
    }

    @Override
    public void setShort(int index, short value) {
        checkType(PrimitiveArrayType.SHORT);

        shortArray[index] = value;
    }

    @Override
    public int getInt(int index) {
        checkType(PrimitiveArrayType.INT);

        return intArray[index];
    }

    @Override
    public void setInt(int index, int value) {
        checkType(PrimitiveArrayType.INT);

        intArray[index] = value;
    }

    @Override
    public long getLong(int index) {
        checkType(PrimitiveArrayType.LONG);

        return longArray[index];
    }

    @Override
    public void setLong(int index, long value) {
        checkType(PrimitiveArrayType.LONG);

        longArray[index] = value;
    }

    @Override
    public float getFloat(int index) {
        checkType(PrimitiveArrayType.FLOAT);

        return floatArray[index];
    }

    @Override
    public void setFloat(int index, float value) {
        checkType(PrimitiveArrayType.FLOAT);

        floatArray[index] = value;
    }

    @Override
    public double getDouble(int index) {
        checkType(PrimitiveArrayType.DOUBLE);

        return doubleArray[index];
    }

    @Override
    public void setDouble(int index, double value) {
        checkType(PrimitiveArrayType.DOUBLE);

        doubleArray[index] = value;
    }

    @Override
    public boolean getBool(int index) {
        checkType(PrimitiveArrayType.BOOL);

        return booleanArray[index];
    }

    @Override
    public void setBool(int index, boolean value) {
        checkType(PrimitiveArrayType.BOOL);

        booleanArray[index] = value;
    }

    @Override
    public int length() {
        return length;
    }
}
