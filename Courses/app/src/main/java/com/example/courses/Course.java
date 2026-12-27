package com.example.courses;

public class Course {

    private final int NameId;
    private final int Count;
    private final int ImageId;

    public Course(int nameId, int count, int imageId) {
        NameId = nameId;
        Count = count;
        ImageId = imageId;
    }

    public int getNameId() {
        return NameId;
    }

    public int getCount() {
        return Count;
    }

    public int getImageId() {
        return ImageId;
    }
}
